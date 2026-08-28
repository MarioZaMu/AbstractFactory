package persona.product;

/**
 * Abstract Product.
 * Represents the demographic/contextual profile of a synthetic persona.
 * Fixed traits are set structurally by each Concrete Factory; the
 * narrative bio is filled in later by the AI content generator.
 */
public interface PersonaProfile {

    String getSegmentLabel();

    /** Structural traits fixed by the factory (age range, device, tech level, etc.). */
    String getFixedTraits();

    String getBioNarrative();

    void setBioNarrative(String narrative);
}
