package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.AdminDisableProviderForUserResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

/* loaded from: classes2.dex */
public class AdminDisableProviderForUserResultJsonUnmarshaller implements Unmarshaller<AdminDisableProviderForUserResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static AdminDisableProviderForUserResultJsonUnmarshaller f7928a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public AdminDisableProviderForUserResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        return new AdminDisableProviderForUserResult();
    }

    /* renamed from: a */
    public static AdminDisableProviderForUserResultJsonUnmarshaller m64294a() {
        if (f7928a == null) {
            f7928a = new AdminDisableProviderForUserResultJsonUnmarshaller();
        }
        return f7928a;
    }
}
