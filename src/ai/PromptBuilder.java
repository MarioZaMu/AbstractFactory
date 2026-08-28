package ai;

import persona.product.NavigationPattern;
import persona.product.PersonaProfile;
import persona.product.UserFeedback;

/**
 * Turns the structural traits produced by the Abstract Factory into
 * prompts for the AI content generator. The factory decides WHAT the
 * persona is; the AI only writes HOW it sounds.
 */
public class PromptBuilder {

    public String buildProfilePrompt(PersonaProfile profile, String appName) {
        return "Write a short first-person biography (max 60 words) for a synthetic UX testing persona.\n"
                + "Segment: " + profile.getSegmentLabel() + "\n"
                + "Fixed traits: " + profile.getFixedTraits() + "\n"
                + "The persona is about to test the app/feature: \"" + appName + "\".\n"
                + "Write only the biography text, no titles or labels.";
    }

    public String buildNavigationPrompt(NavigationPattern pattern, String appName) {
        return "Describe in max 60 words how this user segment would navigate the app/feature \""
                + appName + "\".\n"
                + "Known behavior pattern: " + pattern.getFixedBehavior() + "\n"
                + "Write it as a short narrative paragraph, no titles or labels.";
    }

    public String buildFeedbackPrompt(UserFeedback feedback, String appName) {
        return "Write a realistic, max 40-word user feedback comment about the app/feature \""
                + appName + "\".\n"
                + "Sentiment style: " + feedback.getSentimentTag() + "\n"
                + "Write only the feedback quote, no titles or labels.";
    }
}
