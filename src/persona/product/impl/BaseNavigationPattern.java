package persona.product.impl;

import persona.product.NavigationPattern;

public abstract class BaseNavigationPattern implements NavigationPattern {

    private final String fixedBehavior;
    private String narrative = "";

    protected BaseNavigationPattern(String fixedBehavior) {
        this.fixedBehavior = fixedBehavior;
    }

    @Override
    public String getFixedBehavior() {
        return fixedBehavior;
    }

    @Override
    public String getNarrative() {
        return narrative;
    }

    @Override
    public void setNarrative(String narrative) {
        this.narrative = narrative;
    }
}
