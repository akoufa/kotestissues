package com.example.kotestissues

import io.kotest.core.spec.style.ExpectSpec

class TestC: ExpectSpec({
    expect("my test c") {
        // test here
        println("Executing TestC")
    }
})