package com.example.todolist

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import org.junit.Rule
import org.junit.Test

class TodoScreenTest {
    @get:Rule
    val screen = createAndroidComposeRule<MainActivity>()

    @Test
    fun showsAllThreeTasks() {
        screen.onNodeWithText("Купить молоко").assertIsDisplayed()
        screen.onNodeWithText("Позвонить маме").assertIsDisplayed()
        screen.onNodeWithText("Сделать ДЗ по Android").assertIsDisplayed()
    }

    @Test
    fun checkboxChangesStatus() {
        val checkbox = screen.onNodeWithTag("checkbox_1")
        checkbox.assertIsOff()
        checkbox.performClick()
        checkbox.assertIsOn()
        screen.onNodeWithText("Выполнено 2 из 3").assertIsDisplayed()
        screen.onNodeWithText("Купить молоко").performClick()
        screen.onNodeWithText("Статус: Выполнено").assertIsDisplayed()
    }

    @Test
    fun opensDetailsAndReturnsToList() {
        screen.onNodeWithText("Позвонить маме").performClick()
        screen.onNodeWithText("Спросить про выходные").assertIsDisplayed()
        screen.onNodeWithText("Назад").performClick()
        screen.onNodeWithText("Мои задачи").assertIsDisplayed()
    }
}
