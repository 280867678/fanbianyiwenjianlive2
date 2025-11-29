package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.CompromisedCredentialsActionsType;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
class CompromisedCredentialsActionsTypeJsonUnmarshaller implements Unmarshaller<CompromisedCredentialsActionsType, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static CompromisedCredentialsActionsTypeJsonUnmarshaller f7964a;

    CompromisedCredentialsActionsTypeJsonUnmarshaller() {
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public CompromisedCredentialsActionsType mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        if (!a.mo61799e()) {
            a.mo61794j();
            return null;
        }
        CompromisedCredentialsActionsType compromisedCredentialsActionsType = new CompromisedCredentialsActionsType();
        a.mo61801c();
        while (a.mo61798f()) {
            if (a.mo61797g().equals("EventAction")) {
                compromisedCredentialsActionsType.setEventAction(SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller.m62058a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return compromisedCredentialsActionsType;
    }

    /* renamed from: a */
    public static CompromisedCredentialsActionsTypeJsonUnmarshaller m64200a() {
        if (f7964a == null) {
            f7964a = new CompromisedCredentialsActionsTypeJsonUnmarshaller();
        }
        return f7964a;
    }
}
