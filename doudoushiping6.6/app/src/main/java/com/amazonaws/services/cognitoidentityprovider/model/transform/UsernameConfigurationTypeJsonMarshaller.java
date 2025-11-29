package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.UsernameConfigurationType;
import com.amazonaws.util.json.AwsJsonWriter;

/* loaded from: classes2.dex */
class UsernameConfigurationTypeJsonMarshaller {

    /* renamed from: a */
    private static UsernameConfigurationTypeJsonMarshaller f8119a;

    UsernameConfigurationTypeJsonMarshaller() {
    }

    /* renamed from: a */
    public void m63820a(UsernameConfigurationType usernameConfigurationType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (usernameConfigurationType.getCaseSensitive() != null) {
            Boolean caseSensitive = usernameConfigurationType.getCaseSensitive();
            awsJsonWriter.mo61786a("CaseSensitive");
            awsJsonWriter.mo61783a(caseSensitive.booleanValue());
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static UsernameConfigurationTypeJsonMarshaller m63821a() {
        if (f8119a == null) {
            f8119a = new UsernameConfigurationTypeJsonMarshaller();
        }
        return f8119a;
    }
}
