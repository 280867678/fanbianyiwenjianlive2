package com.amazonaws.services.cognitoidentity.model.transform;

import com.amazonaws.services.cognitoidentity.model.Credentials;
import com.amazonaws.util.json.AwsJsonWriter;
import java.util.Date;

/* loaded from: classes2.dex */
class CredentialsJsonMarshaller {

    /* renamed from: a */
    private static CredentialsJsonMarshaller f7813a;

    CredentialsJsonMarshaller() {
    }

    /* renamed from: a */
    public void m64515a(Credentials credentials, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (credentials.getAccessKeyId() != null) {
            String accessKeyId = credentials.getAccessKeyId();
            awsJsonWriter.mo61786a("AccessKeyId");
            awsJsonWriter.mo61781b(accessKeyId);
        }
        if (credentials.getSecretKey() != null) {
            String secretKey = credentials.getSecretKey();
            awsJsonWriter.mo61786a("SecretKey");
            awsJsonWriter.mo61781b(secretKey);
        }
        if (credentials.getSessionToken() != null) {
            String sessionToken = credentials.getSessionToken();
            awsJsonWriter.mo61786a("SessionToken");
            awsJsonWriter.mo61781b(sessionToken);
        }
        if (credentials.getExpiration() != null) {
            Date expiration = credentials.getExpiration();
            awsJsonWriter.mo61786a("Expiration");
            awsJsonWriter.mo61784a(expiration);
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static CredentialsJsonMarshaller m64516a() {
        if (f7813a == null) {
            f7813a = new CredentialsJsonMarshaller();
        }
        return f7813a;
    }
}
