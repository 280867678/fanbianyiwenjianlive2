package com.amazonaws.services.cognitoidentity.model.transform;

import com.amazonaws.services.cognitoidentity.model.TagResourceResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

/* loaded from: classes2.dex */
public class TagResourceResultJsonUnmarshaller implements Unmarshaller<TagResourceResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static TagResourceResultJsonUnmarshaller f7838a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public TagResourceResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        return new TagResourceResult();
    }

    /* renamed from: a */
    public static TagResourceResultJsonUnmarshaller m64450a() {
        if (f7838a == null) {
            f7838a = new TagResourceResultJsonUnmarshaller();
        }
        return f7838a;
    }
}
