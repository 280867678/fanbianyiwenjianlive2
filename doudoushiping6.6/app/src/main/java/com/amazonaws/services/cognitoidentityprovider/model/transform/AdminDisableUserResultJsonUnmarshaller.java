package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.AdminDisableUserResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

/* loaded from: classes2.dex */
public class AdminDisableUserResultJsonUnmarshaller implements Unmarshaller<AdminDisableUserResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static AdminDisableUserResultJsonUnmarshaller f7929a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public AdminDisableUserResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        return new AdminDisableUserResult();
    }

    /* renamed from: a */
    public static AdminDisableUserResultJsonUnmarshaller m64291a() {
        if (f7929a == null) {
            f7929a = new AdminDisableUserResultJsonUnmarshaller();
        }
        return f7929a;
    }
}
