package com.amazonaws.services.kms.model.transform;

import com.amazonaws.services.kms.model.ConnectCustomKeyStoreResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

/* loaded from: classes2.dex */
public class ConnectCustomKeyStoreResultJsonUnmarshaller implements Unmarshaller<ConnectCustomKeyStoreResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static ConnectCustomKeyStoreResultJsonUnmarshaller f8162a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ConnectCustomKeyStoreResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        return new ConnectCustomKeyStoreResult();
    }

    /* renamed from: a */
    public static ConnectCustomKeyStoreResultJsonUnmarshaller m63741a() {
        if (f8162a == null) {
            f8162a = new ConnectCustomKeyStoreResultJsonUnmarshaller();
        }
        return f8162a;
    }
}
