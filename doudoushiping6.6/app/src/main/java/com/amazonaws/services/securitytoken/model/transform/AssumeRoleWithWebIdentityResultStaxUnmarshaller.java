package com.amazonaws.services.securitytoken.model.transform;

import com.amazonaws.services.securitytoken.model.AssumeRoleWithWebIdentityResult;
import com.amazonaws.transform.SimpleTypeStaxUnmarshallers;
import com.amazonaws.transform.StaxUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

/* loaded from: classes2.dex */
public class AssumeRoleWithWebIdentityResultStaxUnmarshaller implements Unmarshaller<AssumeRoleWithWebIdentityResult, StaxUnmarshallerContext> {

    /* renamed from: a */
    private static AssumeRoleWithWebIdentityResultStaxUnmarshaller f9044a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public AssumeRoleWithWebIdentityResult mo62018a(StaxUnmarshallerContext staxUnmarshallerContext) throws Exception {
        AssumeRoleWithWebIdentityResult assumeRoleWithWebIdentityResult = new AssumeRoleWithWebIdentityResult();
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
                } else if (staxUnmarshallerContext.m62028a("Credentials", i)) {
                    assumeRoleWithWebIdentityResult.setCredentials(CredentialsStaxUnmarshaller.m62120a().mo62018a(staxUnmarshallerContext));
                } else if (staxUnmarshallerContext.m62028a("SubjectFromWebIdentityToken", i)) {
                    assumeRoleWithWebIdentityResult.setSubjectFromWebIdentityToken(SimpleTypeStaxUnmarshallers.StringStaxUnmarshaller.m62035a().mo62018a(staxUnmarshallerContext));
                } else if (staxUnmarshallerContext.m62028a("AssumedRoleUser", i)) {
                    assumeRoleWithWebIdentityResult.setAssumedRoleUser(AssumedRoleUserStaxUnmarshaller.m62124a().mo62018a(staxUnmarshallerContext));
                } else if (staxUnmarshallerContext.m62028a("PackedPolicySize", i)) {
                    assumeRoleWithWebIdentityResult.setPackedPolicySize(SimpleTypeStaxUnmarshallers.IntegerStaxUnmarshaller.m62039a().mo62018a(staxUnmarshallerContext));
                } else if (staxUnmarshallerContext.m62028a("Provider", i)) {
                    assumeRoleWithWebIdentityResult.setProvider(SimpleTypeStaxUnmarshallers.StringStaxUnmarshaller.m62035a().mo62018a(staxUnmarshallerContext));
                } else if (staxUnmarshallerContext.m62028a("Audience", i)) {
                    assumeRoleWithWebIdentityResult.setAudience(SimpleTypeStaxUnmarshallers.StringStaxUnmarshaller.m62035a().mo62018a(staxUnmarshallerContext));
                }
            } else {
                break;
            }
        }
        return assumeRoleWithWebIdentityResult;
    }

    /* renamed from: a */
    public static AssumeRoleWithWebIdentityResultStaxUnmarshaller m62128a() {
        if (f9044a == null) {
            f9044a = new AssumeRoleWithWebIdentityResultStaxUnmarshaller();
        }
        return f9044a;
    }
}
