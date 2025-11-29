package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.AnalyticsMetadataType;
import com.amazonaws.services.cognitoidentityprovider.model.AttributeType;
import com.amazonaws.services.cognitoidentityprovider.model.SignUpRequest;
import com.amazonaws.services.cognitoidentityprovider.model.UserContextDataType;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;
import java.util.List;
import java.util.Map.Entry;

public class SignUpRequestMarshaller implements Marshaller<Request<SignUpRequest>, SignUpRequest> {
    public Request<SignUpRequest> marshall(SignUpRequest signUpRequest) {
        if (signUpRequest != null) {
            Request<SignUpRequest> defaultRequest = new DefaultRequest(signUpRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.SignUp");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                String clientId;
                List<AttributeType> userAttributes;
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (signUpRequest.getClientId() != null) {
                    clientId = signUpRequest.getClientId();
                    jsonWriter.name("ClientId");
                    jsonWriter.value(clientId);
                }
                if (signUpRequest.getSecretHash() != null) {
                    clientId = signUpRequest.getSecretHash();
                    jsonWriter.name("SecretHash");
                    jsonWriter.value(clientId);
                }
                if (signUpRequest.getUsername() != null) {
                    clientId = signUpRequest.getUsername();
                    jsonWriter.name("Username");
                    jsonWriter.value(clientId);
                }
                if (signUpRequest.getPassword() != null) {
                    clientId = signUpRequest.getPassword();
                    jsonWriter.name("Password");
                    jsonWriter.value(clientId);
                }
                if (signUpRequest.getUserAttributes() != null) {
                    userAttributes = signUpRequest.getUserAttributes();
                    jsonWriter.name("UserAttributes");
                    jsonWriter.beginArray();
                    for (AttributeType attributeType : userAttributes) {
                        if (attributeType != null) {
                            AttributeTypeJsonMarshaller.getInstance().marshall(attributeType, jsonWriter);
                        }
                    }
                    jsonWriter.endArray();
                }
                if (signUpRequest.getValidationData() != null) {
                    userAttributes = signUpRequest.getValidationData();
                    jsonWriter.name("ValidationData");
                    jsonWriter.beginArray();
                    for (AttributeType attributeType2 : userAttributes) {
                        if (attributeType2 != null) {
                            AttributeTypeJsonMarshaller.getInstance().marshall(attributeType2, jsonWriter);
                        }
                    }
                    jsonWriter.endArray();
                }
                if (signUpRequest.getAnalyticsMetadata() != null) {
                    AnalyticsMetadataType analyticsMetadata = signUpRequest.getAnalyticsMetadata();
                    jsonWriter.name("AnalyticsMetadata");
                    AnalyticsMetadataTypeJsonMarshaller.getInstance().marshall(analyticsMetadata, jsonWriter);
                }
                if (signUpRequest.getUserContextData() != null) {
                    UserContextDataType userContextData = signUpRequest.getUserContextData();
                    jsonWriter.name("UserContextData");
                    UserContextDataTypeJsonMarshaller.getInstance().marshall(userContextData, jsonWriter);
                }
                if (signUpRequest.getClientMetadata() != null) {
                    signUpRequest = signUpRequest.getClientMetadata();
                    jsonWriter.name("ClientMetadata");
                    jsonWriter.beginObject();
                    for (Entry entry : signUpRequest.entrySet()) {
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
                signUpRequest = stringWriter.toString();
                byte[] bytes = signUpRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(signUpRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str2 = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str2) == null) {
                    defaultRequest.addHeader(str2, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (SignUpRequest signUpRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(signUpRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), signUpRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(SignUpRequest)");
        }
    }
}
