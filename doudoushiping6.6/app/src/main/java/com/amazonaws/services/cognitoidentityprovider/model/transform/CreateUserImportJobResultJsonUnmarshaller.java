package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.CreateUserImportJobResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
public class CreateUserImportJobResultJsonUnmarshaller implements Unmarshaller<CreateUserImportJobResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static CreateUserImportJobResultJsonUnmarshaller f7975a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public CreateUserImportJobResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        CreateUserImportJobResult createUserImportJobResult = new CreateUserImportJobResult();
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        a.mo61801c();
        while (a.mo61798f()) {
            if (a.mo61797g().equals("UserImportJob")) {
                createUserImportJobResult.setUserImportJob(UserImportJobTypeJsonUnmarshaller.m63851a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return createUserImportJobResult;
    }

    /* renamed from: a */
    public static CreateUserImportJobResultJsonUnmarshaller m64171a() {
        if (f7975a == null) {
            f7975a = new CreateUserImportJobResultJsonUnmarshaller();
        }
        return f7975a;
    }
}
