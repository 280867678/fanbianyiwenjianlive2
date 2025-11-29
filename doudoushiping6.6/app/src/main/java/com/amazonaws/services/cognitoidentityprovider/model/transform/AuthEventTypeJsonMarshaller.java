package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.AuthEventType;
import com.amazonaws.services.cognitoidentityprovider.model.ChallengeResponseType;
import com.amazonaws.services.cognitoidentityprovider.model.EventContextDataType;
import com.amazonaws.services.cognitoidentityprovider.model.EventFeedbackType;
import com.amazonaws.services.cognitoidentityprovider.model.EventRiskType;
import com.amazonaws.util.json.AwsJsonWriter;
import java.util.Date;
import java.util.List;

/* loaded from: classes2.dex */
class AuthEventTypeJsonMarshaller {

    /* renamed from: a */
    private static AuthEventTypeJsonMarshaller f7954a;

    AuthEventTypeJsonMarshaller() {
    }

    /* renamed from: a */
    public void m64220a(AuthEventType authEventType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (authEventType.getEventId() != null) {
            String eventId = authEventType.getEventId();
            awsJsonWriter.mo61786a("EventId");
            awsJsonWriter.mo61781b(eventId);
        }
        if (authEventType.getEventType() != null) {
            String eventType = authEventType.getEventType();
            awsJsonWriter.mo61786a("EventType");
            awsJsonWriter.mo61781b(eventType);
        }
        if (authEventType.getCreationDate() != null) {
            Date creationDate = authEventType.getCreationDate();
            awsJsonWriter.mo61786a("CreationDate");
            awsJsonWriter.mo61784a(creationDate);
        }
        if (authEventType.getEventResponse() != null) {
            String eventResponse = authEventType.getEventResponse();
            awsJsonWriter.mo61786a("EventResponse");
            awsJsonWriter.mo61781b(eventResponse);
        }
        if (authEventType.getEventRisk() != null) {
            EventRiskType eventRisk = authEventType.getEventRisk();
            awsJsonWriter.mo61786a("EventRisk");
            EventRiskTypeJsonMarshaller.m64095a().m64094a(eventRisk, awsJsonWriter);
        }
        if (authEventType.getChallengeResponses() != null) {
            List<ChallengeResponseType> challengeResponses = authEventType.getChallengeResponses();
            awsJsonWriter.mo61786a("ChallengeResponses");
            awsJsonWriter.mo61790a();
            for (ChallengeResponseType challengeResponseType : challengeResponses) {
                if (challengeResponseType != null) {
                    ChallengeResponseTypeJsonMarshaller.m64213a().m64212a(challengeResponseType, awsJsonWriter);
                }
            }
            awsJsonWriter.mo61782b();
        }
        if (authEventType.getEventContextData() != null) {
            EventContextDataType eventContextData = authEventType.getEventContextData();
            awsJsonWriter.mo61786a("EventContextData");
            EventContextDataTypeJsonMarshaller.m64103a().m64102a(eventContextData, awsJsonWriter);
        }
        if (authEventType.getEventFeedback() != null) {
            EventFeedbackType eventFeedback = authEventType.getEventFeedback();
            awsJsonWriter.mo61786a("EventFeedback");
            EventFeedbackTypeJsonMarshaller.m64099a().m64098a(eventFeedback, awsJsonWriter);
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static AuthEventTypeJsonMarshaller m64221a() {
        if (f7954a == null) {
            f7954a = new AuthEventTypeJsonMarshaller();
        }
        return f7954a;
    }
}
