package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.UntagResourceResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

/* loaded from: classes2.dex */
public class UntagResourceResultJsonUnmarshaller implements Unmarshaller<UntagResourceResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static UntagResourceResultJsonUnmarshaller f8091a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public UntagResourceResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        return new UntagResourceResult();
    }

    /* renamed from: a */
    public static UntagResourceResultJsonUnmarshaller m63886a() {
        if (f8091a == null) {
            f8091a = new UntagResourceResultJsonUnmarshaller();
        }
        return f8091a;
    }
}
