package com.amazonaws.services.securitytoken.model.transform;

import com.amazonaws.services.securitytoken.model.GetCallerIdentityResult;
import com.amazonaws.transform.SimpleTypeStaxUnmarshallers;
import com.amazonaws.transform.StaxUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

/* loaded from: classes2.dex */
public class GetCallerIdentityResultStaxUnmarshaller implements Unmarshaller<GetCallerIdentityResult, StaxUnmarshallerContext> {

    /* renamed from: a */
    private static GetCallerIdentityResultStaxUnmarshaller f9053a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public GetCallerIdentityResult mo62018a(StaxUnmarshallerContext staxUnmarshallerContext) throws Exception {
        GetCallerIdentityResult getCallerIdentityResult = new GetCallerIdentityResult();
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
                } else if (staxUnmarshallerContext.m62028a("UserId", i)) {
                    getCallerIdentityResult.setUserId(SimpleTypeStaxUnmarshallers.StringStaxUnmarshaller.m62035a().mo62018a(staxUnmarshallerContext));
                } else if (staxUnmarshallerContext.m62028a("Account", i)) {
                    getCallerIdentityResult.setAccount(SimpleTypeStaxUnmarshallers.StringStaxUnmarshaller.m62035a().mo62018a(staxUnmarshallerContext));
                } else if (staxUnmarshallerContext.m62028a("Arn", i)) {
                    getCallerIdentityResult.setArn(SimpleTypeStaxUnmarshallers.StringStaxUnmarshaller.m62035a().mo62018a(staxUnmarshallerContext));
                }
            } else {
                break;
            }
        }
        return getCallerIdentityResult;
    }

    /* renamed from: a */
    public static GetCallerIdentityResultStaxUnmarshaller m62107a() {
        if (f9053a == null) {
            f9053a = new GetCallerIdentityResultStaxUnmarshaller();
        }
        return f9053a;
    }
}
