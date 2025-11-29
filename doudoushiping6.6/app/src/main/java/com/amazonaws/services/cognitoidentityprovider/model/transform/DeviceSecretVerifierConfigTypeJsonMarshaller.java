package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.DeviceSecretVerifierConfigType;
import com.amazonaws.util.json.AwsJsonWriter;

/* loaded from: classes2.dex */
class DeviceSecretVerifierConfigTypeJsonMarshaller {

    /* renamed from: a */
    private static DeviceSecretVerifierConfigTypeJsonMarshaller f7992a;

    DeviceSecretVerifierConfigTypeJsonMarshaller() {
    }

    /* renamed from: a */
    public void m64118a(DeviceSecretVerifierConfigType deviceSecretVerifierConfigType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (deviceSecretVerifierConfigType.getPasswordVerifier() != null) {
            String passwordVerifier = deviceSecretVerifierConfigType.getPasswordVerifier();
            awsJsonWriter.mo61786a("PasswordVerifier");
            awsJsonWriter.mo61781b(passwordVerifier);
        }
        if (deviceSecretVerifierConfigType.getSalt() != null) {
            String salt = deviceSecretVerifierConfigType.getSalt();
            awsJsonWriter.mo61786a("Salt");
            awsJsonWriter.mo61781b(salt);
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static DeviceSecretVerifierConfigTypeJsonMarshaller m64119a() {
        if (f7992a == null) {
            f7992a = new DeviceSecretVerifierConfigTypeJsonMarshaller();
        }
        return f7992a;
    }
}
