package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.GlobalSignOutResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

/* loaded from: classes2.dex */
public class GlobalSignOutResultJsonUnmarshaller implements Unmarshaller<GlobalSignOutResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static GlobalSignOutResultJsonUnmarshaller f8016a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public GlobalSignOutResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        return new GlobalSignOutResult();
    }

    /* renamed from: a */
    public static GlobalSignOutResultJsonUnmarshaller m64059a() {
        if (f8016a == null) {
            f8016a = new GlobalSignOutResultJsonUnmarshaller();
        }
        return f8016a;
    }
}
