package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.AdminUserGlobalSignOutResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

/* loaded from: classes2.dex */
public class AdminUserGlobalSignOutResultJsonUnmarshaller implements Unmarshaller<AdminUserGlobalSignOutResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static AdminUserGlobalSignOutResultJsonUnmarshaller f7946a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public AdminUserGlobalSignOutResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        return new AdminUserGlobalSignOutResult();
    }

    /* renamed from: a */
    public static AdminUserGlobalSignOutResultJsonUnmarshaller m64238a() {
        if (f7946a == null) {
            f7946a = new AdminUserGlobalSignOutResultJsonUnmarshaller();
        }
        return f7946a;
    }
}
