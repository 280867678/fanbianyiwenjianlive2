package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.AdminSetUserMFAPreferenceResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

/* loaded from: classes2.dex */
public class AdminSetUserMFAPreferenceResultJsonUnmarshaller implements Unmarshaller<AdminSetUserMFAPreferenceResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static AdminSetUserMFAPreferenceResultJsonUnmarshaller f7940a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public AdminSetUserMFAPreferenceResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        return new AdminSetUserMFAPreferenceResult();
    }

    /* renamed from: a */
    public static AdminSetUserMFAPreferenceResultJsonUnmarshaller m64256a() {
        if (f7940a == null) {
            f7940a = new AdminSetUserMFAPreferenceResultJsonUnmarshaller();
        }
        return f7940a;
    }
}
