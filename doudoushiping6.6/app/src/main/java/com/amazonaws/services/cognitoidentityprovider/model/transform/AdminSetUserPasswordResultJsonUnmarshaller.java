package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.AdminSetUserPasswordResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

/* loaded from: classes2.dex */
public class AdminSetUserPasswordResultJsonUnmarshaller implements Unmarshaller<AdminSetUserPasswordResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static AdminSetUserPasswordResultJsonUnmarshaller f7941a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public AdminSetUserPasswordResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        return new AdminSetUserPasswordResult();
    }

    /* renamed from: a */
    public static AdminSetUserPasswordResultJsonUnmarshaller m64253a() {
        if (f7941a == null) {
            f7941a = new AdminSetUserPasswordResultJsonUnmarshaller();
        }
        return f7941a;
    }
}
