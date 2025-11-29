package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.SoftwareTokenMfaSettingsType;
import com.amazonaws.util.json.AwsJsonWriter;

/* loaded from: classes2.dex */
class SoftwareTokenMfaSettingsTypeJsonMarshaller {

    /* renamed from: a */
    private static SoftwareTokenMfaSettingsTypeJsonMarshaller f8082a;

    SoftwareTokenMfaSettingsTypeJsonMarshaller() {
    }

    /* renamed from: a */
    public void m63907a(SoftwareTokenMfaSettingsType softwareTokenMfaSettingsType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (softwareTokenMfaSettingsType.getEnabled() != null) {
            Boolean enabled = softwareTokenMfaSettingsType.getEnabled();
            awsJsonWriter.mo61786a("Enabled");
            awsJsonWriter.mo61783a(enabled.booleanValue());
        }
        if (softwareTokenMfaSettingsType.getPreferredMfa() != null) {
            Boolean preferredMfa = softwareTokenMfaSettingsType.getPreferredMfa();
            awsJsonWriter.mo61786a("PreferredMfa");
            awsJsonWriter.mo61783a(preferredMfa.booleanValue());
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static SoftwareTokenMfaSettingsTypeJsonMarshaller m63908a() {
        if (f8082a == null) {
            f8082a = new SoftwareTokenMfaSettingsTypeJsonMarshaller();
        }
        return f8082a;
    }
}
