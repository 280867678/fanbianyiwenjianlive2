package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.CreateUserPoolDomainResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
public class CreateUserPoolDomainResultJsonUnmarshaller implements Unmarshaller<CreateUserPoolDomainResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static CreateUserPoolDomainResultJsonUnmarshaller f7977a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public CreateUserPoolDomainResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        CreateUserPoolDomainResult createUserPoolDomainResult = new CreateUserPoolDomainResult();
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        a.mo61801c();
        while (a.mo61798f()) {
            if (a.mo61797g().equals("CloudFrontDomain")) {
                createUserPoolDomainResult.setCloudFrontDomain(SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller.m62058a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return createUserPoolDomainResult;
    }

    /* renamed from: a */
    public static CreateUserPoolDomainResultJsonUnmarshaller m64165a() {
        if (f7977a == null) {
            f7977a = new CreateUserPoolDomainResultJsonUnmarshaller();
        }
        return f7977a;
    }
}
