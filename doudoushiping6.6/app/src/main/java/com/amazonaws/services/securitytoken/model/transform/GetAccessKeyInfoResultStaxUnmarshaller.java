package com.amazonaws.services.securitytoken.model.transform;

import com.amazonaws.services.securitytoken.model.GetAccessKeyInfoResult;
import com.amazonaws.transform.SimpleTypeStaxUnmarshallers;
import com.amazonaws.transform.StaxUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

/* loaded from: classes2.dex */
public class GetAccessKeyInfoResultStaxUnmarshaller implements Unmarshaller<GetAccessKeyInfoResult, StaxUnmarshallerContext> {

    /* renamed from: a */
    private static GetAccessKeyInfoResultStaxUnmarshaller f9052a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public GetAccessKeyInfoResult mo62018a(StaxUnmarshallerContext staxUnmarshallerContext) throws Exception {
        GetAccessKeyInfoResult getAccessKeyInfoResult = new GetAccessKeyInfoResult();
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
                } else if (staxUnmarshallerContext.m62028a("Account", i)) {
                    getAccessKeyInfoResult.setAccount(SimpleTypeStaxUnmarshallers.StringStaxUnmarshaller.m62035a().mo62018a(staxUnmarshallerContext));
                }
            } else {
                break;
            }
        }
        return getAccessKeyInfoResult;
    }

    /* renamed from: a */
    public static GetAccessKeyInfoResultStaxUnmarshaller m62110a() {
        if (f9052a == null) {
            f9052a = new GetAccessKeyInfoResultStaxUnmarshaller();
        }
        return f9052a;
    }
}
