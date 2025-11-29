package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.AdminDeleteUserAttributesRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class AdminDeleteUserAttributesRequestMarshaller implements Marshaller<Request<AdminDeleteUserAttributesRequest>, AdminDeleteUserAttributesRequest> {
    public Request<AdminDeleteUserAttributesRequest> marshall(AdminDeleteUserAttributesRequest adminDeleteUserAttributesRequest) {
        if (adminDeleteUserAttributesRequest != null) {
            Request<AdminDeleteUserAttributesRequest> defaultRequest = new DefaultRequest(adminDeleteUserAttributesRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.AdminDeleteUserAttributes");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                String userPoolId;
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (adminDeleteUserAttributesRequest.getUserPoolId() != null) {
                    userPoolId = adminDeleteUserAttributesRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(userPoolId);
                }
                if (adminDeleteUserAttributesRequest.getUsername() != null) {
                    userPoolId = adminDeleteUserAttributesRequest.getUsername();
                    jsonWriter.name("Username");
                    jsonWriter.value(userPoolId);
                }
                if (adminDeleteUserAttributesRequest.getUserAttributeNames() != null) {
                    AdminDeleteUserAttributesRequest<String> userAttributeNames = adminDeleteUserAttributesRequest.getUserAttributeNames();
                    jsonWriter.name("UserAttributeNames");
                    jsonWriter.beginArray();
                    for (String userPoolId2 : userAttributeNames) {
                        if (userPoolId2 != null) {
                            jsonWriter.value(userPoolId2);
                        }
                    }
                    jsonWriter.endArray();
                }
                jsonWriter.endObject();
                jsonWriter.close();
                adminDeleteUserAttributesRequest = stringWriter.toString();
                byte[] bytes = adminDeleteUserAttributesRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(adminDeleteUserAttributesRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (AdminDeleteUserAttributesRequest adminDeleteUserAttributesRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(adminDeleteUserAttributesRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), adminDeleteUserAttributesRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(AdminDeleteUserAttributesRequest)");
        }
    }
}
