package com.amazonaws.services.kms.model.transform;

import com.amazonaws.services.kms.model.DisconnectCustomKeyStoreResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

/* loaded from: classes2.dex */
public class DisconnectCustomKeyStoreResultJsonUnmarshaller implements Unmarshaller<DisconnectCustomKeyStoreResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static DisconnectCustomKeyStoreResultJsonUnmarshaller f8172a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public DisconnectCustomKeyStoreResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        return new DisconnectCustomKeyStoreResult();
    }

    /* renamed from: a */
    public static DisconnectCustomKeyStoreResultJsonUnmarshaller m63708a() {
        if (f8172a == null) {
            f8172a = new DisconnectCustomKeyStoreResultJsonUnmarshaller();
        }
        return f8172a;
    }
}
