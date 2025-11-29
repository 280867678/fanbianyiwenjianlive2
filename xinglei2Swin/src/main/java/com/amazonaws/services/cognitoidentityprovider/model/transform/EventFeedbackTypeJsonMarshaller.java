package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.EventFeedbackType;
import com.amazonaws.util.json.AwsJsonWriter;

class EventFeedbackTypeJsonMarshaller {
    private static EventFeedbackTypeJsonMarshaller instance;

    EventFeedbackTypeJsonMarshaller() {
    }

    public void marshall(EventFeedbackType eventFeedbackType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.beginObject();
        if (eventFeedbackType.getFeedbackValue() != null) {
            String feedbackValue = eventFeedbackType.getFeedbackValue();
            awsJsonWriter.name("FeedbackValue");
            awsJsonWriter.value(feedbackValue);
        }
        if (eventFeedbackType.getProvider() != null) {
            feedbackValue = eventFeedbackType.getProvider();
            awsJsonWriter.name("Provider");
            awsJsonWriter.value(feedbackValue);
        }
        if (eventFeedbackType.getFeedbackDate() != null) {
            eventFeedbackType = eventFeedbackType.getFeedbackDate();
            awsJsonWriter.name("FeedbackDate");
            awsJsonWriter.value(eventFeedbackType);
        }
        awsJsonWriter.endObject();
    }

    public static EventFeedbackTypeJsonMarshaller getInstance() {
        if (instance == null) {
            instance = new EventFeedbackTypeJsonMarshaller();
        }
        return instance;
    }
}
