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
import java.io.Writer;
import java.util.Map.Entry;

public class ConfirmForgotPasswordRequestMarshaller implements Marshaller<Request<ConfirmForgotPasswordRequest>, ConfirmForgotPasswordRequest> {
    public Request<ConfirmForgotPasswordRequest> marshall(ConfirmForgotPasswordRequest confirmForgotPasswordRequest) {
        if (confirmForgotPasswordRequest != null) {
            Request<ConfirmForgotPasswordRequest> defaultRequest = new DefaultRequest(confirmForgotPasswordRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.ConfirmForgotPassword");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                String clientId;
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (confirmForgotPasswordRequest.getClientId() != null) {
                    clientId = confirmForgotPasswordRequest.getClientId();
                    jsonWriter.name("ClientId");
                    jsonWriter.value(clientId);
                }
                if (confirmForgotPasswordRequest.getSecretHash() != null) {
                    clientId = confirmForgotPasswordRequest.getSecretHash();
                    jsonWriter.name("SecretHash");
                    jsonWriter.value(clientId);
                }
                if (confirmForgotPasswordRequest.getUsername() != null) {
                    clientId = confirmForgotPasswordRequest.getUsername();
                    jsonWriter.name("Username");
                    jsonWriter.value(clientId);
                }
                if (confirmForgotPasswordRequest.getConfirmationCode() != null) {
                    clientId = confirmForgotPasswordRequest.getConfirmationCode();
                    jsonWriter.name("ConfirmationCode");
                    jsonWriter.value(clientId);
                }
                if (confirmForgotPasswordRequest.getPassword() != null) {
                    clientId = confirmForgotPasswordRequest.getPassword();
                    jsonWriter.name("Password");
                    jsonWriter.value(clientId);
                }
                if (confirmForgotPasswordRequest.getAnalyticsMetadata() != null) {
                    AnalyticsMetadataType analyticsMetadata = confirmForgotPasswordRequest.getAnalyticsMetadata();
                    jsonWriter.name("AnalyticsMetadata");
                    AnalyticsMetadataTypeJsonMarshaller.getInstance().marshall(analyticsMetadata, jsonWriter);
                }
                if (confirmForgotPasswordRequest.getUserContextData() != null) {
                    UserContextDataType userContextData = confirmForgotPasswordRequest.getUserContextData();
                    jsonWriter.name("UserContextData");
                    UserContextDataTypeJsonMarshaller.getInstance().marshall(userContextData, jsonWriter);
                }
                if (confirmForgotPasswordRequest.getClientMetadata() != null) {
                    confirmForgotPasswordRequest = confirmForgotPasswordRequest.getClientMetadata();
                    jsonWriter.name("ClientMetadata");
                    jsonWriter.beginObject();
                    for (Entry entry : confirmForgotPasswordRequest.entrySet()) {
                        String str = (String) entry.getValue();
                        if (str != null) {
                            jsonWriter.name((String) entry.getKey());
                            jsonWriter.value(str);
                        }
                    }
                    jsonWriter.endObject();
                }
                jsonWriter.endObject();
                jsonWriter.close();
                confirmForgotPasswordRequest = stringWriter.toString();
                byte[] bytes = confirmForgotPasswordRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(confirmForgotPasswordRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str2 = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str2) == null) {
                    defaultRequest.addHeader(str2, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (ConfirmForgotPasswordRequest confirmForgotPasswordRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(confirmForgotPasswordRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), confirmForgotPasswordRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(ConfirmForgotPasswordRequest)");
        }
    }
}
