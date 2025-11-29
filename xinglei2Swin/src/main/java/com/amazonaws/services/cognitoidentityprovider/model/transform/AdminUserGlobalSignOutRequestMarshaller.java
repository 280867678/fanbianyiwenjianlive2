package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.AdminUserGlobalSignOutRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class AdminUserGlobalSignOutRequestMarshaller implements Marshaller<Request<AdminUserGlobalSignOutRequest>, AdminUserGlobalSignOutRequest> {
    public Request<AdminUserGlobalSignOutRequest> marshall(AdminUserGlobalSignOutRequest adminUserGlobalSignOutRequest) {
        if (adminUserGlobalSignOutRequest != null) {
            Request<AdminUserGlobalSignOutRequest> defaultRequest = new DefaultRequest(adminUserGlobalSignOutRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.AdminUserGlobalSignOut");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (adminUserGlobalSignOutRequest.getUserPoolId() != null) {
                    String userPoolId = adminUserGlobalSignOutRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(userPoolId);
                }
                if (adminUserGlobalSignOutRequest.getUsername() != null) {
                    adminUserGlobalSignOutRequest = adminUserGlobalSignOutRequest.getUsername();
                    jsonWriter.name("Username");
                    jsonWriter.value(adminUserGlobalSignOutRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                adminUserGlobalSignOutRequest = stringWriter.toString();
                byte[] bytes = adminUserGlobalSignOutRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(adminUserGlobalSignOutRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (AdminUserGlobalSignOutRequest adminUserGlobalSignOutRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(adminUserGlobalSignOutRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), adminUserGlobalSignOutRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(AdminUserGlobalSignOutRequest)");
        }
    }
}
