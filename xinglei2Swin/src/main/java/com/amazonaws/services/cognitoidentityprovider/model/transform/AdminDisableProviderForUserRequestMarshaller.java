package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.AdminDisableProviderForUserRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class AdminDisableProviderForUserRequestMarshaller implements Marshaller<Request<AdminDisableProviderForUserRequest>, AdminDisableProviderForUserRequest> {
    public Request<AdminDisableProviderForUserRequest> marshall(AdminDisableProviderForUserRequest adminDisableProviderForUserRequest) {
        if (adminDisableProviderForUserRequest != null) {
            Request<AdminDisableProviderForUserRequest> defaultRequest = new DefaultRequest(adminDisableProviderForUserRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.AdminDisableProviderForUser");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (adminDisableProviderForUserRequest.getUserPoolId() != null) {
                    String userPoolId = adminDisableProviderForUserRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(userPoolId);
                }
                if (adminDisableProviderForUserRequest.getUser() != null) {
                    adminDisableProviderForUserRequest = adminDisableProviderForUserRequest.getUser();
                    jsonWriter.name("User");
                    ProviderUserIdentifierTypeJsonMarshaller.getInstance().marshall(adminDisableProviderForUserRequest, jsonWriter);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                adminDisableProviderForUserRequest = stringWriter.toString();
                byte[] bytes = adminDisableProviderForUserRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(adminDisableProviderForUserRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (AdminDisableProviderForUserRequest adminDisableProviderForUserRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(adminDisableProviderForUserRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), adminDisableProviderForUserRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(AdminDisableProviderForUserRequest)");
        }
    }
}
