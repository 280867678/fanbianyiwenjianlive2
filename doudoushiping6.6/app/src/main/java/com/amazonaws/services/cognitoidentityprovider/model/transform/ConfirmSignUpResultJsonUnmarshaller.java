package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.ConfirmSignUpResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

/* loaded from: classes2.dex */
public class ConfirmSignUpResultJsonUnmarshaller implements Unmarshaller<ConfirmSignUpResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static ConfirmSignUpResultJsonUnmarshaller f7969a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ConfirmSignUpResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        return new ConfirmSignUpResult();
    }

    /* renamed from: a */
    public static ConfirmSignUpResultJsonUnmarshaller m64187a() {
        if (f7969a == null) {
            f7969a = new ConfirmSignUpResultJsonUnmarshaller();
        }
        return f7969a;
    }
}
