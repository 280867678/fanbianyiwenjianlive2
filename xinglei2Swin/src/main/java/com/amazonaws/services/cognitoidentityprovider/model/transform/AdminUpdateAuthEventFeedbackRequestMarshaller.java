package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.AdminUpdateAuthEventFeedbackRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class AdminUpdateAuthEventFeedbackRequestMarshaller implements Marshaller<Request<AdminUpdateAuthEventFeedbackRequest>, AdminUpdateAuthEventFeedbackRequest> {
    public Request<AdminUpdateAuthEventFeedbackRequest> marshall(AdminUpdateAuthEventFeedbackRequest adminUpdateAuthEventFeedbackRequest) {
        if (adminUpdateAuthEventFeedbackRequest != null) {
            Request<AdminUpdateAuthEventFeedbackRequest> defaultRequest = new DefaultRequest(adminUpdateAuthEventFeedbackRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.AdminUpdateAuthEventFeedback");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                String userPoolId;
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (adminUpdateAuthEventFeedbackRequest.getUserPoolId() != null) {
                    userPoolId = adminUpdateAuthEventFeedbackRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(userPoolId);
                }
                if (adminUpdateAuthEventFeedbackRequest.getUsername() != null) {
                    userPoolId = adminUpdateAuthEventFeedbackRequest.getUsername();
                    jsonWriter.name("Username");
                    jsonWriter.value(userPoolId);
                }
                if (adminUpdateAuthEventFeedbackRequest.getEventId() != null) {
                    userPoolId = adminUpdateAuthEventFeedbackRequest.getEventId();
                    jsonWriter.name("EventId");
                    jsonWriter.value(userPoolId);
                }
                if (adminUpdateAuthEventFeedbackRequest.getFeedbackValue() != null) {
                    adminUpdateAuthEventFeedbackRequest = adminUpdateAuthEventFeedbackRequest.getFeedbackValue();
                    jsonWriter.name("FeedbackValue");
                    jsonWriter.value(adminUpdateAuthEventFeedbackRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                adminUpdateAuthEventFeedbackRequest = stringWriter.toString();
                byte[] bytes = adminUpdateAuthEventFeedbackRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(adminUpdateAuthEventFeedbackRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (AdminUpdateAuthEventFeedbackRequest adminUpdateAuthEventFeedbackRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(adminUpdateAuthEventFeedbackRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), adminUpdateAuthEventFeedbackRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(AdminUpdateAuthEventFeedbackRequest)");
        }
    }
}
