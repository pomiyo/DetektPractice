package com.example.rules

import io.gitlab.arturbosch.detekt.api.Config
import io.gitlab.arturbosch.detekt.api.RuleSet
import io.gitlab.arturbosch.detekt.api.RuleSetProvider

class CustomDetektRuleSetProvider() : RuleSetProvider {

    override val ruleSetId: String = "samRules"

    override fun instance(config: Config): RuleSet {
        return RuleSet(
            id = ruleSetId,
            rules = listOf(
                MustMatchToDoPattern(config),
                StandaloneFunctionCallMustBeSurroundedByBlankLines(config)
            )
        )
    }
}