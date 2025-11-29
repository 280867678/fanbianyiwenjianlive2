package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.ProviderDescription;
import com.amazonaws.util.json.AwsJsonWriter;
import java.util.Date;

/* loaded from: classes2.dex */
class ProviderDescriptionJsonMarshaller {

    /* renamed from: a */
    private static ProviderDescriptionJsonMarshaller f8050a;

    ProviderDescriptionJsonMarshaller() {
    }

    /* renamed from: a */
    public void m63979a(ProviderDescription providerDescription, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (providerDescription.getProviderName() != null) {
            String providerName = providerDescription.getProviderName();
            awsJsonWriter.mo61786a("ProviderName");
            awsJsonWriter.mo61781b(providerName);
        }
        if (providerDescription.getProviderType() != null) {
            String providerType = providerDescription.getProviderType();
            awsJsonWriter.mo61786a("ProviderType");
            awsJsonWriter.mo61781b(providerType);
        }
        if (providerDescription.getLastModifiedDate() != null) {
            Date lastModifiedDate = providerDescription.getLastModifiedDate();
            awsJsonWriter.mo61786a("LastModifiedDate");
            awsJsonWriter.mo61784a(lastModifiedDate);
        }
        if (providerDescription.getCreationDate() != null) {
            Date creationDate = providerDescription.getCreationDate();
            awsJsonWriter.mo61786a("CreationDate");
            awsJsonWriter.mo61784a(creationDate);
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static ProviderDescriptionJsonMarshaller m63980a() {
        if (f8050a == null) {
            f8050a = new ProviderDescriptionJsonMarshaller();
        }
        return f8050a;
    }
}
