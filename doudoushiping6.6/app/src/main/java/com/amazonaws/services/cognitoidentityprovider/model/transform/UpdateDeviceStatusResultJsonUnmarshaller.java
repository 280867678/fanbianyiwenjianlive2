package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.UpdateDeviceStatusResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

/* loaded from: classes2.dex */
public class UpdateDeviceStatusResultJsonUnmarshaller implements Unmarshaller<UpdateDeviceStatusResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static UpdateDeviceStatusResultJsonUnmarshaller f8093a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public UpdateDeviceStatusResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        return new UpdateDeviceStatusResult();
    }

    /* renamed from: a */
    public static UpdateDeviceStatusResultJsonUnmarshaller m63880a() {
        if (f8093a == null) {
            f8093a = new UpdateDeviceStatusResultJsonUnmarshaller();
        }
        return f8093a;
    }
}
