package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.SetUserSettingsResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

/* loaded from: classes2.dex */
public class SetUserSettingsResultJsonUnmarshaller implements Unmarshaller<SetUserSettingsResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static SetUserSettingsResultJsonUnmarshaller f8074a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public SetUserSettingsResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        return new SetUserSettingsResult();
    }

    /* renamed from: a */
    public static SetUserSettingsResultJsonUnmarshaller m63925a() {
        if (f8074a == null) {
            f8074a = new SetUserSettingsResultJsonUnmarshaller();
        }
        return f8074a;
    }
}
