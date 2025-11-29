package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.ListUsersInGroupRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class ListUsersInGroupRequestMarshaller implements Marshaller<Request<ListUsersInGroupRequest>, ListUsersInGroupRequest> {
    public Request<ListUsersInGroupRequest> marshall(ListUsersInGroupRequest listUsersInGroupRequest) {
        if (listUsersInGroupRequest != null) {
            Request<ListUsersInGroupRequest> defaultRequest = new DefaultRequest(listUsersInGroupRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.ListUsersInGroup");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                String userPoolId;
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (listUsersInGroupRequest.getUserPoolId() != null) {
                    userPoolId = listUsersInGroupRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(userPoolId);
                }
                if (listUsersInGroupRequest.getGroupName() != null) {
                    userPoolId = listUsersInGroupRequest.getGroupName();
                    jsonWriter.name("GroupName");
                    jsonWriter.value(userPoolId);
                }
                if (listUsersInGroupRequest.getLimit() != null) {
                    Number limit = listUsersInGroupRequest.getLimit();
                    jsonWriter.name("Limit");
                    jsonWriter.value(limit);
                }
                if (listUsersInGroupRequest.getNextToken() != null) {
                    listUsersInGroupRequest = listUsersInGroupRequest.getNextToken();
                    jsonWriter.name("NextToken");
                    jsonWriter.value(listUsersInGroupRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                listUsersInGroupRequest = stringWriter.toString();
                byte[] bytes = listUsersInGroupRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(listUsersInGroupRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (ListUsersInGroupRequest listUsersInGroupRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(listUsersInGroupRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), listUsersInGroupRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(ListUsersInGroupRequest)");
        }
    }
}
