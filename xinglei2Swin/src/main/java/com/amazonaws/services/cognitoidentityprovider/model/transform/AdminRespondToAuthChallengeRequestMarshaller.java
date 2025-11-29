package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.AdminRespondToAuthChallengeRequest;
import com.amazonaws.services.cognitoidentityprovider.model.AnalyticsMetadataType;
import com.amazonaws.services.cognitoidentityprovider.model.ContextDataType;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;
import java.util.Map;
import java.util.Map.Entry;

public class AdminRespondToAuthChallengeRequestMarshaller implements Marshaller<Request<AdminRespondToAuthChallengeRequest>, AdminRespondToAuthChallengeRequest> {
    public Request<AdminRespondToAuthChallengeRequest> marshall(AdminRespondToAuthChallengeRequest adminRespondToAuthChallengeRequest) {
        if (adminRespondToAuthChallengeRequest != null) {
            Request<AdminRespondToAuthChallengeRequest> defaultRequest = new DefaultRequest(adminRespondToAuthChallengeRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.AdminRespondToAuthChallenge");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                String userPoolId;
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (adminRespondToAuthChallengeRequest.getUserPoolId() != null) {
                    userPoolId = adminRespondToAuthChallengeRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(userPoolId);
                }
                if (adminRespondToAuthChallengeRequest.getClientId() != null) {
                    userPoolId = adminRespondToAuthChallengeRequest.getClientId();
                    jsonWriter.name("ClientId");
                    jsonWriter.value(userPoolId);
                }
                if (adminRespondToAuthChallengeRequest.getChallengeName() != null) {
                    userPoolId = adminRespondToAuthChallengeRequest.getChallengeName();
                    jsonWriter.name("ChallengeName");
                    jsonWriter.value(userPoolId);
                }
                if (adminRespondToAuthChallengeRequest.getChallengeResponses() != null) {
                    Map challengeResponses = adminRespondToAuthChallengeRequest.getChallengeResponses();
                    jsonWriter.name("ChallengeResponses");
                    jsonWriter.beginObject();
                    for (Entry entry : challengeResponses.entrySet()) {
                        String str = (String) entry.getValue();
                        if (str != null) {
                            jsonWriter.name((String) entry.getKey());
                            jsonWriter.value(str);
                        }
                    }
                    jsonWriter.endObject();
                }
                if (adminRespondToAuthChallengeRequest.getSession() != null) {
                    userPoolId = adminRespondToAuthChallengeRequest.getSession();
                    jsonWriter.name("Session");
                    jsonWriter.value(userPoolId);
                }
                if (adminRespondToAuthChallengeRequest.getAnalyticsMetadata() != null) {
                    AnalyticsMetadataType analyticsMetadata = adminRespondToAuthChallengeRequest.getAnalyticsMetadata();
                    jsonWriter.name("AnalyticsMetadata");
                    AnalyticsMetadataTypeJsonMarshaller.getInstance().marshall(analyticsMetadata, jsonWriter);
                }
                if (adminRespondToAuthChallengeRequest.getContextData() != null) {
                    ContextDataType contextData = adminRespondToAuthChallengeRequest.getContextData();
                    jsonWriter.name("ContextData");
                    ContextDataTypeJsonMarshaller.getInstance().marshall(contextData, jsonWriter);
                }
                if (adminRespondToAuthChallengeRequest.getClientMetadata() != null) {
                    adminRespondToAuthChallengeRequest = adminRespondToAuthChallengeRequest.getClientMetadata();
                    jsonWriter.name("ClientMetadata");
                    jsonWriter.beginObject();
                    for (Entry entry2 : adminRespondToAuthChallengeRequest.entrySet()) {
                        String str2 = (String) entry2.getValue();
                        if (str2 != null) {
                            jsonWriter.name((String) entry2.getKey());
                            jsonWriter.value(str2);
                        }
                    }
                    jsonWriter.endObject();
                }
                jsonWriter.endObject();
                jsonWriter.close();
                adminRespondToAuthChallengeRequest = stringWriter.toString();
                byte[] bytes = adminRespondToAuthChallengeRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(adminRespondToAuthChallengeRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str3 = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str3) == null) {
                    defaultRequest.addHeader(str3, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (AdminRespondToAuthChallengeRequest adminRespondToAuthChallengeRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(adminRespondToAuthChallengeRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), adminRespondToAuthChallengeRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(AdminRespondToAuthChallengeRequest)");
        }
    }
}
