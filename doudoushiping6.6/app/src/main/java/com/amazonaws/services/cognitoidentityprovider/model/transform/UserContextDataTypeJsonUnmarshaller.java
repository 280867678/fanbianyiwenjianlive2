package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.UserContextDataType;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
class UserContextDataTypeJsonUnmarshaller implements Unmarshaller<UserContextDataType, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static UserContextDataTypeJsonUnmarshaller f8102a;

    UserContextDataTypeJsonUnmarshaller() {
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public UserContextDataType mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        if (!a.mo61799e()) {
            a.mo61794j();
            return null;
        }
        UserContextDataType userContextDataType = new UserContextDataType();
        a.mo61801c();
        while (a.mo61798f()) {
            if (a.mo61797g().equals("EncodedData")) {
                userContextDataType.setEncodedData(SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller.m62058a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return userContextDataType;
    }

    /* renamed from: a */
    public static UserContextDataTypeJsonUnmarshaller m63855a() {
        if (f8102a == null) {
            f8102a = new UserContextDataTypeJsonUnmarshaller();
        }
        return f8102a;
    }
}
