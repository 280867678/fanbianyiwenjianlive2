package com.amazonaws.services.kms.model.transform;

import com.amazonaws.services.kms.model.DeleteCustomKeyStoreResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

/* loaded from: classes2.dex */
public class DeleteCustomKeyStoreResultJsonUnmarshaller implements Unmarshaller<DeleteCustomKeyStoreResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static DeleteCustomKeyStoreResultJsonUnmarshaller f8169a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public DeleteCustomKeyStoreResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        return new DeleteCustomKeyStoreResult();
    }

    /* renamed from: a */
    public static DeleteCustomKeyStoreResultJsonUnmarshaller m63720a() {
        if (f8169a == null) {
            f8169a = new DeleteCustomKeyStoreResultJsonUnmarshaller();
        }
        return f8169a;
    }
}
