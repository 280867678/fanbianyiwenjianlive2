package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.SmsConfigurationType;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
class SmsConfigurationTypeJsonUnmarshaller implements Unmarshaller<SmsConfigurationType, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static SmsConfigurationTypeJsonUnmarshaller f8077a;

    SmsConfigurationTypeJsonUnmarshaller() {
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public SmsConfigurationType mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        if (!a.mo61799e()) {
            a.mo61794j();
            return null;
        }
        SmsConfigurationType smsConfigurationType = new SmsConfigurationType();
        a.mo61801c();
        while (a.mo61798f()) {
            String g = a.mo61797g();
            if (g.equals("SnsCallerArn")) {
                smsConfigurationType.setSnsCallerArn(SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller.m62058a().mo62018a(jsonUnmarshallerContext));
            } else if (g.equals("ExternalId")) {
                smsConfigurationType.setExternalId(SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller.m62058a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return smsConfigurationType;
    }

    /* renamed from: a */
    public static SmsConfigurationTypeJsonUnmarshaller m63918a() {
        if (f8077a == null) {
            f8077a = new SmsConfigurationTypeJsonUnmarshaller();
        }
        return f8077a;
    }
}
