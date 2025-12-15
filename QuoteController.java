import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class QuoteController {

    private final Logger logger = LoggerFactory.getLogger(QuoteController.class);
    private final QuoteRepository quoteRepository;

    public QuoteController(QuoteRepository quoteRepository) {
        this.quoteRepository = quoteRepository;
    }

    @GetMapping("/api/quotes/random")
    public ResponseEntity<Quote> getRandomQuote() {
        logger.info("GET /api/quotes/random");

        try {
            Quote quote = quoteRepository.getRandomQuote();
            if (quote != null) {
                return ResponseEntity.ok(quote);
            }
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        } catch (Exception e) {
            logger.error("Error getting random quote", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
