package furhatos.app.mobin123.flow.main

import furhatos.flow.kotlin.DialogHistory
import furhatos.flow.kotlin.Furhat
import io.github.sashirestela.openai.SimpleOpenAI
import io.github.sashirestela.openai.domain.chat.ChatMessage
import io.github.sashirestela.openai.domain.chat.ChatRequest





val serviceKey = "API_Key"
val systemPrompt ="You are chatty robot. You should speak in a conversational style. Never say more than ten  sentences."


val openAI = SimpleOpenAI.builder()
    .apiKey(serviceKey)
    .build()








fun getDialogCompletion(): String? {
    return try {
        val chatRequest = ChatRequest.builder()
            .model("gpt-4o-mini")
            .message(ChatMessage.SystemMessage.of(systemPrompt))
            .apply {
                Furhat.dialogHistory.all.takeLast(10).forEach {
                    when (it) {
                        is DialogHistory.ResponseItem -> message(ChatMessage.UserMessage.of(it.response.text))
                        is DialogHistory.UtteranceItem -> message(ChatMessage.AssistantMessage.of(it.toText()))
                    }
                }
            }
            .build()

        openAI.chatCompletions().create(chatRequest).join().firstContent()
    } catch (e: Exception) {
        // Log if you want: e.printStackTrace()
        "Could you please repeat that?"
    }
}
