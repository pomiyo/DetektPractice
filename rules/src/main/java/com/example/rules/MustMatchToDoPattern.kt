package com.example.rules

import io.gitlab.arturbosch.detekt.api.CodeSmell
import io.gitlab.arturbosch.detekt.api.Config
import io.gitlab.arturbosch.detekt.api.Debt
import io.gitlab.arturbosch.detekt.api.Entity
import io.gitlab.arturbosch.detekt.api.Issue
import io.gitlab.arturbosch.detekt.api.Rule
import io.gitlab.arturbosch.detekt.api.Severity
import org.jetbrains.kotlin.com.intellij.psi.PsiComment

class MustMatchToDoPattern(config: Config) : Rule(config) {

    companion object {
        private const val DESCRIPTION =
            "TODO comment must match a specific pattern with author and context. E.g. // TODO @author context"
        private const val TODO_PREFIX = "// todo"
        private const val DESIRED_TODO_PATTERN = "(?i)^//\\s*TODO\\s+@\\w+\\s+(\\S.*\\S|\\S)"
    }

    override val issue = Issue(
        id = javaClass.simpleName,
        severity = Severity.Maintainability,
        description = DESCRIPTION,
        debt = Debt.FIVE_MINS,
    )

    // Visit every comment and validate whether they meet our criteria for a valid TODO comment.
    override fun visitComment(comment: PsiComment) {
        super.visitComment(comment)

        val text = comment.text

        if (!text.startsWith(prefix = TODO_PREFIX, ignoreCase = true)) return

        if (!text.matches(Regex(DESIRED_TODO_PATTERN))) {
            report(
                CodeSmell(
                    entity = Entity.from(comment),
                    message = issue.description,
                    issue = issue
                )
            )
        }
    }
}