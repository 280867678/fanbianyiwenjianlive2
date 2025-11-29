package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.TagResourceResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

/* loaded from: classes2.dex */
public class TagResourceResultJsonUnmarshaller implements Unmarshaller<TagResourceResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static TagResourceResultJsonUnmarshaller f8088a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public TagResourceResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        return new TagResourceResult();
    }

    /* renamed from: a */
    public static TagResourceResultJsonUnmarshaller m63893a() {
        if (f8088a == null) {
            f8088a = new TagResourceResultJsonUnmarshaller();
        }
        return f8088a;
    }
}
