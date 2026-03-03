package ru.netology

import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import kotlin.Int
import kotlin.test.assertNotNull
import org.junit.Assert.assertTrue

class ChatServiceTest {

    @Test
    fun addMessageToNewChat() {
        val service = ChatService()
        val chatNew = service.addMessage(listOf(543,647), Message(text = "first message"))
        assertNotNull(chatNew)
    }

    @Test
    fun addMessageToExistChat() {
        val service = ChatService()
        service.addMessage(listOf(555,777), Message(text = "first message"))
        service.addMessage(listOf(555,777), Message(text = "second message"))
        val countMessage = service.chats.filter { entry -> entry.key.containsAll(listOf(555,777))}.values.size
        assertNotNull(countMessage == 2)
    }

    @Test
    fun deleteChat(){
        val service = ChatService()
        service.addMessage(listOf(555,777), Message(text = "first message"))
        val result = service.deleteChat(listOf(555,777))
        assertTrue(result)
    }

    @Test
    fun getMessagesFromChat(){
        val service = ChatService()
        service.addMessage(listOf(555,777), Message(text = "first message"))
        service.addMessage(listOf(555,777), Message(text = "second message"))
        service.addMessage(listOf(555,777), Message(text = "third message"))
        val result = service.getMessagesFromChat(listOf(555,777))
        assertNotNull(result)
    }


}