package org.example.project

/**
 * Overload with no vararg
 *
 * @see overloadWithVararg
 */
fun overloadWithVararg(novararg: String) {
    println("No vararg overload")
}

/**
 * Overload with vararg
 *
 * @see overloadWithVararg
 */
fun overloadWithVararg(vararg elements: String) {
    println("vararg overload")
}