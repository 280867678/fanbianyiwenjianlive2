package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.SmsConfigurationType;
import com.amazonaws.util.json.AwsJsonWriter;

/* loaded from: classes2.dex */
class SmsConfigurationTypeJsonMarshaller {

    /* renamed from: a */
    private static SmsConfigurationTypeJsonMarshaller f8076a;

    SmsConfigurationTypeJsonMarshaller() {
    }

    /* renamed from: a */
    public void m63919a(SmsConfigurationType smsConfigurationType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (smsConfigurationType.getSnsCallerArn() != null) {
            String snsCallerArn = smsConfigurationType.getSnsCallerArn();
            awsJsonWriter.mo61786a("SnsCallerArn");
            awsJsonWriter.mo61781b(snsCallerArn);
        }
        if (smsConfigurationType.getExternalId() != null) {
            String externalId = smsConfigurationType.getExternalId();
            awsJsonWriter.mo61786a("ExternalId");
            awsJsonWriter.mo61781b(externalId);
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static SmsConfigurationTypeJsonMarshaller m63920a() {
        if (f8076a == null) {
            f8076a = new SmsConfigurationTypeJsonMarshaller();
        }
        return f8076a;
    }
}
