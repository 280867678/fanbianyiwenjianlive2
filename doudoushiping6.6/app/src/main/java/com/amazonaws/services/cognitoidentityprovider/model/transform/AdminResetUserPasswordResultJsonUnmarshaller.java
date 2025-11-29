package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.AdminResetUserPasswordResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

/* loaded from: classes2.dex */
public class AdminResetUserPasswordResultJsonUnmarshaller implements Unmarshaller<AdminResetUserPasswordResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static AdminResetUserPasswordResultJsonUnmarshaller f7938a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public AdminResetUserPasswordResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        return new AdminResetUserPasswordResult();
    }

    /* renamed from: a */
    public static AdminResetUserPasswordResultJsonUnmarshaller m64262a() {
        if (f7938a == null) {
            f7938a = new AdminResetUserPasswordResultJsonUnmarshaller();
        }
        return f7938a;
    }
}
