package com.amazonaws.services.kms.model.transform;

import com.amazonaws.services.kms.model.UpdateCustomKeyStoreResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

/* loaded from: classes2.dex */
public class UpdateCustomKeyStoreResultJsonUnmarshaller implements Unmarshaller<UpdateCustomKeyStoreResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static UpdateCustomKeyStoreResultJsonUnmarshaller f8203a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public UpdateCustomKeyStoreResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        return new UpdateCustomKeyStoreResult();
    }

    /* renamed from: a */
    public static UpdateCustomKeyStoreResultJsonUnmarshaller m63617a() {
        if (f8203a == null) {
            f8203a = new UpdateCustomKeyStoreResultJsonUnmarshaller();
        }
        return f8203a;
    }
}
