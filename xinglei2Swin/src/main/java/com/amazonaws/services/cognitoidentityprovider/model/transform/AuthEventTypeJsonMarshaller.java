package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.AuthEventType;
import com.amazonaws.services.cognitoidentityprovider.model.ChallengeResponseType;
import com.amazonaws.services.cognitoidentityprovider.model.EventContextDataType;
import com.amazonaws.services.cognitoidentityprovider.model.EventRiskType;
import com.amazonaws.util.json.AwsJsonWriter;
import java.util.Date;
import java.util.List;

class AuthEventTypeJsonMarshaller {
    private static AuthEventTypeJsonMarshaller instance;

    AuthEventTypeJsonMarshaller() {
    }

    public void marshall(AuthEventType authEventType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.beginObject();
        if (authEventType.getEventId() != null) {
            String eventId = authEventType.getEventId();
            awsJsonWriter.name("EventId");
            awsJsonWriter.value(eventId);
        }
        if (authEventType.getEventType() != null) {
            eventId = authEventType.getEventType();
            awsJsonWriter.name("EventType");
            awsJsonWriter.value(eventId);
        }
        if (authEventType.getCreationDate() != null) {
            Date creationDate = authEventType.getCreationDate();
            awsJsonWriter.name("CreationDate");
            awsJsonWriter.value(creationDate);
        }
        if (authEventType.getEventResponse() != null) {
            eventId = authEventType.getEventResponse();
            awsJsonWriter.name("EventResponse");
            awsJsonWriter.value(eventId);
        }
        if (authEventType.getEventRisk() != null) {
            EventRiskType eventRisk = authEventType.getEventRisk();
            awsJsonWriter.name("EventRisk");
            EventRiskTypeJsonMarshaller.getInstance().marshall(eventRisk, awsJsonWriter);
        }
        if (authEventType.getChallengeResponses() != null) {
            List<ChallengeResponseType> challengeResponses = authEventType.getChallengeResponses();
            awsJsonWriter.name("ChallengeResponses");
            awsJsonWriter.beginArray();
            for (ChallengeResponseType challengeResponseType : challengeResponses) {
                if (challengeResponseType != null) {
                    ChallengeResponseTypeJsonMarshaller.getInstance().marshall(challengeResponseType, awsJsonWriter);
                }
            }
            awsJsonWriter.endArray();
        }
        if (authEventType.getEventContextData() != null) {
            EventContextDataType eventContextData = authEventType.getEventContextData();
            awsJsonWriter.name("EventContextData");
            EventContextDataTypeJsonMarshaller.getInstance().marshall(eventContextData, awsJsonWriter);
        }
        if (authEventType.getEventFeedback() != null) {
            authEventType = authEventType.getEventFeedback();
            awsJsonWriter.name("EventFeedback");
            EventFeedbackTypeJsonMarshaller.getInstance().marshall(authEventType, awsJsonWriter);
        }
        awsJsonWriter.endObject();
    }

    public static AuthEventTypeJsonMarshaller getInstance() {
        if (instance == null) {
            instance = new AuthEventTypeJsonMarshaller();
        }
        return instance;
    }
}
