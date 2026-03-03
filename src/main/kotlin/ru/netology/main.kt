package ru.netology


data class Message (
    var isRead : Boolean = false,
    var text : String
)

class Chat (){
    val messages : MutableList<Message> = mutableListOf()

    fun readMessages(){
        for (message in this.messages)
            message.isRead = true
    }

    fun unreadMessages() : Boolean {
        return messages.filter { !it.isRead }.isEmpty()
    }
}


class ChatService {
    val chats = hashMapOf<List<Int>, Chat>()


    fun getUnreadChatsCount(userId : Int) : Int {
        return chats.filter { entry ->  entry.key.contains(userId)}.values.filter { !it.unreadMessages() }.count()
    }

    fun getChats(userId : Int) : List<Chat>{
        return chats.filter { entry ->  entry.key.contains(userId)}.values.toList()
    }

    fun getChat(userIds: List<Int>): List<Chat> {
        return chats.filter { entry -> entry.key.containsAll(userIds) }.values.toList()
    }

    fun getMessagesFromChat(userIds : List<Int>) : List<Message> {
        val chat = chats.filter { entry ->  entry.key.containsAll(userIds) }.values.first().messages
        chat.forEach { message -> message.isRead = true }
        return chat
    }

    fun addMessage(userIds : List<Int>, message : Message) : Chat {
        return chats.getOrPut(userIds) { Chat() }.apply {
            messages.add(message)
        }
    }

    fun deleteMessage(userIds : List<Int>, message : Message) : Chat {
        return chats.getOrPut(userIds) { Chat() }.apply {
            messages.remove(message)
        }
    }

    fun deleteChat(userIds : List<Int>) : Boolean{
        return chats.remove(userIds) != null
    }


}








