package com.bouyahya.crash

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class CrashApplication

fun main(args: Array<String>) {
	runApplication<CrashApplication>(*args)
}
