package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.AdminRemoveUserFromGroupRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class AdminRemoveUserFromGroupRequestMarshaller implements Marshaller<Request<AdminRemoveUserFromGroupRequest>, AdminRemoveUserFromGroupRequest> {
    public Request<AdminRemoveUserFromGroupRequest> marshall(AdminRemoveUserFromGroupRequest adminRemoveUserFromGroupRequest) {
        if (adminRemoveUserFromGroupRequest != null) {
            Request<AdminRemoveUserFromGroupRequest> defaultRequest = new DefaultRequest(adminRemoveUserFromGroupRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.AdminRemoveUserFromGroup");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                String userPoolId;
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (adminRemoveUserFromGroupRequest.getUserPoolId() != null) {
                    userPoolId = adminRemoveUserFromGroupRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(userPoolId);
                }
                if (adminRemoveUserFromGroupRequest.getUsername() != null) {
                    userPoolId = adminRemoveUserFromGroupRequest.getUsername();
                    jsonWriter.name("Username");
                    jsonWriter.value(userPoolId);
                }
                if (adminRemoveUserFromGroupRequest.getGroupName() != null) {
                    adminRemoveUserFromGroupRequest = adminRemoveUserFromGroupRequest.getGroupName();
                    jsonWriter.name("GroupName");
                    jsonWriter.value(adminRemoveUserFromGroupRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                adminRemoveUserFromGroupRequest = stringWriter.toString();
                byte[] bytes = adminRemoveUserFromGroupRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(adminRemoveUserFromGroupRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (AdminRemoveUserFromGroupRequest adminRemoveUserFromGroupRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(adminRemoveUserFromGroupRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), adminRemoveUserFromGroupRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(AdminRemoveUserFromGroupRequest)");
        }
    }
}
