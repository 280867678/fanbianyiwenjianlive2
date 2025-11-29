package com.amazonaws.services.cognitoidentity.model.transform;

import com.amazonaws.services.cognitoidentity.model.UntagResourceResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

/* loaded from: classes2.dex */
public class UntagResourceResultJsonUnmarshaller implements Unmarshaller<UntagResourceResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static UntagResourceResultJsonUnmarshaller f7841a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public UntagResourceResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        return new UntagResourceResult();
    }

    /* renamed from: a */
    public static UntagResourceResultJsonUnmarshaller m64441a() {
        if (f7841a == null) {
            f7841a = new UntagResourceResultJsonUnmarshaller();
        }
        return f7841a;
    }
}
