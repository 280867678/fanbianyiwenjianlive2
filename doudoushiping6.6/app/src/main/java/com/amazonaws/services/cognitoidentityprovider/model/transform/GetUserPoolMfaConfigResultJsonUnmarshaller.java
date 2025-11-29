package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.GetUserPoolMfaConfigResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
public class GetUserPoolMfaConfigResultJsonUnmarshaller implements Unmarshaller<GetUserPoolMfaConfigResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static GetUserPoolMfaConfigResultJsonUnmarshaller f8014a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public GetUserPoolMfaConfigResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        GetUserPoolMfaConfigResult getUserPoolMfaConfigResult = new GetUserPoolMfaConfigResult();
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        a.mo61801c();
        while (a.mo61798f()) {
            String g = a.mo61797g();
            if (g.equals("SmsMfaConfiguration")) {
                getUserPoolMfaConfigResult.setSmsMfaConfiguration(SmsMfaConfigTypeJsonUnmarshaller.m63914a().mo62018a(jsonUnmarshallerContext));
            } else if (g.equals("SoftwareTokenMfaConfiguration")) {
                getUserPoolMfaConfigResult.setSoftwareTokenMfaConfiguration(SoftwareTokenMfaConfigTypeJsonUnmarshaller.m63910a().mo62018a(jsonUnmarshallerContext));
            } else if (g.equals("MfaConfiguration")) {
                getUserPoolMfaConfigResult.setMfaConfiguration(SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller.m62058a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return getUserPoolMfaConfigResult;
    }

    /* renamed from: a */
    public static GetUserPoolMfaConfigResultJsonUnmarshaller m64065a() {
        if (f8014a == null) {
            f8014a = new GetUserPoolMfaConfigResultJsonUnmarshaller();
        }
        return f8014a;
    }
}
