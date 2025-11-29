package com.amazonaws.services.securitytoken.model.transform;

import com.amazonaws.services.securitytoken.model.AssumeRoleResult;
import com.amazonaws.transform.SimpleTypeStaxUnmarshallers;
import com.amazonaws.transform.StaxUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

/* loaded from: classes2.dex */
public class AssumeRoleResultStaxUnmarshaller implements Unmarshaller<AssumeRoleResult, StaxUnmarshallerContext> {

    /* renamed from: a */
    private static AssumeRoleResultStaxUnmarshaller f9042a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public AssumeRoleResult mo62018a(StaxUnmarshallerContext staxUnmarshallerContext) throws Exception {
        AssumeRoleResult assumeRoleResult = new AssumeRoleResult();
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
                    assumeRoleResult.setCredentials(CredentialsStaxUnmarshaller.m62120a().mo62018a(staxUnmarshallerContext));
                } else if (staxUnmarshallerContext.m62028a("AssumedRoleUser", i)) {
                    assumeRoleResult.setAssumedRoleUser(AssumedRoleUserStaxUnmarshaller.m62124a().mo62018a(staxUnmarshallerContext));
                } else if (staxUnmarshallerContext.m62028a("PackedPolicySize", i)) {
                    assumeRoleResult.setPackedPolicySize(SimpleTypeStaxUnmarshallers.IntegerStaxUnmarshaller.m62039a().mo62018a(staxUnmarshallerContext));
                }
            } else {
                break;
            }
        }
        return assumeRoleResult;
    }

    /* renamed from: a */
    public static AssumeRoleResultStaxUnmarshaller m62134a() {
        if (f9042a == null) {
            f9042a = new AssumeRoleResultStaxUnmarshaller();
        }
        return f9042a;
    }
}
