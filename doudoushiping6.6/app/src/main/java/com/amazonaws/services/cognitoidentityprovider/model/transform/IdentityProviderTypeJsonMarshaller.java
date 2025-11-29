package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.IdentityProviderType;
import com.amazonaws.util.json.AwsJsonWriter;
import java.util.Date;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
class IdentityProviderTypeJsonMarshaller {

    /* renamed from: a */
    private static IdentityProviderTypeJsonMarshaller f8021a;

    IdentityProviderTypeJsonMarshaller() {
    }

    /* renamed from: a */
    public void m64048a(IdentityProviderType identityProviderType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (identityProviderType.getUserPoolId() != null) {
            String userPoolId = identityProviderType.getUserPoolId();
            awsJsonWriter.mo61786a("UserPoolId");
            awsJsonWriter.mo61781b(userPoolId);
        }
        if (identityProviderType.getProviderName() != null) {
            String providerName = identityProviderType.getProviderName();
            awsJsonWriter.mo61786a("ProviderName");
            awsJsonWriter.mo61781b(providerName);
        }
        if (identityProviderType.getProviderType() != null) {
            String providerType = identityProviderType.getProviderType();
            awsJsonWriter.mo61786a("ProviderType");
            awsJsonWriter.mo61781b(providerType);
        }
        if (identityProviderType.getProviderDetails() != null) {
            Map<String, String> providerDetails = identityProviderType.getProviderDetails();
            awsJsonWriter.mo61786a("ProviderDetails");
            awsJsonWriter.mo61780c();
            for (Map.Entry<String, String> entry : providerDetails.entrySet()) {
                String value = entry.getValue();
                if (value != null) {
                    awsJsonWriter.mo61786a(entry.getKey());
                    awsJsonWriter.mo61781b(value);
                }
            }
            awsJsonWriter.mo61779d();
        }
        if (identityProviderType.getAttributeMapping() != null) {
            Map<String, String> attributeMapping = identityProviderType.getAttributeMapping();
            awsJsonWriter.mo61786a("AttributeMapping");
            awsJsonWriter.mo61780c();
            for (Map.Entry<String, String> entry2 : attributeMapping.entrySet()) {
                String value2 = entry2.getValue();
                if (value2 != null) {
                    awsJsonWriter.mo61786a(entry2.getKey());
                    awsJsonWriter.mo61781b(value2);
                }
            }
            awsJsonWriter.mo61779d();
        }
        if (identityProviderType.getIdpIdentifiers() != null) {
            List<String> idpIdentifiers = identityProviderType.getIdpIdentifiers();
            awsJsonWriter.mo61786a("IdpIdentifiers");
            awsJsonWriter.mo61790a();
            for (String str : idpIdentifiers) {
                if (str != null) {
                    awsJsonWriter.mo61781b(str);
                }
            }
            awsJsonWriter.mo61782b();
        }
        if (identityProviderType.getLastModifiedDate() != null) {
            Date lastModifiedDate = identityProviderType.getLastModifiedDate();
            awsJsonWriter.mo61786a("LastModifiedDate");
            awsJsonWriter.mo61784a(lastModifiedDate);
        }
        if (identityProviderType.getCreationDate() != null) {
            Date creationDate = identityProviderType.getCreationDate();
            awsJsonWriter.mo61786a("CreationDate");
            awsJsonWriter.mo61784a(creationDate);
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static IdentityProviderTypeJsonMarshaller m64049a() {
        if (f8021a == null) {
            f8021a = new IdentityProviderTypeJsonMarshaller();
        }
        return f8021a;
    }
}
