package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.AdminEnableUserResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

/* loaded from: classes2.dex */
public class AdminEnableUserResultJsonUnmarshaller implements Unmarshaller<AdminEnableUserResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static AdminEnableUserResultJsonUnmarshaller f7930a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public AdminEnableUserResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        return new AdminEnableUserResult();
    }

    /* renamed from: a */
    public static AdminEnableUserResultJsonUnmarshaller m64288a() {
        if (f7930a == null) {
            f7930a = new AdminEnableUserResultJsonUnmarshaller();
        }
        return f7930a;
    }
}
