package persona.factory;

import persona.product.NavigationPattern;
import persona.product.PersonaProfile;
import persona.product.UserFeedback;
import persona.product.impl.VisuallyImpairedFeedback;
import persona.product.impl.VisuallyImpairedNavigationPattern;
import persona.product.impl.VisuallyImpairedProfile;

public class VisuallyImpairedFactory implements PersonaFactory {

    @Override
    public String getSegmentLabel() {
        return "Visually Impaired User";
    }

    @Override
    public PersonaProfile createProfile() {
        return new VisuallyImpairedProfile();
    }

    @Override
    public NavigationPattern createNavigationPattern() {
        return new VisuallyImpairedNavigationPattern();
    }

    @Override
    public UserFeedback createUserFeedback() {
        return new VisuallyImpairedFeedback();
    }
}
