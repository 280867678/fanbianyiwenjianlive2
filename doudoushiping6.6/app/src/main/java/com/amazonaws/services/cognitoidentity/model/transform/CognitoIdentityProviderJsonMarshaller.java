package com.amazonaws.services.cognitoidentity.model.transform;

import com.amazonaws.services.cognitoidentity.model.CognitoIdentityProvider;
import com.amazonaws.util.json.AwsJsonWriter;

/* loaded from: classes2.dex */
class CognitoIdentityProviderJsonMarshaller {

    /* renamed from: a */
    private static CognitoIdentityProviderJsonMarshaller f7810a;

    CognitoIdentityProviderJsonMarshaller() {
    }

    /* renamed from: a */
    public void m64522a(CognitoIdentityProvider cognitoIdentityProvider, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (cognitoIdentityProvider.getProviderName() != null) {
            String providerName = cognitoIdentityProvider.getProviderName();
            awsJsonWriter.mo61786a("ProviderName");
            awsJsonWriter.mo61781b(providerName);
        }
        if (cognitoIdentityProvider.getClientId() != null) {
            String clientId = cognitoIdentityProvider.getClientId();
            awsJsonWriter.mo61786a("ClientId");
            awsJsonWriter.mo61781b(clientId);
        }
        if (cognitoIdentityProvider.getServerSideTokenCheck() != null) {
            Boolean serverSideTokenCheck = cognitoIdentityProvider.getServerSideTokenCheck();
            awsJsonWriter.mo61786a("ServerSideTokenCheck");
            awsJsonWriter.mo61783a(serverSideTokenCheck.booleanValue());
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static CognitoIdentityProviderJsonMarshaller m64523a() {
        if (f7810a == null) {
            f7810a = new CognitoIdentityProviderJsonMarshaller();
        }
        return f7810a;
    }
}
