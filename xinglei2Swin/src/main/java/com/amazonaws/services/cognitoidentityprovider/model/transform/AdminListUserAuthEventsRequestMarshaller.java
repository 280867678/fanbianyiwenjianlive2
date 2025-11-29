package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.AdminListUserAuthEventsRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class AdminListUserAuthEventsRequestMarshaller implements Marshaller<Request<AdminListUserAuthEventsRequest>, AdminListUserAuthEventsRequest> {
    public Request<AdminListUserAuthEventsRequest> marshall(AdminListUserAuthEventsRequest adminListUserAuthEventsRequest) {
        if (adminListUserAuthEventsRequest != null) {
            Request<AdminListUserAuthEventsRequest> defaultRequest = new DefaultRequest(adminListUserAuthEventsRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.AdminListUserAuthEvents");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                String userPoolId;
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (adminListUserAuthEventsRequest.getUserPoolId() != null) {
                    userPoolId = adminListUserAuthEventsRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(userPoolId);
                }
                if (adminListUserAuthEventsRequest.getUsername() != null) {
                    userPoolId = adminListUserAuthEventsRequest.getUsername();
                    jsonWriter.name("Username");
                    jsonWriter.value(userPoolId);
                }
                if (adminListUserAuthEventsRequest.getMaxResults() != null) {
                    Number maxResults = adminListUserAuthEventsRequest.getMaxResults();
                    jsonWriter.name("MaxResults");
                    jsonWriter.value(maxResults);
                }
                if (adminListUserAuthEventsRequest.getNextToken() != null) {
                    adminListUserAuthEventsRequest = adminListUserAuthEventsRequest.getNextToken();
                    jsonWriter.name("NextToken");
                    jsonWriter.value(adminListUserAuthEventsRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                adminListUserAuthEventsRequest = stringWriter.toString();
                byte[] bytes = adminListUserAuthEventsRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(adminListUserAuthEventsRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (AdminListUserAuthEventsRequest adminListUserAuthEventsRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(adminListUserAuthEventsRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), adminListUserAuthEventsRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(AdminListUserAuthEventsRequest)");
        }
    }
}
