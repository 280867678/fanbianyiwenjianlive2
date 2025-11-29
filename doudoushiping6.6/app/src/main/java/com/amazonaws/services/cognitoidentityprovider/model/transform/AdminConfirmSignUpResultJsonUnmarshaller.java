package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.AdminConfirmSignUpResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

/* loaded from: classes2.dex */
public class AdminConfirmSignUpResultJsonUnmarshaller implements Unmarshaller<AdminConfirmSignUpResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static AdminConfirmSignUpResultJsonUnmarshaller f7923a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public AdminConfirmSignUpResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        return new AdminConfirmSignUpResult();
    }

    /* renamed from: a */
    public static AdminConfirmSignUpResultJsonUnmarshaller m64308a() {
        if (f7923a == null) {
            f7923a = new AdminConfirmSignUpResultJsonUnmarshaller();
        }
        return f7923a;
    }
}
