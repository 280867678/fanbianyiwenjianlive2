package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.CustomDomainConfigType;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
class CustomDomainConfigTypeJsonUnmarshaller implements Unmarshaller<CustomDomainConfigType, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static CustomDomainConfigTypeJsonUnmarshaller f7980a;

    CustomDomainConfigTypeJsonUnmarshaller() {
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public CustomDomainConfigType mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        if (!a.mo61799e()) {
            a.mo61794j();
            return null;
        }
        CustomDomainConfigType customDomainConfigType = new CustomDomainConfigType();
        a.mo61801c();
        while (a.mo61798f()) {
            if (a.mo61797g().equals("CertificateArn")) {
                customDomainConfigType.setCertificateArn(SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller.m62058a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return customDomainConfigType;
    }

    /* renamed from: a */
    public static CustomDomainConfigTypeJsonUnmarshaller m64158a() {
        if (f7980a == null) {
            f7980a = new CustomDomainConfigTypeJsonUnmarshaller();
        }
        return f7980a;
    }
}
