package persona.factory;

import persona.product.NavigationPattern;
import persona.product.PersonaProfile;
import persona.product.UserFeedback;

/**
 * Abstract Factory.
 * Declares the creation methods for a family of related products
 * (profile, navigation pattern, feedback) that all belong to the
 * same user segment.
 */
public interface PersonaFactory {

    String getSegmentLabel();

    PersonaProfile createProfile();

    NavigationPattern createNavigationPattern();

    UserFeedback createUserFeedback();
}
