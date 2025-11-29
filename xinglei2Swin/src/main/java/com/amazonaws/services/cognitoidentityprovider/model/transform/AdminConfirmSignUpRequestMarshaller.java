package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.AdminConfirmSignUpRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;
import java.util.Map.Entry;

public class AdminConfirmSignUpRequestMarshaller implements Marshaller<Request<AdminConfirmSignUpRequest>, AdminConfirmSignUpRequest> {
    public Request<AdminConfirmSignUpRequest> marshall(AdminConfirmSignUpRequest adminConfirmSignUpRequest) {
        if (adminConfirmSignUpRequest != null) {
            Request<AdminConfirmSignUpRequest> defaultRequest = new DefaultRequest(adminConfirmSignUpRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.AdminConfirmSignUp");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                String userPoolId;
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (adminConfirmSignUpRequest.getUserPoolId() != null) {
                    userPoolId = adminConfirmSignUpRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(userPoolId);
                }
                if (adminConfirmSignUpRequest.getUsername() != null) {
                    userPoolId = adminConfirmSignUpRequest.getUsername();
                    jsonWriter.name("Username");
                    jsonWriter.value(userPoolId);
                }
                if (adminConfirmSignUpRequest.getClientMetadata() != null) {
                    adminConfirmSignUpRequest = adminConfirmSignUpRequest.getClientMetadata();
                    jsonWriter.name("ClientMetadata");
                    jsonWriter.beginObject();
                    for (Entry entry : adminConfirmSignUpRequest.entrySet()) {
                        String str = (String) entry.getValue();
                        if (str != null) {
                            jsonWriter.name((String) entry.getKey());
                            jsonWriter.value(str);
                        }
                    }
                    jsonWriter.endObject();
                }
                jsonWriter.endObject();
                jsonWriter.close();
                adminConfirmSignUpRequest = stringWriter.toString();
                byte[] bytes = adminConfirmSignUpRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(adminConfirmSignUpRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str2 = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str2) == null) {
                    defaultRequest.addHeader(str2, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (AdminConfirmSignUpRequest adminConfirmSignUpRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(adminConfirmSignUpRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), adminConfirmSignUpRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(AdminConfirmSignUpRequest)");
        }
    }
}
