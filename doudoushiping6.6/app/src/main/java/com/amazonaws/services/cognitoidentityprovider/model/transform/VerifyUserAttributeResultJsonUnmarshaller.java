package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.VerifyUserAttributeResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

/* loaded from: classes2.dex */
public class VerifyUserAttributeResultJsonUnmarshaller implements Unmarshaller<VerifyUserAttributeResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static VerifyUserAttributeResultJsonUnmarshaller f8124a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public VerifyUserAttributeResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        return new VerifyUserAttributeResult();
    }

    /* renamed from: a */
    public static VerifyUserAttributeResultJsonUnmarshaller m63809a() {
        if (f8124a == null) {
            f8124a = new VerifyUserAttributeResultJsonUnmarshaller();
        }
        return f8124a;
    }
}
