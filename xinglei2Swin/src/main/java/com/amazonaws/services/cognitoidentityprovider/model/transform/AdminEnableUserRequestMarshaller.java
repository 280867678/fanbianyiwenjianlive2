package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.AdminEnableUserRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class AdminEnableUserRequestMarshaller implements Marshaller<Request<AdminEnableUserRequest>, AdminEnableUserRequest> {
    public Request<AdminEnableUserRequest> marshall(AdminEnableUserRequest adminEnableUserRequest) {
        if (adminEnableUserRequest != null) {
            Request<AdminEnableUserRequest> defaultRequest = new DefaultRequest(adminEnableUserRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.AdminEnableUser");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (adminEnableUserRequest.getUserPoolId() != null) {
                    String userPoolId = adminEnableUserRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(userPoolId);
                }
                if (adminEnableUserRequest.getUsername() != null) {
                    adminEnableUserRequest = adminEnableUserRequest.getUsername();
                    jsonWriter.name("Username");
                    jsonWriter.value(adminEnableUserRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                adminEnableUserRequest = stringWriter.toString();
                byte[] bytes = adminEnableUserRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(adminEnableUserRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (AdminEnableUserRequest adminEnableUserRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(adminEnableUserRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), adminEnableUserRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(AdminEnableUserRequest)");
        }
    }
}
