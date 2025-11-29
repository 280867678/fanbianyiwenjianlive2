package com.amazonaws.services.securitytoken.model.transform;

import com.amazonaws.services.securitytoken.model.DecodeAuthorizationMessageResult;
import com.amazonaws.transform.SimpleTypeStaxUnmarshallers;
import com.amazonaws.transform.StaxUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

/* loaded from: classes2.dex */
public class DecodeAuthorizationMessageResultStaxUnmarshaller implements Unmarshaller<DecodeAuthorizationMessageResult, StaxUnmarshallerContext> {

    /* renamed from: a */
    private static DecodeAuthorizationMessageResultStaxUnmarshaller f9049a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public DecodeAuthorizationMessageResult mo62018a(StaxUnmarshallerContext staxUnmarshallerContext) throws Exception {
        DecodeAuthorizationMessageResult decodeAuthorizationMessageResult = new DecodeAuthorizationMessageResult();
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
                } else if (staxUnmarshallerContext.m62028a("DecodedMessage", i)) {
                    decodeAuthorizationMessageResult.setDecodedMessage(SimpleTypeStaxUnmarshallers.StringStaxUnmarshaller.m62035a().mo62018a(staxUnmarshallerContext));
                }
            } else {
                break;
            }
        }
        return decodeAuthorizationMessageResult;
    }

    /* renamed from: a */
    public static DecodeAuthorizationMessageResultStaxUnmarshaller m62117a() {
        if (f9049a == null) {
            f9049a = new DecodeAuthorizationMessageResultStaxUnmarshaller();
        }
        return f9049a;
    }
}
