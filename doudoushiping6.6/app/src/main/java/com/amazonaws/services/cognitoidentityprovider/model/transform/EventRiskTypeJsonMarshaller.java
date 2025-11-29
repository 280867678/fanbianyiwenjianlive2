package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.EventRiskType;
import com.amazonaws.util.json.AwsJsonWriter;

/* loaded from: classes2.dex */
class EventRiskTypeJsonMarshaller {

    /* renamed from: a */
    private static EventRiskTypeJsonMarshaller f8004a;

    EventRiskTypeJsonMarshaller() {
    }

    /* renamed from: a */
    public void m64094a(EventRiskType eventRiskType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (eventRiskType.getRiskDecision() != null) {
            String riskDecision = eventRiskType.getRiskDecision();
            awsJsonWriter.mo61786a("RiskDecision");
            awsJsonWriter.mo61781b(riskDecision);
        }
        if (eventRiskType.getRiskLevel() != null) {
            String riskLevel = eventRiskType.getRiskLevel();
            awsJsonWriter.mo61786a("RiskLevel");
            awsJsonWriter.mo61781b(riskLevel);
        }
        if (eventRiskType.getCompromisedCredentialsDetected() != null) {
            Boolean compromisedCredentialsDetected = eventRiskType.getCompromisedCredentialsDetected();
            awsJsonWriter.mo61786a("CompromisedCredentialsDetected");
            awsJsonWriter.mo61783a(compromisedCredentialsDetected.booleanValue());
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static EventRiskTypeJsonMarshaller m64095a() {
        if (f8004a == null) {
            f8004a = new EventRiskTypeJsonMarshaller();
        }
        return f8004a;
    }
}
