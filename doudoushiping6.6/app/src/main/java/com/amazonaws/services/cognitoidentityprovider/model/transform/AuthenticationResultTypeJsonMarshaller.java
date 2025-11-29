package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.AuthenticationResultType;
import com.amazonaws.services.cognitoidentityprovider.model.NewDeviceMetadataType;
import com.amazonaws.util.json.AwsJsonWriter;

/* loaded from: classes2.dex */
class AuthenticationResultTypeJsonMarshaller {

    /* renamed from: a */
    private static AuthenticationResultTypeJsonMarshaller f7956a;

    AuthenticationResultTypeJsonMarshaller() {
    }

    /* renamed from: a */
    public void m64216a(AuthenticationResultType authenticationResultType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (authenticationResultType.getAccessToken() != null) {
            String accessToken = authenticationResultType.getAccessToken();
            awsJsonWriter.mo61786a("AccessToken");
            awsJsonWriter.mo61781b(accessToken);
        }
        if (authenticationResultType.getExpiresIn() != null) {
            Integer expiresIn = authenticationResultType.getExpiresIn();
            awsJsonWriter.mo61786a("ExpiresIn");
            awsJsonWriter.mo61787a(expiresIn);
        }
        if (authenticationResultType.getTokenType() != null) {
            String tokenType = authenticationResultType.getTokenType();
            awsJsonWriter.mo61786a("TokenType");
            awsJsonWriter.mo61781b(tokenType);
        }
        if (authenticationResultType.getRefreshToken() != null) {
            String refreshToken = authenticationResultType.getRefreshToken();
            awsJsonWriter.mo61786a("RefreshToken");
            awsJsonWriter.mo61781b(refreshToken);
        }
        if (authenticationResultType.getIdToken() != null) {
            String idToken = authenticationResultType.getIdToken();
            awsJsonWriter.mo61786a("IdToken");
            awsJsonWriter.mo61781b(idToken);
        }
        if (authenticationResultType.getNewDeviceMetadata() != null) {
            NewDeviceMetadataType newDeviceMetadata = authenticationResultType.getNewDeviceMetadata();
            awsJsonWriter.mo61786a("NewDeviceMetadata");
            NewDeviceMetadataTypeJsonMarshaller.m64000a().m63999a(newDeviceMetadata, awsJsonWriter);
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static AuthenticationResultTypeJsonMarshaller m64217a() {
        if (f7956a == null) {
            f7956a = new AuthenticationResultTypeJsonMarshaller();
        }
        return f7956a;
    }
}
