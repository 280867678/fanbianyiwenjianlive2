package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.AdminLinkProviderForUserResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

/* loaded from: classes2.dex */
public class AdminLinkProviderForUserResultJsonUnmarshaller implements Unmarshaller<AdminLinkProviderForUserResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static AdminLinkProviderForUserResultJsonUnmarshaller f7934a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public AdminLinkProviderForUserResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        return new AdminLinkProviderForUserResult();
    }

    /* renamed from: a */
    public static AdminLinkProviderForUserResultJsonUnmarshaller m64275a() {
        if (f7934a == null) {
            f7934a = new AdminLinkProviderForUserResultJsonUnmarshaller();
        }
        return f7934a;
    }
}
