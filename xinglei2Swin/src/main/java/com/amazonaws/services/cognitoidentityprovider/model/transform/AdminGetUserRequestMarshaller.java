package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.AdminGetUserRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class AdminGetUserRequestMarshaller implements Marshaller<Request<AdminGetUserRequest>, AdminGetUserRequest> {
    public Request<AdminGetUserRequest> marshall(AdminGetUserRequest adminGetUserRequest) {
        if (adminGetUserRequest != null) {
            Request<AdminGetUserRequest> defaultRequest = new DefaultRequest(adminGetUserRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.AdminGetUser");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (adminGetUserRequest.getUserPoolId() != null) {
                    String userPoolId = adminGetUserRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(userPoolId);
                }
                if (adminGetUserRequest.getUsername() != null) {
                    adminGetUserRequest = adminGetUserRequest.getUsername();
                    jsonWriter.name("Username");
                    jsonWriter.value(adminGetUserRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                adminGetUserRequest = stringWriter.toString();
                byte[] bytes = adminGetUserRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(adminGetUserRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (AdminGetUserRequest adminGetUserRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(adminGetUserRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), adminGetUserRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(AdminGetUserRequest)");
        }
    }
}
