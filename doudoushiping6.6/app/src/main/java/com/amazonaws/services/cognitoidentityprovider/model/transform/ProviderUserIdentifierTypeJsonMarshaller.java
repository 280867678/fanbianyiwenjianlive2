package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.ProviderUserIdentifierType;
import com.amazonaws.util.json.AwsJsonWriter;

/* loaded from: classes2.dex */
class ProviderUserIdentifierTypeJsonMarshaller {

    /* renamed from: a */
    private static ProviderUserIdentifierTypeJsonMarshaller f8052a;

    ProviderUserIdentifierTypeJsonMarshaller() {
    }

    /* renamed from: a */
    public void m63975a(ProviderUserIdentifierType providerUserIdentifierType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (providerUserIdentifierType.getProviderName() != null) {
            String providerName = providerUserIdentifierType.getProviderName();
            awsJsonWriter.mo61786a("ProviderName");
            awsJsonWriter.mo61781b(providerName);
        }
        if (providerUserIdentifierType.getProviderAttributeName() != null) {
            String providerAttributeName = providerUserIdentifierType.getProviderAttributeName();
            awsJsonWriter.mo61786a("ProviderAttributeName");
            awsJsonWriter.mo61781b(providerAttributeName);
        }
        if (providerUserIdentifierType.getProviderAttributeValue() != null) {
            String providerAttributeValue = providerUserIdentifierType.getProviderAttributeValue();
            awsJsonWriter.mo61786a("ProviderAttributeValue");
            awsJsonWriter.mo61781b(providerAttributeValue);
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static ProviderUserIdentifierTypeJsonMarshaller m63976a() {
        if (f8052a == null) {
            f8052a = new ProviderUserIdentifierTypeJsonMarshaller();
        }
        return f8052a;
    }
}
