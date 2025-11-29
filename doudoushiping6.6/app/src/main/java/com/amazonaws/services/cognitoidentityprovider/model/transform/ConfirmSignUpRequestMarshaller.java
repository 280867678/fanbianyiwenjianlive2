package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.AnalyticsMetadataType;
import com.amazonaws.services.cognitoidentityprovider.model.ConfirmSignUpRequest;
import com.amazonaws.services.cognitoidentityprovider.model.UserContextDataType;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.util.Map;

/* loaded from: classes2.dex */
public class ConfirmSignUpRequestMarshaller implements Marshaller<Request<ConfirmSignUpRequest>, ConfirmSignUpRequest> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Request<ConfirmSignUpRequest> mo62079a(ConfirmSignUpRequest confirmSignUpRequest) {
        if (confirmSignUpRequest != null) {
            DefaultRequest defaultRequest = new DefaultRequest(confirmSignUpRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.mo66330a("X-Amz-Target", "AWSCognitoIdentityProviderService.ConfirmSignUp");
            defaultRequest.mo66334a(HttpMethodName.POST);
            defaultRequest.mo66331a("/");
            try {
                StringWriter stringWriter = new StringWriter();
                AwsJsonWriter a = JsonUtils.m61772a(stringWriter);
                a.mo61780c();
                if (confirmSignUpRequest.getClientId() != null) {
                    String clientId = confirmSignUpRequest.getClientId();
                    a.mo61786a("ClientId");
                    a.mo61781b(clientId);
                }
                if (confirmSignUpRequest.getSecretHash() != null) {
                    String secretHash = confirmSignUpRequest.getSecretHash();
                    a.mo61786a("SecretHash");
                    a.mo61781b(secretHash);
                }
                if (confirmSignUpRequest.getUsername() != null) {
                    String username = confirmSignUpRequest.getUsername();
                    a.mo61786a("Username");
                    a.mo61781b(username);
                }
                if (confirmSignUpRequest.getConfirmationCode() != null) {
                    String confirmationCode = confirmSignUpRequest.getConfirmationCode();
                    a.mo61786a("ConfirmationCode");
                    a.mo61781b(confirmationCode);
                }
                if (confirmSignUpRequest.getForceAliasCreation() != null) {
                    Boolean forceAliasCreation = confirmSignUpRequest.getForceAliasCreation();
                    a.mo61786a("ForceAliasCreation");
                    a.mo61783a(forceAliasCreation.booleanValue());
                }
                if (confirmSignUpRequest.getAnalyticsMetadata() != null) {
                    AnalyticsMetadataType analyticsMetadata = confirmSignUpRequest.getAnalyticsMetadata();
                    a.mo61786a("AnalyticsMetadata");
                    AnalyticsMetadataTypeJsonMarshaller.m64232a().m64231a(analyticsMetadata, a);
                }
                if (confirmSignUpRequest.getUserContextData() != null) {
                    UserContextDataType userContextData = confirmSignUpRequest.getUserContextData();
                    a.mo61786a("UserContextData");
                    UserContextDataTypeJsonMarshaller.m63857a().m63856a(userContextData, a);
                }
                if (confirmSignUpRequest.getClientMetadata() != null) {
                    Map<String, String> clientMetadata = confirmSignUpRequest.getClientMetadata();
                    a.mo61786a("ClientMetadata");
                    a.mo61780c();
                    for (Map.Entry<String, String> entry : clientMetadata.entrySet()) {
                        String value = entry.getValue();
                        if (value != null) {
                            a.mo61786a(entry.getKey());
                            a.mo61781b(value);
                        }
                    }
                    a.mo61779d();
                }
                a.mo61779d();
                a.mo61776g();
                String stringWriter2 = stringWriter.toString();
                byte[] bytes = stringWriter2.getBytes(StringUtils.f9201a);
                defaultRequest.mo66332a(new StringInputStream(stringWriter2));
                defaultRequest.mo66330a("Content-Length", Integer.toString(bytes.length));
                if (!defaultRequest.mo66326b().containsKey("Content-Type")) {
                    defaultRequest.mo66330a("Content-Type", "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (Throwable th) {
                throw new AmazonClientException("Unable to marshall request to JSON: " + th.getMessage(), th);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(ConfirmSignUpRequest)");
        }
    }
}
