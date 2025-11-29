package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.EventRiskType;
import com.amazonaws.util.json.AwsJsonWriter;

class EventRiskTypeJsonMarshaller {
    private static EventRiskTypeJsonMarshaller instance;

    EventRiskTypeJsonMarshaller() {
    }

    public void marshall(EventRiskType eventRiskType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.beginObject();
        if (eventRiskType.getRiskDecision() != null) {
            String riskDecision = eventRiskType.getRiskDecision();
            awsJsonWriter.name("RiskDecision");
            awsJsonWriter.value(riskDecision);
        }
        if (eventRiskType.getRiskLevel() != null) {
            riskDecision = eventRiskType.getRiskLevel();
            awsJsonWriter.name("RiskLevel");
            awsJsonWriter.value(riskDecision);
        }
        if (eventRiskType.getCompromisedCredentialsDetected() != null) {
            eventRiskType = eventRiskType.getCompromisedCredentialsDetected();
            awsJsonWriter.name("CompromisedCredentialsDetected");
            awsJsonWriter.value(eventRiskType.booleanValue());
        }
        awsJsonWriter.endObject();
    }

    public static EventRiskTypeJsonMarshaller getInstance() {
        if (instance == null) {
            instance = new EventRiskTypeJsonMarshaller();
        }
        return instance;
    }
}
