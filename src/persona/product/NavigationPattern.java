package persona.product;

/**
 * Abstract Product.
 * Represents how a persona segment typically interacts with an interface.
 */
public interface NavigationPattern {

    /** Structural behavior fixed by the factory (speed, common errors, accessibility needs). */
    String getFixedBehavior();

    String getNarrative();

    void setNarrative(String narrative);
}
