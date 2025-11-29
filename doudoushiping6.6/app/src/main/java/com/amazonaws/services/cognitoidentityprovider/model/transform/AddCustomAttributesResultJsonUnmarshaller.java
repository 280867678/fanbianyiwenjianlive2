package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.AddCustomAttributesResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

/* loaded from: classes2.dex */
public class AddCustomAttributesResultJsonUnmarshaller implements Unmarshaller<AddCustomAttributesResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static AddCustomAttributesResultJsonUnmarshaller f7922a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public AddCustomAttributesResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        return new AddCustomAttributesResult();
    }

    /* renamed from: a */
    public static AddCustomAttributesResultJsonUnmarshaller m64312a() {
        if (f7922a == null) {
            f7922a = new AddCustomAttributesResultJsonUnmarshaller();
        }
        return f7922a;
    }
}
