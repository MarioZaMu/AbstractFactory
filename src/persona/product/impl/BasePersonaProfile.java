package persona.product.impl;

import persona.product.PersonaProfile;

/**
 * Shared behavior for all concrete profiles. Each subclass only needs
 * to provide its fixed, segment-specific traits through the constructor.
 */
public abstract class BasePersonaProfile implements PersonaProfile {

    private final String segmentLabel;
    private final String fixedTraits;
    private String bioNarrative = "";

    protected BasePersonaProfile(String segmentLabel, String fixedTraits) {
        this.segmentLabel = segmentLabel;
        this.fixedTraits = fixedTraits;
    }

    @Override
    public String getSegmentLabel() {
        return segmentLabel;
    }

    @Override
    public String getFixedTraits() {
        return fixedTraits;
    }

    @Override
    public String getBioNarrative() {
        return bioNarrative;
    }

    @Override
    public void setBioNarrative(String narrative) {
        this.bioNarrative = narrative;
    }
}
