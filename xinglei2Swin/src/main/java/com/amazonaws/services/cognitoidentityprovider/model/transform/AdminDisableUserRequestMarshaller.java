package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.AdminDisableUserRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class AdminDisableUserRequestMarshaller implements Marshaller<Request<AdminDisableUserRequest>, AdminDisableUserRequest> {
    public Request<AdminDisableUserRequest> marshall(AdminDisableUserRequest adminDisableUserRequest) {
        if (adminDisableUserRequest != null) {
            Request<AdminDisableUserRequest> defaultRequest = new DefaultRequest(adminDisableUserRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.AdminDisableUser");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (adminDisableUserRequest.getUserPoolId() != null) {
                    String userPoolId = adminDisableUserRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(userPoolId);
                }
                if (adminDisableUserRequest.getUsername() != null) {
                    adminDisableUserRequest = adminDisableUserRequest.getUsername();
                    jsonWriter.name("Username");
                    jsonWriter.value(adminDisableUserRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                adminDisableUserRequest = stringWriter.toString();
                byte[] bytes = adminDisableUserRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(adminDisableUserRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (AdminDisableUserRequest adminDisableUserRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(adminDisableUserRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), adminDisableUserRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(AdminDisableUserRequest)");
        }
    }
}
