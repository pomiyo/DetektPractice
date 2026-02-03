package com.example.rules

import io.gitlab.arturbosch.detekt.api.*
import org.jetbrains.kotlin.com.intellij.psi.util.PsiTreeUtil
import org.jetbrains.kotlin.psi.*

class StandaloneFunctionCallMustBeSurroundedByBlankLines(
    config: Config
) : Rule(config) {

    override val issue = Issue(
        id = "StandaloneFunctionCallMustBeSurroundedByBlankLines",
        severity = Severity.Style,
        description = "Standalone function calls must be surrounded by blank lines when separating expressions",
        debt = Debt.FIVE_MINS
    )

    override fun visitBlockExpression(block: KtBlockExpression) {
        super.visitBlockExpression(block)

        val statements = block.statements
        if (statements.size < 3) return

        for (i in 1 until statements.lastIndex) {
            val current = statements[i]

            val call = PsiTreeUtil.findChildOfType(
                current,
                KtCallExpression::class.java
            ) ?: continue

            // Must be ONLY foo()
            if (current.text.trim() != call.text.trim()) continue

            // Exclude chaining
            if (call.parent is KtDotQualifiedExpression) continue

            val prev = statements[i - 1]
            val next = statements[i + 1]

            // ⛔ PREV and NEXT must be NON-call expressions
            if (isFunctionCallStatement(prev)) continue
            if (isFunctionCallStatement(next)) continue

            val fileText = block.containingKtFile.text

            val beforeText = fileText.substring(
                prev.textRange.endOffset,
                current.textRange.startOffset
            )

            val afterText = fileText.substring(
                current.textRange.endOffset,
                next.textRange.startOffset
            )

            val hasBlankLineBefore = beforeText.count { it == '\n' } >= 2
            val hasBlankLineAfter = afterText.count { it == '\n' } >= 2

            if (!hasBlankLineBefore || !hasBlankLineAfter) {
                report(
                    CodeSmell(
                        issue = issue,
                        entity = Entity.from(call),
                        message = "Standalone function call must be surrounded by blank lines when separating expressions"
                    )
                )
            }
        }
    }

    private fun isFunctionCallStatement(expression: KtExpression): Boolean {
        val call = PsiTreeUtil.findChildOfType(
            expression,
            KtCallExpression::class.java
        )
        return call != null && expression.text.trim() == call.text.trim()
    }
}



