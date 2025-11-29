package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.VerifySoftwareTokenResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
public class VerifySoftwareTokenResultJsonUnmarshaller implements Unmarshaller<VerifySoftwareTokenResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static VerifySoftwareTokenResultJsonUnmarshaller f8123a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public VerifySoftwareTokenResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        VerifySoftwareTokenResult verifySoftwareTokenResult = new VerifySoftwareTokenResult();
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        a.mo61801c();
        while (a.mo61798f()) {
            String g = a.mo61797g();
            if (g.equals("Status")) {
                verifySoftwareTokenResult.setStatus(SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller.m62058a().mo62018a(jsonUnmarshallerContext));
            } else if (g.equals("Session")) {
                verifySoftwareTokenResult.setSession(SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller.m62058a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return verifySoftwareTokenResult;
    }

    /* renamed from: a */
    public static VerifySoftwareTokenResultJsonUnmarshaller m63812a() {
        if (f8123a == null) {
            f8123a = new VerifySoftwareTokenResultJsonUnmarshaller();
        }
        return f8123a;
    }
}
