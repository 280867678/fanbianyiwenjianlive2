package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.ChangePasswordResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

/* loaded from: classes2.dex */
public class ChangePasswordResultJsonUnmarshaller implements Unmarshaller<ChangePasswordResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static ChangePasswordResultJsonUnmarshaller f7960a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ChangePasswordResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        return new ChangePasswordResult();
    }

    /* renamed from: a */
    public static ChangePasswordResultJsonUnmarshaller m64208a() {
        if (f7960a == null) {
            f7960a = new ChangePasswordResultJsonUnmarshaller();
        }
        return f7960a;
    }
}
