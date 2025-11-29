package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.AdminUpdateDeviceStatusResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

/* loaded from: classes2.dex */
public class AdminUpdateDeviceStatusResultJsonUnmarshaller implements Unmarshaller<AdminUpdateDeviceStatusResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static AdminUpdateDeviceStatusResultJsonUnmarshaller f7944a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public AdminUpdateDeviceStatusResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        return new AdminUpdateDeviceStatusResult();
    }

    /* renamed from: a */
    public static AdminUpdateDeviceStatusResultJsonUnmarshaller m64244a() {
        if (f7944a == null) {
            f7944a = new AdminUpdateDeviceStatusResultJsonUnmarshaller();
        }
        return f7944a;
    }
}
