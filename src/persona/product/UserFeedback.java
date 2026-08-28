package persona.product;

/**
 * Abstract Product.
 * Represents the kind of feedback/complaint a persona segment tends to leave.
 */
public interface UserFeedback {

    /** Structural sentiment style fixed by the factory (e.g. "Blunt, impatient"). */
    String getSentimentTag();

    String getFeedbackText();

    void setFeedbackText(String text);
}
