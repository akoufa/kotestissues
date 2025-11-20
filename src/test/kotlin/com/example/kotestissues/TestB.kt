package com.example.kotestissues

import io.kotest.core.annotation.Isolate
import io.kotest.core.spec.style.ExpectSpec

@Isolate
class TestB: ExpectSpec({
    expect("my test b") {
        // test here
        println("Executing TestB")
    }
})