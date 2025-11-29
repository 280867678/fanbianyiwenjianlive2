package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.SmsConfigurationType;
import com.amazonaws.services.cognitoidentityprovider.model.SmsMfaConfigType;
import com.amazonaws.util.json.AwsJsonWriter;

/* loaded from: classes2.dex */
class SmsMfaConfigTypeJsonMarshaller {

    /* renamed from: a */
    private static SmsMfaConfigTypeJsonMarshaller f8078a;

    SmsMfaConfigTypeJsonMarshaller() {
    }

    /* renamed from: a */
    public void m63915a(SmsMfaConfigType smsMfaConfigType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (smsMfaConfigType.getSmsAuthenticationMessage() != null) {
            String smsAuthenticationMessage = smsMfaConfigType.getSmsAuthenticationMessage();
            awsJsonWriter.mo61786a("SmsAuthenticationMessage");
            awsJsonWriter.mo61781b(smsAuthenticationMessage);
        }
        if (smsMfaConfigType.getSmsConfiguration() != null) {
            SmsConfigurationType smsConfiguration = smsMfaConfigType.getSmsConfiguration();
            awsJsonWriter.mo61786a("SmsConfiguration");
            SmsConfigurationTypeJsonMarshaller.m63920a().m63919a(smsConfiguration, awsJsonWriter);
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static SmsMfaConfigTypeJsonMarshaller m63916a() {
        if (f8078a == null) {
            f8078a = new SmsMfaConfigTypeJsonMarshaller();
        }
        return f8078a;
    }
}
