package persona.product.impl;

import persona.product.UserFeedback;

public abstract class BaseUserFeedback implements UserFeedback {

    private final String sentimentTag;
    private String feedbackText = "";

    protected BaseUserFeedback(String sentimentTag) {
        this.sentimentTag = sentimentTag;
    }

    @Override
    public String getSentimentTag() {
        return sentimentTag;
    }

    @Override
    public String getFeedbackText() {
        return feedbackText;
    }

    @Override
    public void setFeedbackText(String text) {
        this.feedbackText = text;
    }
}
