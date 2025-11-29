package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.SoftwareTokenMfaConfigType;
import com.amazonaws.util.json.AwsJsonWriter;

/* loaded from: classes2.dex */
class SoftwareTokenMfaConfigTypeJsonMarshaller {

    /* renamed from: a */
    private static SoftwareTokenMfaConfigTypeJsonMarshaller f8080a;

    SoftwareTokenMfaConfigTypeJsonMarshaller() {
    }

    /* renamed from: a */
    public void m63911a(SoftwareTokenMfaConfigType softwareTokenMfaConfigType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (softwareTokenMfaConfigType.getEnabled() != null) {
            Boolean enabled = softwareTokenMfaConfigType.getEnabled();
            awsJsonWriter.mo61786a("Enabled");
            awsJsonWriter.mo61783a(enabled.booleanValue());
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static SoftwareTokenMfaConfigTypeJsonMarshaller m63912a() {
        if (f8080a == null) {
            f8080a = new SoftwareTokenMfaConfigTypeJsonMarshaller();
        }
        return f8080a;
    }
}
