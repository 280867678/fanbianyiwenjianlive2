package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.AdminInitiateAuthRequest;
import com.amazonaws.services.cognitoidentityprovider.model.AnalyticsMetadataType;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;
import java.util.Map;
import java.util.Map.Entry;

public class AdminInitiateAuthRequestMarshaller implements Marshaller<Request<AdminInitiateAuthRequest>, AdminInitiateAuthRequest> {
    public Request<AdminInitiateAuthRequest> marshall(AdminInitiateAuthRequest adminInitiateAuthRequest) {
        if (adminInitiateAuthRequest != null) {
            Request<AdminInitiateAuthRequest> defaultRequest = new DefaultRequest(adminInitiateAuthRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.AdminInitiateAuth");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                String userPoolId;
                Map authParameters;
                String str;
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (adminInitiateAuthRequest.getUserPoolId() != null) {
                    userPoolId = adminInitiateAuthRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(userPoolId);
                }
                if (adminInitiateAuthRequest.getClientId() != null) {
                    userPoolId = adminInitiateAuthRequest.getClientId();
                    jsonWriter.name("ClientId");
                    jsonWriter.value(userPoolId);
                }
                if (adminInitiateAuthRequest.getAuthFlow() != null) {
                    userPoolId = adminInitiateAuthRequest.getAuthFlow();
                    jsonWriter.name("AuthFlow");
                    jsonWriter.value(userPoolId);
                }
                if (adminInitiateAuthRequest.getAuthParameters() != null) {
                    authParameters = adminInitiateAuthRequest.getAuthParameters();
                    jsonWriter.name("AuthParameters");
                    jsonWriter.beginObject();
                    for (Entry entry : authParameters.entrySet()) {
                        str = (String) entry.getValue();
                        if (str != null) {
                            jsonWriter.name((String) entry.getKey());
                            jsonWriter.value(str);
                        }
                    }
                    jsonWriter.endObject();
                }
                if (adminInitiateAuthRequest.getClientMetadata() != null) {
                    authParameters = adminInitiateAuthRequest.getClientMetadata();
                    jsonWriter.name("ClientMetadata");
                    jsonWriter.beginObject();
                    for (Entry entry2 : authParameters.entrySet()) {
                        str = (String) entry2.getValue();
                        if (str != null) {
                            jsonWriter.name((String) entry2.getKey());
                            jsonWriter.value(str);
                        }
                    }
                    jsonWriter.endObject();
                }
                if (adminInitiateAuthRequest.getAnalyticsMetadata() != null) {
                    AnalyticsMetadataType analyticsMetadata = adminInitiateAuthRequest.getAnalyticsMetadata();
                    jsonWriter.name("AnalyticsMetadata");
                    AnalyticsMetadataTypeJsonMarshaller.getInstance().marshall(analyticsMetadata, jsonWriter);
                }
                if (adminInitiateAuthRequest.getContextData() != null) {
                    adminInitiateAuthRequest = adminInitiateAuthRequest.getContextData();
                    jsonWriter.name("ContextData");
                    ContextDataTypeJsonMarshaller.getInstance().marshall(adminInitiateAuthRequest, jsonWriter);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                adminInitiateAuthRequest = stringWriter.toString();
                byte[] bytes = adminInitiateAuthRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(adminInitiateAuthRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str2 = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str2) == null) {
                    defaultRequest.addHeader(str2, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (AdminInitiateAuthRequest adminInitiateAuthRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(adminInitiateAuthRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), adminInitiateAuthRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(AdminInitiateAuthRequest)");
        }
    }
}
