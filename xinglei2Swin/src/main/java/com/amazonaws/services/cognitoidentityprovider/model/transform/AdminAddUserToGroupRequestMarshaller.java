package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.AdminAddUserToGroupRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class AdminAddUserToGroupRequestMarshaller implements Marshaller<Request<AdminAddUserToGroupRequest>, AdminAddUserToGroupRequest> {
    public Request<AdminAddUserToGroupRequest> marshall(AdminAddUserToGroupRequest adminAddUserToGroupRequest) {
        if (adminAddUserToGroupRequest != null) {
            Request<AdminAddUserToGroupRequest> defaultRequest = new DefaultRequest(adminAddUserToGroupRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.AdminAddUserToGroup");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                String userPoolId;
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (adminAddUserToGroupRequest.getUserPoolId() != null) {
                    userPoolId = adminAddUserToGroupRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(userPoolId);
                }
                if (adminAddUserToGroupRequest.getUsername() != null) {
                    userPoolId = adminAddUserToGroupRequest.getUsername();
                    jsonWriter.name("Username");
                    jsonWriter.value(userPoolId);
                }
                if (adminAddUserToGroupRequest.getGroupName() != null) {
                    adminAddUserToGroupRequest = adminAddUserToGroupRequest.getGroupName();
                    jsonWriter.name("GroupName");
                    jsonWriter.value(adminAddUserToGroupRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                adminAddUserToGroupRequest = stringWriter.toString();
                byte[] bytes = adminAddUserToGroupRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(adminAddUserToGroupRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (AdminAddUserToGroupRequest adminAddUserToGroupRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(adminAddUserToGroupRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), adminAddUserToGroupRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(AdminAddUserToGroupRequest)");
        }
    }
}
