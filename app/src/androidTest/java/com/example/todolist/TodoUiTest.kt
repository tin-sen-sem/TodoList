package com.example.todolist

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import org.junit.Rule
import org.junit.Test

class TodoUiTest {

    @get:Rule
    val composeTestRule =
        createAndroidComposeRule<MainActivity>()

    private fun waitForTasks() {
        composeTestRule.waitUntil(10000) {
            composeTestRule
                .onAllNodesWithText("Купить молоко")
                .fetchSemanticsNodes()
                .isNotEmpty()
        }
    }

    @Test
    fun allThreeTasksAreDisplayed() {
        waitForTasks()

        composeTestRule
            .onNodeWithText("Купить молоко")
            .assertIsDisplayed()

        composeTestRule
            .onNodeWithText("Позвонить маме")
            .assertIsDisplayed()

        composeTestRule
            .onNodeWithText("Сделать ДЗ по Android")
            .assertIsDisplayed()
    }

    @Test
    fun checkboxChangesStatus() {
        waitForTasks()

        val checkbox = composeTestRule
            .onAllNodes(isToggleable())[0]

        checkbox.assertIsOff()
        checkbox.performClick()
        checkbox.assertIsOn()
    }

    @Test
    fun navigationListDetailList() {
        waitForTasks()

        composeTestRule
            .onNodeWithText("Купить молоко")
            .performClick()

        composeTestRule
            .onNodeWithText("Назад")
            .assertIsDisplayed()

        composeTestRule
            .onNodeWithText("Статус: не выполнено")
            .assertIsDisplayed()

        composeTestRule
            .onNodeWithText("Назад")
            .performClick()

        composeTestRule
            .onNodeWithText("Список задач")
            .assertIsDisplayed()
    }
}