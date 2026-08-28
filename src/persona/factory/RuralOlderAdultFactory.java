package persona.factory;

import persona.product.NavigationPattern;
import persona.product.PersonaProfile;
import persona.product.UserFeedback;
import persona.product.impl.RuralOlderAdultFeedback;
import persona.product.impl.RuralOlderAdultNavigationPattern;
import persona.product.impl.RuralOlderAdultProfile;

public class RuralOlderAdultFactory implements PersonaFactory {

    @Override
    public String getSegmentLabel() {
        return "Rural Older Adult";
    }

    @Override
    public PersonaProfile createProfile() {
        return new RuralOlderAdultProfile();
    }

    @Override
    public NavigationPattern createNavigationPattern() {
        return new RuralOlderAdultNavigationPattern();
    }

    @Override
    public UserFeedback createUserFeedback() {
        return new RuralOlderAdultFeedback();
    }
}
