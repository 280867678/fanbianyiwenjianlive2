package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.CreateUserPoolClientResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
public class CreateUserPoolClientResultJsonUnmarshaller implements Unmarshaller<CreateUserPoolClientResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static CreateUserPoolClientResultJsonUnmarshaller f7976a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public CreateUserPoolClientResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        CreateUserPoolClientResult createUserPoolClientResult = new CreateUserPoolClientResult();
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        a.mo61801c();
        while (a.mo61798f()) {
            if (a.mo61797g().equals("UserPoolClient")) {
                createUserPoolClientResult.setUserPoolClient(UserPoolClientTypeJsonUnmarshaller.m63839a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return createUserPoolClientResult;
    }

    /* renamed from: a */
    public static CreateUserPoolClientResultJsonUnmarshaller m64168a() {
        if (f7976a == null) {
            f7976a = new CreateUserPoolClientResultJsonUnmarshaller();
        }
        return f7976a;
    }
}
