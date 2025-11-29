package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.AnalyticsMetadataType;
import com.amazonaws.services.cognitoidentityprovider.model.RespondToAuthChallengeRequest;
import com.amazonaws.services.cognitoidentityprovider.model.UserContextDataType;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;
import java.util.Map;
import java.util.Map.Entry;

public class RespondToAuthChallengeRequestMarshaller implements Marshaller<Request<RespondToAuthChallengeRequest>, RespondToAuthChallengeRequest> {
    public Request<RespondToAuthChallengeRequest> marshall(RespondToAuthChallengeRequest respondToAuthChallengeRequest) {
        if (respondToAuthChallengeRequest != null) {
            Request<RespondToAuthChallengeRequest> defaultRequest = new DefaultRequest(respondToAuthChallengeRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.RespondToAuthChallenge");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                String clientId;
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (respondToAuthChallengeRequest.getClientId() != null) {
                    clientId = respondToAuthChallengeRequest.getClientId();
                    jsonWriter.name("ClientId");
                    jsonWriter.value(clientId);
                }
                if (respondToAuthChallengeRequest.getChallengeName() != null) {
                    clientId = respondToAuthChallengeRequest.getChallengeName();
                    jsonWriter.name("ChallengeName");
                    jsonWriter.value(clientId);
                }
                if (respondToAuthChallengeRequest.getSession() != null) {
                    clientId = respondToAuthChallengeRequest.getSession();
                    jsonWriter.name("Session");
                    jsonWriter.value(clientId);
                }
                if (respondToAuthChallengeRequest.getChallengeResponses() != null) {
                    Map challengeResponses = respondToAuthChallengeRequest.getChallengeResponses();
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
                if (respondToAuthChallengeRequest.getAnalyticsMetadata() != null) {
                    AnalyticsMetadataType analyticsMetadata = respondToAuthChallengeRequest.getAnalyticsMetadata();
                    jsonWriter.name("AnalyticsMetadata");
                    AnalyticsMetadataTypeJsonMarshaller.getInstance().marshall(analyticsMetadata, jsonWriter);
                }
                if (respondToAuthChallengeRequest.getUserContextData() != null) {
                    UserContextDataType userContextData = respondToAuthChallengeRequest.getUserContextData();
                    jsonWriter.name("UserContextData");
                    UserContextDataTypeJsonMarshaller.getInstance().marshall(userContextData, jsonWriter);
                }
                if (respondToAuthChallengeRequest.getClientMetadata() != null) {
                    respondToAuthChallengeRequest = respondToAuthChallengeRequest.getClientMetadata();
                    jsonWriter.name("ClientMetadata");
                    jsonWriter.beginObject();
                    for (Entry entry2 : respondToAuthChallengeRequest.entrySet()) {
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
                respondToAuthChallengeRequest = stringWriter.toString();
                byte[] bytes = respondToAuthChallengeRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(respondToAuthChallengeRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str3 = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str3) == null) {
                    defaultRequest.addHeader(str3, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (RespondToAuthChallengeRequest respondToAuthChallengeRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(respondToAuthChallengeRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), respondToAuthChallengeRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(RespondToAuthChallengeRequest)");
        }
    }
}
