package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.SMSMfaSettingsType;
import com.amazonaws.util.json.AwsJsonWriter;

/* loaded from: classes2.dex */
class SMSMfaSettingsTypeJsonMarshaller {

    /* renamed from: a */
    private static SMSMfaSettingsTypeJsonMarshaller f8066a;

    SMSMfaSettingsTypeJsonMarshaller() {
    }

    /* renamed from: a */
    public void m63945a(SMSMfaSettingsType sMSMfaSettingsType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (sMSMfaSettingsType.getEnabled() != null) {
            Boolean enabled = sMSMfaSettingsType.getEnabled();
            awsJsonWriter.mo61786a("Enabled");
            awsJsonWriter.mo61783a(enabled.booleanValue());
        }
        if (sMSMfaSettingsType.getPreferredMfa() != null) {
            Boolean preferredMfa = sMSMfaSettingsType.getPreferredMfa();
            awsJsonWriter.mo61786a("PreferredMfa");
            awsJsonWriter.mo61783a(preferredMfa.booleanValue());
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static SMSMfaSettingsTypeJsonMarshaller m63946a() {
        if (f8066a == null) {
            f8066a = new SMSMfaSettingsTypeJsonMarshaller();
        }
        return f8066a;
    }
}
