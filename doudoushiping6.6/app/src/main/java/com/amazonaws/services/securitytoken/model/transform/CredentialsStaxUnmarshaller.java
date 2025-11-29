package com.amazonaws.services.securitytoken.model.transform;

import com.amazonaws.services.securitytoken.model.Credentials;
import com.amazonaws.transform.SimpleTypeStaxUnmarshallers;
import com.amazonaws.transform.StaxUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

/* loaded from: classes2.dex */
class CredentialsStaxUnmarshaller implements Unmarshaller<Credentials, StaxUnmarshallerContext> {

    /* renamed from: a */
    private static CredentialsStaxUnmarshaller f9048a;

    CredentialsStaxUnmarshaller() {
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Credentials mo62018a(StaxUnmarshallerContext staxUnmarshallerContext) throws Exception {
        Credentials credentials = new Credentials();
        int b = staxUnmarshallerContext.m62026b();
        int i = b + 1;
        if (staxUnmarshallerContext.m62024c()) {
            i += 2;
        }
        while (true) {
            int d = staxUnmarshallerContext.m62023d();
            if (d != 1) {
                if (d != 2) {
                    if (d == 3 && staxUnmarshallerContext.m62026b() < b) {
                        break;
                    }
                } else if (staxUnmarshallerContext.m62028a("AccessKeyId", i)) {
                    credentials.setAccessKeyId(SimpleTypeStaxUnmarshallers.StringStaxUnmarshaller.m62035a().mo62018a(staxUnmarshallerContext));
                } else if (staxUnmarshallerContext.m62028a("SecretAccessKey", i)) {
                    credentials.setSecretAccessKey(SimpleTypeStaxUnmarshallers.StringStaxUnmarshaller.m62035a().mo62018a(staxUnmarshallerContext));
                } else if (staxUnmarshallerContext.m62028a("SessionToken", i)) {
                    credentials.setSessionToken(SimpleTypeStaxUnmarshallers.StringStaxUnmarshaller.m62035a().mo62018a(staxUnmarshallerContext));
                } else if (staxUnmarshallerContext.m62028a("Expiration", i)) {
                    credentials.setExpiration(SimpleTypeStaxUnmarshallers.DateStaxUnmarshaller.m62045a().mo62018a(staxUnmarshallerContext));
                }
            } else {
                break;
            }
        }
        return credentials;
    }

    /* renamed from: a */
    public static CredentialsStaxUnmarshaller m62120a() {
        if (f9048a == null) {
            f9048a = new CredentialsStaxUnmarshaller();
        }
        return f9048a;
    }
}
