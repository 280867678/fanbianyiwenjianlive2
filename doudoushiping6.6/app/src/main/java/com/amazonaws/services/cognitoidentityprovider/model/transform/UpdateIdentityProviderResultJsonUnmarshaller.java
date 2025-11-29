package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.UpdateIdentityProviderResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
public class UpdateIdentityProviderResultJsonUnmarshaller implements Unmarshaller<UpdateIdentityProviderResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static UpdateIdentityProviderResultJsonUnmarshaller f8095a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public UpdateIdentityProviderResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        UpdateIdentityProviderResult updateIdentityProviderResult = new UpdateIdentityProviderResult();
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        a.mo61801c();
        while (a.mo61798f()) {
            if (a.mo61797g().equals("IdentityProvider")) {
                updateIdentityProviderResult.setIdentityProvider(IdentityProviderTypeJsonUnmarshaller.m64047a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return updateIdentityProviderResult;
    }

    /* renamed from: a */
    public static UpdateIdentityProviderResultJsonUnmarshaller m63874a() {
        if (f8095a == null) {
            f8095a = new UpdateIdentityProviderResultJsonUnmarshaller();
        }
        return f8095a;
    }
}
