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
import java.io.Writer;
import java.util.Map.Entry;

public class ConfirmSignUpRequestMarshaller implements Marshaller<Request<ConfirmSignUpRequest>, ConfirmSignUpRequest> {
    public Request<ConfirmSignUpRequest> marshall(ConfirmSignUpRequest confirmSignUpRequest) {
        if (confirmSignUpRequest != null) {
            Request<ConfirmSignUpRequest> defaultRequest = new DefaultRequest(confirmSignUpRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.ConfirmSignUp");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                String clientId;
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (confirmSignUpRequest.getClientId() != null) {
                    clientId = confirmSignUpRequest.getClientId();
                    jsonWriter.name("ClientId");
                    jsonWriter.value(clientId);
                }
                if (confirmSignUpRequest.getSecretHash() != null) {
                    clientId = confirmSignUpRequest.getSecretHash();
                    jsonWriter.name("SecretHash");
                    jsonWriter.value(clientId);
                }
                if (confirmSignUpRequest.getUsername() != null) {
                    clientId = confirmSignUpRequest.getUsername();
                    jsonWriter.name("Username");
                    jsonWriter.value(clientId);
                }
                if (confirmSignUpRequest.getConfirmationCode() != null) {
                    clientId = confirmSignUpRequest.getConfirmationCode();
                    jsonWriter.name("ConfirmationCode");
                    jsonWriter.value(clientId);
                }
                if (confirmSignUpRequest.getForceAliasCreation() != null) {
                    Boolean forceAliasCreation = confirmSignUpRequest.getForceAliasCreation();
                    jsonWriter.name("ForceAliasCreation");
                    jsonWriter.value(forceAliasCreation.booleanValue());
                }
                if (confirmSignUpRequest.getAnalyticsMetadata() != null) {
                    AnalyticsMetadataType analyticsMetadata = confirmSignUpRequest.getAnalyticsMetadata();
                    jsonWriter.name("AnalyticsMetadata");
                    AnalyticsMetadataTypeJsonMarshaller.getInstance().marshall(analyticsMetadata, jsonWriter);
                }
                if (confirmSignUpRequest.getUserContextData() != null) {
                    UserContextDataType userContextData = confirmSignUpRequest.getUserContextData();
                    jsonWriter.name("UserContextData");
                    UserContextDataTypeJsonMarshaller.getInstance().marshall(userContextData, jsonWriter);
                }
                if (confirmSignUpRequest.getClientMetadata() != null) {
                    confirmSignUpRequest = confirmSignUpRequest.getClientMetadata();
                    jsonWriter.name("ClientMetadata");
                    jsonWriter.beginObject();
                    for (Entry entry : confirmSignUpRequest.entrySet()) {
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
                confirmSignUpRequest = stringWriter.toString();
                byte[] bytes = confirmSignUpRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(confirmSignUpRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str2 = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str2) == null) {
                    defaultRequest.addHeader(str2, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (ConfirmSignUpRequest confirmSignUpRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(confirmSignUpRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), confirmSignUpRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(ConfirmSignUpRequest)");
        }
    }
}
