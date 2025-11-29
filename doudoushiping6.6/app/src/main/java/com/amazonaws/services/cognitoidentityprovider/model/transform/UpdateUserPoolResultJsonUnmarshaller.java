package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.UpdateUserPoolResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

/* loaded from: classes2.dex */
public class UpdateUserPoolResultJsonUnmarshaller implements Unmarshaller<UpdateUserPoolResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static UpdateUserPoolResultJsonUnmarshaller f8100a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public UpdateUserPoolResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        return new UpdateUserPoolResult();
    }

    /* renamed from: a */
    public static UpdateUserPoolResultJsonUnmarshaller m63859a() {
        if (f8100a == null) {
            f8100a = new UpdateUserPoolResultJsonUnmarshaller();
        }
        return f8100a;
    }
}
