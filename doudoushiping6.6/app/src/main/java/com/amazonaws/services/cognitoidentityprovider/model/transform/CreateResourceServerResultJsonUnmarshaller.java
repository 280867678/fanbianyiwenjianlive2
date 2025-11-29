package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.CreateResourceServerResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
public class CreateResourceServerResultJsonUnmarshaller implements Unmarshaller<CreateResourceServerResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static CreateResourceServerResultJsonUnmarshaller f7974a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public CreateResourceServerResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        CreateResourceServerResult createResourceServerResult = new CreateResourceServerResult();
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        a.mo61801c();
        while (a.mo61798f()) {
            if (a.mo61797g().equals("ResourceServer")) {
                createResourceServerResult.setResourceServer(ResourceServerTypeJsonUnmarshaller.m63959a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return createResourceServerResult;
    }

    /* renamed from: a */
    public static CreateResourceServerResultJsonUnmarshaller m64174a() {
        if (f7974a == null) {
            f7974a = new CreateResourceServerResultJsonUnmarshaller();
        }
        return f7974a;
    }
}
