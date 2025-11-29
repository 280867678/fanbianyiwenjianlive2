package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.UpdateAuthEventFeedbackRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class UpdateAuthEventFeedbackRequestMarshaller implements Marshaller<Request<UpdateAuthEventFeedbackRequest>, UpdateAuthEventFeedbackRequest> {
    public Request<UpdateAuthEventFeedbackRequest> marshall(UpdateAuthEventFeedbackRequest updateAuthEventFeedbackRequest) {
        if (updateAuthEventFeedbackRequest != null) {
            Request<UpdateAuthEventFeedbackRequest> defaultRequest = new DefaultRequest(updateAuthEventFeedbackRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.UpdateAuthEventFeedback");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                String userPoolId;
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (updateAuthEventFeedbackRequest.getUserPoolId() != null) {
                    userPoolId = updateAuthEventFeedbackRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(userPoolId);
                }
                if (updateAuthEventFeedbackRequest.getUsername() != null) {
                    userPoolId = updateAuthEventFeedbackRequest.getUsername();
                    jsonWriter.name("Username");
                    jsonWriter.value(userPoolId);
                }
                if (updateAuthEventFeedbackRequest.getEventId() != null) {
                    userPoolId = updateAuthEventFeedbackRequest.getEventId();
                    jsonWriter.name("EventId");
                    jsonWriter.value(userPoolId);
                }
                if (updateAuthEventFeedbackRequest.getFeedbackToken() != null) {
                    userPoolId = updateAuthEventFeedbackRequest.getFeedbackToken();
                    jsonWriter.name("FeedbackToken");
                    jsonWriter.value(userPoolId);
                }
                if (updateAuthEventFeedbackRequest.getFeedbackValue() != null) {
                    updateAuthEventFeedbackRequest = updateAuthEventFeedbackRequest.getFeedbackValue();
                    jsonWriter.name("FeedbackValue");
                    jsonWriter.value(updateAuthEventFeedbackRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                updateAuthEventFeedbackRequest = stringWriter.toString();
                byte[] bytes = updateAuthEventFeedbackRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(updateAuthEventFeedbackRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (UpdateAuthEventFeedbackRequest updateAuthEventFeedbackRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(updateAuthEventFeedbackRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), updateAuthEventFeedbackRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(UpdateAuthEventFeedbackRequest)");
        }
    }
}
