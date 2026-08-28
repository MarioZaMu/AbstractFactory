package persona.factory;

import persona.product.NavigationPattern;
import persona.product.PersonaProfile;
import persona.product.UserFeedback;
import persona.product.impl.UrbanYoungAdultFeedback;
import persona.product.impl.UrbanYoungAdultNavigationPattern;
import persona.product.impl.UrbanYoungAdultProfile;

public class UrbanYoungAdultFactory implements PersonaFactory {

    @Override
    public String getSegmentLabel() {
        return "Urban Young Adult";
    }

    @Override
    public PersonaProfile createProfile() {
        return new UrbanYoungAdultProfile();
    }

    @Override
    public NavigationPattern createNavigationPattern() {
        return new UrbanYoungAdultNavigationPattern();
    }

    @Override
    public UserFeedback createUserFeedback() {
        return new UrbanYoungAdultFeedback();
    }
}
