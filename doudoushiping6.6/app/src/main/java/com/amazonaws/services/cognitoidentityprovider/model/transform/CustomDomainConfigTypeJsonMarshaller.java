package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.CustomDomainConfigType;
import com.amazonaws.util.json.AwsJsonWriter;

/* loaded from: classes2.dex */
class CustomDomainConfigTypeJsonMarshaller {

    /* renamed from: a */
    private static CustomDomainConfigTypeJsonMarshaller f7979a;

    CustomDomainConfigTypeJsonMarshaller() {
    }

    /* renamed from: a */
    public void m64159a(CustomDomainConfigType customDomainConfigType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (customDomainConfigType.getCertificateArn() != null) {
            String certificateArn = customDomainConfigType.getCertificateArn();
            awsJsonWriter.mo61786a("CertificateArn");
            awsJsonWriter.mo61781b(certificateArn);
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static CustomDomainConfigTypeJsonMarshaller m64160a() {
        if (f7979a == null) {
            f7979a = new CustomDomainConfigTypeJsonMarshaller();
        }
        return f7979a;
    }
}
