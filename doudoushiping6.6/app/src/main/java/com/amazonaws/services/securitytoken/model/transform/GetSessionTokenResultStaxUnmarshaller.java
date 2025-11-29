package com.amazonaws.services.securitytoken.model.transform;

import com.amazonaws.services.securitytoken.model.GetSessionTokenResult;
import com.amazonaws.transform.StaxUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

/* loaded from: classes2.dex */
public class GetSessionTokenResultStaxUnmarshaller implements Unmarshaller<GetSessionTokenResult, StaxUnmarshallerContext> {

    /* renamed from: a */
    private static GetSessionTokenResultStaxUnmarshaller f9055a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public GetSessionTokenResult mo62018a(StaxUnmarshallerContext staxUnmarshallerContext) throws Exception {
        GetSessionTokenResult getSessionTokenResult = new GetSessionTokenResult();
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
                    getSessionTokenResult.setCredentials(CredentialsStaxUnmarshaller.m62120a().mo62018a(staxUnmarshallerContext));
                }
            } else {
                break;
            }
        }
        return getSessionTokenResult;
    }

    /* renamed from: a */
    public static GetSessionTokenResultStaxUnmarshaller m62101a() {
        if (f9055a == null) {
            f9055a = new GetSessionTokenResultStaxUnmarshaller();
        }
        return f9055a;
    }
}
