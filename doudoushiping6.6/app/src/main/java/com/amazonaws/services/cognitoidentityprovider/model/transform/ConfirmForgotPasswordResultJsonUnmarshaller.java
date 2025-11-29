package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.ConfirmForgotPasswordResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

/* loaded from: classes2.dex */
public class ConfirmForgotPasswordResultJsonUnmarshaller implements Unmarshaller<ConfirmForgotPasswordResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static ConfirmForgotPasswordResultJsonUnmarshaller f7968a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ConfirmForgotPasswordResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        return new ConfirmForgotPasswordResult();
    }

    /* renamed from: a */
    public static ConfirmForgotPasswordResultJsonUnmarshaller m64190a() {
        if (f7968a == null) {
            f7968a = new ConfirmForgotPasswordResultJsonUnmarshaller();
        }
        return f7968a;
    }
}
