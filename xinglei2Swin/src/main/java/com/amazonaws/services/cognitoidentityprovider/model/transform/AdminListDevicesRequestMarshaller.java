package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.AdminListDevicesRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class AdminListDevicesRequestMarshaller implements Marshaller<Request<AdminListDevicesRequest>, AdminListDevicesRequest> {
    public Request<AdminListDevicesRequest> marshall(AdminListDevicesRequest adminListDevicesRequest) {
        if (adminListDevicesRequest != null) {
            Request<AdminListDevicesRequest> defaultRequest = new DefaultRequest(adminListDevicesRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.AdminListDevices");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                String userPoolId;
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (adminListDevicesRequest.getUserPoolId() != null) {
                    userPoolId = adminListDevicesRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(userPoolId);
                }
                if (adminListDevicesRequest.getUsername() != null) {
                    userPoolId = adminListDevicesRequest.getUsername();
                    jsonWriter.name("Username");
                    jsonWriter.value(userPoolId);
                }
                if (adminListDevicesRequest.getLimit() != null) {
                    Number limit = adminListDevicesRequest.getLimit();
                    jsonWriter.name("Limit");
                    jsonWriter.value(limit);
                }
                if (adminListDevicesRequest.getPaginationToken() != null) {
                    adminListDevicesRequest = adminListDevicesRequest.getPaginationToken();
                    jsonWriter.name("PaginationToken");
                    jsonWriter.value(adminListDevicesRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                adminListDevicesRequest = stringWriter.toString();
                byte[] bytes = adminListDevicesRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(adminListDevicesRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (AdminListDevicesRequest adminListDevicesRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(adminListDevicesRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), adminListDevicesRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(AdminListDevicesRequest)");
        }
    }
}
