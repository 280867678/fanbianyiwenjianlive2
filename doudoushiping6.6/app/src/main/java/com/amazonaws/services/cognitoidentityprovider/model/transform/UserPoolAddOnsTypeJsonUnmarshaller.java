package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.UserPoolAddOnsType;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
class UserPoolAddOnsTypeJsonUnmarshaller implements Unmarshaller<UserPoolAddOnsType, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static UserPoolAddOnsTypeJsonUnmarshaller f8106a;

    UserPoolAddOnsTypeJsonUnmarshaller() {
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public UserPoolAddOnsType mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        if (!a.mo61799e()) {
            a.mo61794j();
            return null;
        }
        UserPoolAddOnsType userPoolAddOnsType = new UserPoolAddOnsType();
        a.mo61801c();
        while (a.mo61798f()) {
            if (a.mo61797g().equals("AdvancedSecurityMode")) {
                userPoolAddOnsType.setAdvancedSecurityMode(SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller.m62058a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return userPoolAddOnsType;
    }

    /* renamed from: a */
    public static UserPoolAddOnsTypeJsonUnmarshaller m63847a() {
        if (f8106a == null) {
            f8106a = new UserPoolAddOnsTypeJsonUnmarshaller();
        }
        return f8106a;
    }
}
