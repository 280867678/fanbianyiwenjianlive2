package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.AdminCreateUserResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
public class AdminCreateUserResultJsonUnmarshaller implements Unmarshaller<AdminCreateUserResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static AdminCreateUserResultJsonUnmarshaller f7926a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public AdminCreateUserResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        AdminCreateUserResult adminCreateUserResult = new AdminCreateUserResult();
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        a.mo61801c();
        while (a.mo61798f()) {
            if (a.mo61797g().equals("User")) {
                adminCreateUserResult.setUser(UserTypeJsonUnmarshaller.m63823a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return adminCreateUserResult;
    }

    /* renamed from: a */
    public static AdminCreateUserResultJsonUnmarshaller m64301a() {
        if (f7926a == null) {
            f7926a = new AdminCreateUserResultJsonUnmarshaller();
        }
        return f7926a;
    }
}
