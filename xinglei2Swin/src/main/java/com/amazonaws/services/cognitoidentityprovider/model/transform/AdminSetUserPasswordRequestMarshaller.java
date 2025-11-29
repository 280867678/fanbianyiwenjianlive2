package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.AdminSetUserPasswordRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class AdminSetUserPasswordRequestMarshaller implements Marshaller<Request<AdminSetUserPasswordRequest>, AdminSetUserPasswordRequest> {
    public Request<AdminSetUserPasswordRequest> marshall(AdminSetUserPasswordRequest adminSetUserPasswordRequest) {
        if (adminSetUserPasswordRequest != null) {
            Request<AdminSetUserPasswordRequest> defaultRequest = new DefaultRequest(adminSetUserPasswordRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.AdminSetUserPassword");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                String userPoolId;
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (adminSetUserPasswordRequest.getUserPoolId() != null) {
                    userPoolId = adminSetUserPasswordRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(userPoolId);
                }
                if (adminSetUserPasswordRequest.getUsername() != null) {
                    userPoolId = adminSetUserPasswordRequest.getUsername();
                    jsonWriter.name("Username");
                    jsonWriter.value(userPoolId);
                }
                if (adminSetUserPasswordRequest.getPassword() != null) {
                    userPoolId = adminSetUserPasswordRequest.getPassword();
                    jsonWriter.name("Password");
                    jsonWriter.value(userPoolId);
                }
                if (adminSetUserPasswordRequest.getPermanent() != null) {
                    adminSetUserPasswordRequest = adminSetUserPasswordRequest.getPermanent();
                    jsonWriter.name("Permanent");
                    jsonWriter.value(adminSetUserPasswordRequest.booleanValue());
                }
                jsonWriter.endObject();
                jsonWriter.close();
                adminSetUserPasswordRequest = stringWriter.toString();
                byte[] bytes = adminSetUserPasswordRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(adminSetUserPasswordRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (AdminSetUserPasswordRequest adminSetUserPasswordRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(adminSetUserPasswordRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), adminSetUserPasswordRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(AdminSetUserPasswordRequest)");
        }
    }
}
