package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.IdentityProviderType;
import com.amazonaws.util.json.AwsJsonWriter;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

class IdentityProviderTypeJsonMarshaller {
    private static IdentityProviderTypeJsonMarshaller instance;

    IdentityProviderTypeJsonMarshaller() {
    }

    public void marshall(IdentityProviderType identityProviderType, AwsJsonWriter awsJsonWriter) throws Exception {
        String str;
        awsJsonWriter.beginObject();
        if (identityProviderType.getUserPoolId() != null) {
            String userPoolId = identityProviderType.getUserPoolId();
            awsJsonWriter.name("UserPoolId");
            awsJsonWriter.value(userPoolId);
        }
        if (identityProviderType.getProviderName() != null) {
            userPoolId = identityProviderType.getProviderName();
            awsJsonWriter.name("ProviderName");
            awsJsonWriter.value(userPoolId);
        }
        if (identityProviderType.getProviderType() != null) {
            userPoolId = identityProviderType.getProviderType();
            awsJsonWriter.name("ProviderType");
            awsJsonWriter.value(userPoolId);
        }
        if (identityProviderType.getProviderDetails() != null) {
            Map providerDetails = identityProviderType.getProviderDetails();
            awsJsonWriter.name("ProviderDetails");
            awsJsonWriter.beginObject();
            for (Entry entry : providerDetails.entrySet()) {
                str = (String) entry.getValue();
                if (str != null) {
                    awsJsonWriter.name((String) entry.getKey());
                    awsJsonWriter.value(str);
                }
            }
            awsJsonWriter.endObject();
        }
        if (identityProviderType.getAttributeMapping() != null) {
            providerDetails = identityProviderType.getAttributeMapping();
            awsJsonWriter.name("AttributeMapping");
            awsJsonWriter.beginObject();
            for (Entry entry2 : providerDetails.entrySet()) {
                str = (String) entry2.getValue();
                if (str != null) {
                    awsJsonWriter.name((String) entry2.getKey());
                    awsJsonWriter.value(str);
                }
            }
            awsJsonWriter.endObject();
        }
        if (identityProviderType.getIdpIdentifiers() != null) {
            List<String> idpIdentifiers = identityProviderType.getIdpIdentifiers();
            awsJsonWriter.name("IdpIdentifiers");
            awsJsonWriter.beginArray();
            for (String str2 : idpIdentifiers) {
                if (str2 != null) {
                    awsJsonWriter.value(str2);
                }
            }
            awsJsonWriter.endArray();
        }
        if (identityProviderType.getLastModifiedDate() != null) {
            Date lastModifiedDate = identityProviderType.getLastModifiedDate();
            awsJsonWriter.name("LastModifiedDate");
            awsJsonWriter.value(lastModifiedDate);
        }
        if (identityProviderType.getCreationDate() != null) {
            identityProviderType = identityProviderType.getCreationDate();
            awsJsonWriter.name("CreationDate");
            awsJsonWriter.value(identityProviderType);
        }
        awsJsonWriter.endObject();
    }

    public static IdentityProviderTypeJsonMarshaller getInstance() {
        if (instance == null) {
            instance = new IdentityProviderTypeJsonMarshaller();
        }
        return instance;
    }
}
