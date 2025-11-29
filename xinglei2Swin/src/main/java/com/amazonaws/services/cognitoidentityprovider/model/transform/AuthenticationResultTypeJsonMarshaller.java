package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.AuthenticationResultType;
import com.amazonaws.util.json.AwsJsonWriter;

class AuthenticationResultTypeJsonMarshaller {
    private static AuthenticationResultTypeJsonMarshaller instance;

    AuthenticationResultTypeJsonMarshaller() {
    }

    public void marshall(AuthenticationResultType authenticationResultType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.beginObject();
        if (authenticationResultType.getAccessToken() != null) {
            String accessToken = authenticationResultType.getAccessToken();
            awsJsonWriter.name("AccessToken");
            awsJsonWriter.value(accessToken);
        }
        if (authenticationResultType.getExpiresIn() != null) {
            Number expiresIn = authenticationResultType.getExpiresIn();
            awsJsonWriter.name("ExpiresIn");
            awsJsonWriter.value(expiresIn);
        }
        if (authenticationResultType.getTokenType() != null) {
            accessToken = authenticationResultType.getTokenType();
            awsJsonWriter.name("TokenType");
            awsJsonWriter.value(accessToken);
        }
        if (authenticationResultType.getRefreshToken() != null) {
            accessToken = authenticationResultType.getRefreshToken();
            awsJsonWriter.name("RefreshToken");
            awsJsonWriter.value(accessToken);
        }
        if (authenticationResultType.getIdToken() != null) {
            accessToken = authenticationResultType.getIdToken();
            awsJsonWriter.name("IdToken");
            awsJsonWriter.value(accessToken);
        }
        if (authenticationResultType.getNewDeviceMetadata() != null) {
            authenticationResultType = authenticationResultType.getNewDeviceMetadata();
            awsJsonWriter.name("NewDeviceMetadata");
            NewDeviceMetadataTypeJsonMarshaller.getInstance().marshall(authenticationResultType, awsJsonWriter);
        }
        awsJsonWriter.endObject();
    }

    public static AuthenticationResultTypeJsonMarshaller getInstance() {
        if (instance == null) {
            instance = new AuthenticationResultTypeJsonMarshaller();
        }
        return instance;
    }
}
