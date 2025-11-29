package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.CreateUserPoolResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
public class CreateUserPoolResultJsonUnmarshaller implements Unmarshaller<CreateUserPoolResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static CreateUserPoolResultJsonUnmarshaller f7978a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public CreateUserPoolResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        CreateUserPoolResult createUserPoolResult = new CreateUserPoolResult();
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        a.mo61801c();
        while (a.mo61798f()) {
            if (a.mo61797g().equals("UserPool")) {
                createUserPoolResult.setUserPool(UserPoolTypeJsonUnmarshaller.m63827a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return createUserPoolResult;
    }

    /* renamed from: a */
    public static CreateUserPoolResultJsonUnmarshaller m64162a() {
        if (f7978a == null) {
            f7978a = new CreateUserPoolResultJsonUnmarshaller();
        }
        return f7978a;
    }
}
