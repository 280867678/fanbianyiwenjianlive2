package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.CreateIdentityProviderResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
public class CreateIdentityProviderResultJsonUnmarshaller implements Unmarshaller<CreateIdentityProviderResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static CreateIdentityProviderResultJsonUnmarshaller f7973a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public CreateIdentityProviderResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        CreateIdentityProviderResult createIdentityProviderResult = new CreateIdentityProviderResult();
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        a.mo61801c();
        while (a.mo61798f()) {
            if (a.mo61797g().equals("IdentityProvider")) {
                createIdentityProviderResult.setIdentityProvider(IdentityProviderTypeJsonUnmarshaller.m64047a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return createIdentityProviderResult;
    }

    /* renamed from: a */
    public static CreateIdentityProviderResultJsonUnmarshaller m64177a() {
        if (f7973a == null) {
            f7973a = new CreateIdentityProviderResultJsonUnmarshaller();
        }
        return f7973a;
    }
}
