package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.SetUserMFAPreferenceResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

/* loaded from: classes2.dex */
public class SetUserMFAPreferenceResultJsonUnmarshaller implements Unmarshaller<SetUserMFAPreferenceResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static SetUserMFAPreferenceResultJsonUnmarshaller f8072a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public SetUserMFAPreferenceResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        return new SetUserMFAPreferenceResult();
    }

    /* renamed from: a */
    public static SetUserMFAPreferenceResultJsonUnmarshaller m63931a() {
        if (f8072a == null) {
            f8072a = new SetUserMFAPreferenceResultJsonUnmarshaller();
        }
        return f8072a;
    }
}
