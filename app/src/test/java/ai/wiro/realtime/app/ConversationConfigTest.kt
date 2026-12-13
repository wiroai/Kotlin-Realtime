package ai.wiro.realtime.app

import ai.wiro.realtime.models.ModelRequestValue
import org.junit.Assert.assertEquals
import org.junit.Test
import kotlin.time.Duration

class ConversationConfigTest {
    @Test
    fun personaAndVoiceWinOverParameterOverrides() {
        val parameters = ConversationConfig.parameterValues(
            overrides = mapOf(
                "voice" to "cedar",
                "system_instructions" to "ignored",
                "transcription_model" to "gpt-realtime-whisper",
            ),
        )
        val snapshot = parameters.requestSnapshot()
        assertEquals(
            ModelRequestValue.Text(ConversationConfig.PERSONA),
            snapshot["system_instructions"],
        )
        assertEquals(
            ModelRequestValue.Text(ConversationConfig.VOICE),
            snapshot["voice"],
        )
        assertEquals(
            ModelRequestValue.Text("gpt-realtime-whisper"),
            snapshot["transcription_model"],
        )
    }

    @Test
    fun leaveScreenEndsTheConversation() {
        assertEquals(Duration.ZERO, ConversationConfig.suspendGracePeriod)
    }
}
