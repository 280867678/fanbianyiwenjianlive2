package com.amazonaws.services.securitytoken.model.transform;

import com.amazonaws.Request;
import com.amazonaws.services.securitytoken.model.Credentials;
import com.amazonaws.util.StringUtils;

/* loaded from: classes2.dex */
class CredentialsStaxMarshaller {

    /* renamed from: a */
    private static CredentialsStaxMarshaller f9047a;

    CredentialsStaxMarshaller() {
    }

    /* renamed from: a */
    public void m62121a(Credentials credentials, Request<?> request, String str) {
        if (credentials.getAccessKeyId() != null) {
            request.mo66324b(str + "AccessKeyId", StringUtils.m61900a(credentials.getAccessKeyId()));
        }
        if (credentials.getSecretAccessKey() != null) {
            request.mo66324b(str + "SecretAccessKey", StringUtils.m61900a(credentials.getSecretAccessKey()));
        }
        if (credentials.getSessionToken() != null) {
            request.mo66324b(str + "SessionToken", StringUtils.m61900a(credentials.getSessionToken()));
        }
        if (credentials.getExpiration() != null) {
            request.mo66324b(str + "Expiration", StringUtils.m61893a(credentials.getExpiration()));
        }
    }

    /* renamed from: a */
    public static CredentialsStaxMarshaller m62122a() {
        if (f9047a == null) {
            f9047a = new CredentialsStaxMarshaller();
        }
        return f9047a;
    }
}
