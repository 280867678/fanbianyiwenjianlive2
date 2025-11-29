package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.AdminSetUserSettingsResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

/* loaded from: classes2.dex */
public class AdminSetUserSettingsResultJsonUnmarshaller implements Unmarshaller<AdminSetUserSettingsResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static AdminSetUserSettingsResultJsonUnmarshaller f7942a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public AdminSetUserSettingsResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        return new AdminSetUserSettingsResult();
    }

    /* renamed from: a */
    public static AdminSetUserSettingsResultJsonUnmarshaller m64250a() {
        if (f7942a == null) {
            f7942a = new AdminSetUserSettingsResultJsonUnmarshaller();
        }
        return f7942a;
    }
}
