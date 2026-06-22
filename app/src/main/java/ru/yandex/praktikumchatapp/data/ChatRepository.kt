package ru.yandex.praktikumchatapp.data

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.retryWhen

class ChatRepository(
    private val api: ChatApi = ChatApi()
) {

    fun getReplyMessage(): Flow<String> {
        var delayMs = INITIAL_DELAY_MS
        return api.getReply()
            .retryWhen { cause, attempt ->
                if (cause is Exception && attempt < MAX_RETRIES) {
                    delay(delayMs)
                    delayMs *= 2
                    true
                } else {
                    false
                }
            }
    }

    companion object {
        private const val MAX_RETRIES = 3
        private const val INITIAL_DELAY_MS = 1000L
    }
}