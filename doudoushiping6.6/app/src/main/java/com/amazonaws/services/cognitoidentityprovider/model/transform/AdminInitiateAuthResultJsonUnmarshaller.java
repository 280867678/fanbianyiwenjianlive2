package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.AdminInitiateAuthResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.MapUnmarshaller;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
public class AdminInitiateAuthResultJsonUnmarshaller implements Unmarshaller<AdminInitiateAuthResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static AdminInitiateAuthResultJsonUnmarshaller f7933a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public AdminInitiateAuthResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        AdminInitiateAuthResult adminInitiateAuthResult = new AdminInitiateAuthResult();
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        a.mo61801c();
        while (a.mo61798f()) {
            String g = a.mo61797g();
            if (g.equals("ChallengeName")) {
                adminInitiateAuthResult.setChallengeName(SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller.m62058a().mo62018a(jsonUnmarshallerContext));
            } else if (g.equals("Session")) {
                adminInitiateAuthResult.setSession(SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller.m62058a().mo62018a(jsonUnmarshallerContext));
            } else if (g.equals("ChallengeParameters")) {
                adminInitiateAuthResult.setChallengeParameters(new MapUnmarshaller(SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller.m62058a()).mo62018a(jsonUnmarshallerContext));
            } else if (g.equals("AuthenticationResult")) {
                adminInitiateAuthResult.setAuthenticationResult(AuthenticationResultTypeJsonUnmarshaller.m64215a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return adminInitiateAuthResult;
    }

    /* renamed from: a */
    public static AdminInitiateAuthResultJsonUnmarshaller m64278a() {
        if (f7933a == null) {
            f7933a = new AdminInitiateAuthResultJsonUnmarshaller();
        }
        return f7933a;
    }
}
