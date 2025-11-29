package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.EventRiskType;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
class EventRiskTypeJsonUnmarshaller implements Unmarshaller<EventRiskType, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static EventRiskTypeJsonUnmarshaller f8005a;

    EventRiskTypeJsonUnmarshaller() {
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public EventRiskType mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        if (!a.mo61799e()) {
            a.mo61794j();
            return null;
        }
        EventRiskType eventRiskType = new EventRiskType();
        a.mo61801c();
        while (a.mo61798f()) {
            String g = a.mo61797g();
            if (g.equals("RiskDecision")) {
                eventRiskType.setRiskDecision(SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller.m62058a().mo62018a(jsonUnmarshallerContext));
            } else if (g.equals("RiskLevel")) {
                eventRiskType.setRiskLevel(SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller.m62058a().mo62018a(jsonUnmarshallerContext));
            } else if (g.equals("CompromisedCredentialsDetected")) {
                eventRiskType.setCompromisedCredentialsDetected(SimpleTypeJsonUnmarshallers.BooleanJsonUnmarshaller.m62074a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return eventRiskType;
    }

    /* renamed from: a */
    public static EventRiskTypeJsonUnmarshaller m64093a() {
        if (f8005a == null) {
            f8005a = new EventRiskTypeJsonUnmarshaller();
        }
        return f8005a;
    }
}
