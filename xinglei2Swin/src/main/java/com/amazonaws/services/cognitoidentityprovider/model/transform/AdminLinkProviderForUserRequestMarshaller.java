package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.AdminLinkProviderForUserRequest;
import com.amazonaws.services.cognitoidentityprovider.model.ProviderUserIdentifierType;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class AdminLinkProviderForUserRequestMarshaller implements Marshaller<Request<AdminLinkProviderForUserRequest>, AdminLinkProviderForUserRequest> {
    public Request<AdminLinkProviderForUserRequest> marshall(AdminLinkProviderForUserRequest adminLinkProviderForUserRequest) {
        if (adminLinkProviderForUserRequest != null) {
            Request<AdminLinkProviderForUserRequest> defaultRequest = new DefaultRequest(adminLinkProviderForUserRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.AdminLinkProviderForUser");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (adminLinkProviderForUserRequest.getUserPoolId() != null) {
                    String userPoolId = adminLinkProviderForUserRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(userPoolId);
                }
                if (adminLinkProviderForUserRequest.getDestinationUser() != null) {
                    ProviderUserIdentifierType destinationUser = adminLinkProviderForUserRequest.getDestinationUser();
                    jsonWriter.name("DestinationUser");
                    ProviderUserIdentifierTypeJsonMarshaller.getInstance().marshall(destinationUser, jsonWriter);
                }
                if (adminLinkProviderForUserRequest.getSourceUser() != null) {
                    adminLinkProviderForUserRequest = adminLinkProviderForUserRequest.getSourceUser();
                    jsonWriter.name("SourceUser");
                    ProviderUserIdentifierTypeJsonMarshaller.getInstance().marshall(adminLinkProviderForUserRequest, jsonWriter);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                adminLinkProviderForUserRequest = stringWriter.toString();
                byte[] bytes = adminLinkProviderForUserRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(adminLinkProviderForUserRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (AdminLinkProviderForUserRequest adminLinkProviderForUserRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(adminLinkProviderForUserRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), adminLinkProviderForUserRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(AdminLinkProviderForUserRequest)");
        }
    }
}
