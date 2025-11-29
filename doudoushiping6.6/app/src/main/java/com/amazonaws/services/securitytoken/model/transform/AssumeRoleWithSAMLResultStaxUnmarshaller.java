package com.amazonaws.services.securitytoken.model.transform;

import com.amazonaws.services.securitytoken.model.AssumeRoleWithSAMLResult;
import com.amazonaws.transform.SimpleTypeStaxUnmarshallers;
import com.amazonaws.transform.StaxUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

/* loaded from: classes2.dex */
public class AssumeRoleWithSAMLResultStaxUnmarshaller implements Unmarshaller<AssumeRoleWithSAMLResult, StaxUnmarshallerContext> {

    /* renamed from: a */
    private static AssumeRoleWithSAMLResultStaxUnmarshaller f9043a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public AssumeRoleWithSAMLResult mo62018a(StaxUnmarshallerContext staxUnmarshallerContext) throws Exception {
        AssumeRoleWithSAMLResult assumeRoleWithSAMLResult = new AssumeRoleWithSAMLResult();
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
                    assumeRoleWithSAMLResult.setCredentials(CredentialsStaxUnmarshaller.m62120a().mo62018a(staxUnmarshallerContext));
                } else if (staxUnmarshallerContext.m62028a("AssumedRoleUser", i)) {
                    assumeRoleWithSAMLResult.setAssumedRoleUser(AssumedRoleUserStaxUnmarshaller.m62124a().mo62018a(staxUnmarshallerContext));
                } else if (staxUnmarshallerContext.m62028a("PackedPolicySize", i)) {
                    assumeRoleWithSAMLResult.setPackedPolicySize(SimpleTypeStaxUnmarshallers.IntegerStaxUnmarshaller.m62039a().mo62018a(staxUnmarshallerContext));
                } else if (staxUnmarshallerContext.m62028a("Subject", i)) {
                    assumeRoleWithSAMLResult.setSubject(SimpleTypeStaxUnmarshallers.StringStaxUnmarshaller.m62035a().mo62018a(staxUnmarshallerContext));
                } else if (staxUnmarshallerContext.m62028a("SubjectType", i)) {
                    assumeRoleWithSAMLResult.setSubjectType(SimpleTypeStaxUnmarshallers.StringStaxUnmarshaller.m62035a().mo62018a(staxUnmarshallerContext));
                } else if (staxUnmarshallerContext.m62028a("Issuer", i)) {
                    assumeRoleWithSAMLResult.setIssuer(SimpleTypeStaxUnmarshallers.StringStaxUnmarshaller.m62035a().mo62018a(staxUnmarshallerContext));
                } else if (staxUnmarshallerContext.m62028a("Audience", i)) {
                    assumeRoleWithSAMLResult.setAudience(SimpleTypeStaxUnmarshallers.StringStaxUnmarshaller.m62035a().mo62018a(staxUnmarshallerContext));
                } else if (staxUnmarshallerContext.m62028a("NameQualifier", i)) {
                    assumeRoleWithSAMLResult.setNameQualifier(SimpleTypeStaxUnmarshallers.StringStaxUnmarshaller.m62035a().mo62018a(staxUnmarshallerContext));
                }
            } else {
                break;
            }
        }
        return assumeRoleWithSAMLResult;
    }

    /* renamed from: a */
    public static AssumeRoleWithSAMLResultStaxUnmarshaller m62131a() {
        if (f9043a == null) {
            f9043a = new AssumeRoleWithSAMLResultStaxUnmarshaller();
        }
        return f9043a;
    }
}
