package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.DeleteUserAttributesResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

/* loaded from: classes2.dex */
public class DeleteUserAttributesResultJsonUnmarshaller implements Unmarshaller<DeleteUserAttributesResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static DeleteUserAttributesResultJsonUnmarshaller f7981a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public DeleteUserAttributesResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        return new DeleteUserAttributesResult();
    }

    /* renamed from: a */
    public static DeleteUserAttributesResultJsonUnmarshaller m64152a() {
        if (f7981a == null) {
            f7981a = new DeleteUserAttributesResultJsonUnmarshaller();
        }
        return f7981a;
    }
}
