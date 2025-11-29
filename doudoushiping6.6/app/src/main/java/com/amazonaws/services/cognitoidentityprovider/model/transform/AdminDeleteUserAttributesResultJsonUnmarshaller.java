package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.AdminDeleteUserAttributesResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

/* loaded from: classes2.dex */
public class AdminDeleteUserAttributesResultJsonUnmarshaller implements Unmarshaller<AdminDeleteUserAttributesResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static AdminDeleteUserAttributesResultJsonUnmarshaller f7927a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public AdminDeleteUserAttributesResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        return new AdminDeleteUserAttributesResult();
    }

    /* renamed from: a */
    public static AdminDeleteUserAttributesResultJsonUnmarshaller m64298a() {
        if (f7927a == null) {
            f7927a = new AdminDeleteUserAttributesResultJsonUnmarshaller();
        }
        return f7927a;
    }
}
