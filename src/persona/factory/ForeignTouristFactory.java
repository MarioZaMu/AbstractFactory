package persona.factory;

import persona.product.NavigationPattern;
import persona.product.PersonaProfile;
import persona.product.UserFeedback;
import persona.product.impl.ForeignTouristFeedback;
import persona.product.impl.ForeignTouristNavigationPattern;
import persona.product.impl.ForeignTouristProfile;

public class ForeignTouristFactory implements PersonaFactory {

    @Override
    public String getSegmentLabel() {
        return "Foreign Tourist";
    }

    @Override
    public PersonaProfile createProfile() {
        return new ForeignTouristProfile();
    }

    @Override
    public NavigationPattern createNavigationPattern() {
        return new ForeignTouristNavigationPattern();
    }

    @Override
    public UserFeedback createUserFeedback() {
        return new ForeignTouristFeedback();
    }
}
