package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.GetSigningCertificateResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
public class GetSigningCertificateResultJsonUnmarshaller implements Unmarshaller<GetSigningCertificateResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static GetSigningCertificateResultJsonUnmarshaller f8011a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public GetSigningCertificateResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        GetSigningCertificateResult getSigningCertificateResult = new GetSigningCertificateResult();
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        a.mo61801c();
        while (a.mo61798f()) {
            if (a.mo61797g().equals("Certificate")) {
                getSigningCertificateResult.setCertificate(SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller.m62058a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return getSigningCertificateResult;
    }

    /* renamed from: a */
    public static GetSigningCertificateResultJsonUnmarshaller m64074a() {
        if (f8011a == null) {
            f8011a = new GetSigningCertificateResultJsonUnmarshaller();
        }
        return f8011a;
    }
}
