package com.amazonaws.services.cognitoidentity.model.transform;

import com.amazonaws.services.cognitoidentity.model.Credentials;
import com.amazonaws.util.json.AwsJsonWriter;

class CredentialsJsonMarshaller {
    private static CredentialsJsonMarshaller instance;

    CredentialsJsonMarshaller() {
    }

    public void marshall(Credentials credentials, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.beginObject();
        if (credentials.getAccessKeyId() != null) {
            String accessKeyId = credentials.getAccessKeyId();
            awsJsonWriter.name("AccessKeyId");
            awsJsonWriter.value(accessKeyId);
        }
        if (credentials.getSecretKey() != null) {
            accessKeyId = credentials.getSecretKey();
            awsJsonWriter.name("SecretKey");
            awsJsonWriter.value(accessKeyId);
        }
        if (credentials.getSessionToken() != null) {
            accessKeyId = credentials.getSessionToken();
            awsJsonWriter.name("SessionToken");
            awsJsonWriter.value(accessKeyId);
        }
        if (credentials.getExpiration() != null) {
            credentials = credentials.getExpiration();
            awsJsonWriter.name("Expiration");
            awsJsonWriter.value(credentials);
        }
        awsJsonWriter.endObject();
    }

    public static CredentialsJsonMarshaller getInstance() {
        if (instance == null) {
            instance = new CredentialsJsonMarshaller();
        }
        return instance;
    }
}
