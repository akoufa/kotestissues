package com.example.kotestissues

import io.kotest.core.annotation.Isolate
import io.kotest.core.config.AbstractProjectConfig
import io.kotest.core.extensions.SpecExecutionOrderExtension
import io.kotest.core.spec.SpecRef
import io.kotest.core.spec.name
import io.kotest.engine.concurrency.SpecExecutionMode

class ProjectConfig : AbstractProjectConfig() {

    override val specExecutionMode = SpecExecutionMode.LimitedConcurrency(2)

    override val extensions = listOf(
        SpecOrdering,
    )
}

object SpecOrdering : SpecExecutionOrderExtension {
    override fun sort(specs: List<SpecRef>): List<SpecRef> {
        val sortedSpecs = specs.sortedBy {
            it.kclass.annotations.filterIsInstance<Isolate>().isNotEmpty()
        }
        println("Sorting order: ${sortedSpecs.map { it.name() }}")
        return sortedSpecs
    }
}