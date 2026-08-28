package ui;

import ai.GroqClient;
import ai.PromptBuilder;
import persona.factory.PersonaFactory;
import persona.product.NavigationPattern;
import persona.product.PersonaProfile;
import persona.product.UserFeedback;

/**
 * Orchestrates a persona generation request: asks the chosen Abstract
 * Factory for the family of products, then asks the AI client to fill
 * in each product's narrative content.
 */
public class PersonaGeneratorController {

    private final GroqClient groqClient;
    private final PromptBuilder promptBuilder = new PromptBuilder();

    public PersonaGeneratorController(GroqClient groqClient) {
        this.groqClient = groqClient;
    }

    public static class GeneratedPersona {
        public final PersonaProfile profile;
        public final NavigationPattern navigationPattern;
        public final UserFeedback feedback;

        public GeneratedPersona(PersonaProfile profile, NavigationPattern navigationPattern, UserFeedback feedback) {
            this.profile = profile;
            this.navigationPattern = navigationPattern;
            this.feedback = feedback;
        }
    }

    public GeneratedPersona generate(PersonaFactory factory, String appName) throws Exception {
        PersonaProfile profile = factory.createProfile();
        NavigationPattern navigationPattern = factory.createNavigationPattern();
        UserFeedback feedback = factory.createUserFeedback();

        String bio = groqClient.generateText(
                "You are a UX research assistant that writes realistic synthetic user personas.",
                promptBuilder.buildProfilePrompt(profile, appName));
        profile.setBioNarrative(bio.trim());

        String navNarrative = groqClient.generateText(
                "You are a UX research assistant that writes realistic synthetic user personas.",
                promptBuilder.buildNavigationPrompt(navigationPattern, appName));
        navigationPattern.setNarrative(navNarrative.trim());

        String feedbackText = groqClient.generateText(
                "You are a UX research assistant that writes realistic synthetic user personas.",
                promptBuilder.buildFeedbackPrompt(feedback, appName));
        feedback.setFeedbackText(feedbackText.trim());

        return new GeneratedPersona(profile, navigationPattern, feedback);
    }
}
