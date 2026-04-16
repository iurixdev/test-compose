package br.com.iuri.compose.test

import androidx.compose.ui.test.junit4.createComposeRule
import org.junit.Rule

abstract class InstrumentedTest() {
    @get:Rule
    val composeTestRule = createComposeRule()
}