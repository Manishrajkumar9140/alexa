
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.OutputStreamWriter
import java.net.HttpURLConnection
import java.net.URL

class AlexaRepository {
    private val backendUrl = "ADD_YOUR_BACKEND_URL_HERE"

    suspend fun sendPrompt(userPrompt: String): String? = withContext(Dispatchers.IO) {
        return@withContext try {
            val url = URL("$backendUrl/api/chat")
            val connection = (url.openConnection() as HttpURLConnection).apply {
                requestMethod = "POST"
                setRequestProperty("Content-Type", "application/json")
                doOutput = true
            }

            val jsonOutput = "{\"prompt\": \"$userPrompt\"}"
            connection.outputStream.use { os ->
                OutputStreamWriter(os, "UTF-8").write(jsonOutput)
            }

            if (connection.responseCode == 200) {
                connection.inputStream.bufferedReader().use { it.readText() }
            } else {
                null
            }
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }
}
