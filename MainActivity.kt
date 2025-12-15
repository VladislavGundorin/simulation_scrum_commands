import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var quoteService: QuoteService

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        quoteService = QuoteService.create()

        CoroutineScope(Dispatchers.IO).launch {
            val response = quoteService.getQuote()
            if (response.isSuccessful) {
                Log.d("QUOTE", response.body()?.text ?: "empty")
            } else {
                Log.e("QUOTE", "Error ${response.code()}")
            }
        }
    }
}
interface QuoteService {

    @GET("api/quotes/random")
    suspend fun getQuote(): Response<Quote>

    companion object {
        fun create(): QuoteService {
            return Retrofit.Builder()
                .baseUrl("http://10.0.2.2:8080/")
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(QuoteService::class.java)
        }
    }
}
