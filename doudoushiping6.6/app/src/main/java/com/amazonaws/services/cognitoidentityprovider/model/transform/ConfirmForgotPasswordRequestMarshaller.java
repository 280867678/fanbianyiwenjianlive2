package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.AnalyticsMetadataType;
import com.amazonaws.services.cognitoidentityprovider.model.ConfirmForgotPasswordRequest;
import com.amazonaws.services.cognitoidentityprovider.model.UserContextDataType;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.util.Map;

/* loaded from: classes2.dex */
public class ConfirmForgotPasswordRequestMarshaller implements Marshaller<Request<ConfirmForgotPasswordRequest>, ConfirmForgotPasswordRequest> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Request<ConfirmForgotPasswordRequest> mo62079a(ConfirmForgotPasswordRequest confirmForgotPasswordRequest) {
        if (confirmForgotPasswordRequest != null) {
            DefaultRequest defaultRequest = new DefaultRequest(confirmForgotPasswordRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.mo66330a("X-Amz-Target", "AWSCognitoIdentityProviderService.ConfirmForgotPassword");
            defaultRequest.mo66334a(HttpMethodName.POST);
            defaultRequest.mo66331a("/");
            try {
                StringWriter stringWriter = new StringWriter();
                AwsJsonWriter a = JsonUtils.m61772a(stringWriter);
                a.mo61780c();
                if (confirmForgotPasswordRequest.getClientId() != null) {
                    String clientId = confirmForgotPasswordRequest.getClientId();
                    a.mo61786a("ClientId");
                    a.mo61781b(clientId);
                }
                if (confirmForgotPasswordRequest.getSecretHash() != null) {
                    String secretHash = confirmForgotPasswordRequest.getSecretHash();
                    a.mo61786a("SecretHash");
                    a.mo61781b(secretHash);
                }
                if (confirmForgotPasswordRequest.getUsername() != null) {
                    String username = confirmForgotPasswordRequest.getUsername();
                    a.mo61786a("Username");
                    a.mo61781b(username);
                }
                if (confirmForgotPasswordRequest.getConfirmationCode() != null) {
                    String confirmationCode = confirmForgotPasswordRequest.getConfirmationCode();
                    a.mo61786a("ConfirmationCode");
                    a.mo61781b(confirmationCode);
                }
                if (confirmForgotPasswordRequest.getPassword() != null) {
                    String password = confirmForgotPasswordRequest.getPassword();
                    a.mo61786a("Password");
                    a.mo61781b(password);
                }
                if (confirmForgotPasswordRequest.getAnalyticsMetadata() != null) {
                    AnalyticsMetadataType analyticsMetadata = confirmForgotPasswordRequest.getAnalyticsMetadata();
                    a.mo61786a("AnalyticsMetadata");
                    AnalyticsMetadataTypeJsonMarshaller.m64232a().m64231a(analyticsMetadata, a);
                }
                if (confirmForgotPasswordRequest.getUserContextData() != null) {
                    UserContextDataType userContextData = confirmForgotPasswordRequest.getUserContextData();
                    a.mo61786a("UserContextData");
                    UserContextDataTypeJsonMarshaller.m63857a().m63856a(userContextData, a);
                }
                if (confirmForgotPasswordRequest.getClientMetadata() != null) {
                    Map<String, String> clientMetadata = confirmForgotPasswordRequest.getClientMetadata();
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
            throw new AmazonClientException("Invalid argument passed to marshall(ConfirmForgotPasswordRequest)");
        }
    }
}
