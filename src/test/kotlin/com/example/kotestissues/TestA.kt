package com.example.kotestissues

import io.kotest.core.spec.style.ExpectSpec

class TestA: ExpectSpec({
    expect("my test a") {
        // test here
        println("Executing TestA")
    }
})