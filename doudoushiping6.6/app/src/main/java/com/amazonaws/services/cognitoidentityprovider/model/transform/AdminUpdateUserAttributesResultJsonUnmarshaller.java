package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.AdminUpdateUserAttributesResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

/* loaded from: classes2.dex */
public class AdminUpdateUserAttributesResultJsonUnmarshaller implements Unmarshaller<AdminUpdateUserAttributesResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static AdminUpdateUserAttributesResultJsonUnmarshaller f7945a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public AdminUpdateUserAttributesResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        return new AdminUpdateUserAttributesResult();
    }

    /* renamed from: a */
    public static AdminUpdateUserAttributesResultJsonUnmarshaller m64241a() {
        if (f7945a == null) {
            f7945a = new AdminUpdateUserAttributesResultJsonUnmarshaller();
        }
        return f7945a;
    }
}
