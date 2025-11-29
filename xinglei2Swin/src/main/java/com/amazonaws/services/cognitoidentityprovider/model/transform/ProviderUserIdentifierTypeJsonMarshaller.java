package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.ProviderUserIdentifierType;
import com.amazonaws.util.json.AwsJsonWriter;

class ProviderUserIdentifierTypeJsonMarshaller {
    private static ProviderUserIdentifierTypeJsonMarshaller instance;

    ProviderUserIdentifierTypeJsonMarshaller() {
    }

    public void marshall(ProviderUserIdentifierType providerUserIdentifierType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.beginObject();
        if (providerUserIdentifierType.getProviderName() != null) {
            String providerName = providerUserIdentifierType.getProviderName();
            awsJsonWriter.name("ProviderName");
            awsJsonWriter.value(providerName);
        }
        if (providerUserIdentifierType.getProviderAttributeName() != null) {
            providerName = providerUserIdentifierType.getProviderAttributeName();
            awsJsonWriter.name("ProviderAttributeName");
            awsJsonWriter.value(providerName);
        }
        if (providerUserIdentifierType.getProviderAttributeValue() != null) {
            providerUserIdentifierType = providerUserIdentifierType.getProviderAttributeValue();
            awsJsonWriter.name("ProviderAttributeValue");
            awsJsonWriter.value(providerUserIdentifierType);
        }
        awsJsonWriter.endObject();
    }

    public static ProviderUserIdentifierTypeJsonMarshaller getInstance() {
        if (instance == null) {
            instance = new ProviderUserIdentifierTypeJsonMarshaller();
        }
        return instance;
    }
}
