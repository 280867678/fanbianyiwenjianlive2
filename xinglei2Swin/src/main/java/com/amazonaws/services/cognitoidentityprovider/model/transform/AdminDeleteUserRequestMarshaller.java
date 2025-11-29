package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.AdminDeleteUserRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class AdminDeleteUserRequestMarshaller implements Marshaller<Request<AdminDeleteUserRequest>, AdminDeleteUserRequest> {
    public Request<AdminDeleteUserRequest> marshall(AdminDeleteUserRequest adminDeleteUserRequest) {
        if (adminDeleteUserRequest != null) {
            Request<AdminDeleteUserRequest> defaultRequest = new DefaultRequest(adminDeleteUserRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.AdminDeleteUser");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (adminDeleteUserRequest.getUserPoolId() != null) {
                    String userPoolId = adminDeleteUserRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(userPoolId);
                }
                if (adminDeleteUserRequest.getUsername() != null) {
                    adminDeleteUserRequest = adminDeleteUserRequest.getUsername();
                    jsonWriter.name("Username");
                    jsonWriter.value(adminDeleteUserRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                adminDeleteUserRequest = stringWriter.toString();
                byte[] bytes = adminDeleteUserRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(adminDeleteUserRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (AdminDeleteUserRequest adminDeleteUserRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(adminDeleteUserRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), adminDeleteUserRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(AdminDeleteUserRequest)");
        }
    }
}
