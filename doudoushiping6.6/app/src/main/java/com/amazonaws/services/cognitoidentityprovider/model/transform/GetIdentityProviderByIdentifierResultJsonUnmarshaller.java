package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.GetIdentityProviderByIdentifierResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
public class GetIdentityProviderByIdentifierResultJsonUnmarshaller implements Unmarshaller<GetIdentityProviderByIdentifierResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static GetIdentityProviderByIdentifierResultJsonUnmarshaller f8010a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public GetIdentityProviderByIdentifierResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        GetIdentityProviderByIdentifierResult getIdentityProviderByIdentifierResult = new GetIdentityProviderByIdentifierResult();
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        a.mo61801c();
        while (a.mo61798f()) {
            if (a.mo61797g().equals("IdentityProvider")) {
                getIdentityProviderByIdentifierResult.setIdentityProvider(IdentityProviderTypeJsonUnmarshaller.m64047a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return getIdentityProviderByIdentifierResult;
    }

    /* renamed from: a */
    public static GetIdentityProviderByIdentifierResultJsonUnmarshaller m64077a() {
        if (f8010a == null) {
            f8010a = new GetIdentityProviderByIdentifierResultJsonUnmarshaller();
        }
        return f8010a;
    }
}
