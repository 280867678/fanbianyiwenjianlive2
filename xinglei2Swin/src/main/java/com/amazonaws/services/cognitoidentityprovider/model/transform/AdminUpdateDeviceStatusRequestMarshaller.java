package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.AdminUpdateDeviceStatusRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class AdminUpdateDeviceStatusRequestMarshaller implements Marshaller<Request<AdminUpdateDeviceStatusRequest>, AdminUpdateDeviceStatusRequest> {
    public Request<AdminUpdateDeviceStatusRequest> marshall(AdminUpdateDeviceStatusRequest adminUpdateDeviceStatusRequest) {
        if (adminUpdateDeviceStatusRequest != null) {
            Request<AdminUpdateDeviceStatusRequest> defaultRequest = new DefaultRequest(adminUpdateDeviceStatusRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.AdminUpdateDeviceStatus");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                String userPoolId;
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (adminUpdateDeviceStatusRequest.getUserPoolId() != null) {
                    userPoolId = adminUpdateDeviceStatusRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(userPoolId);
                }
                if (adminUpdateDeviceStatusRequest.getUsername() != null) {
                    userPoolId = adminUpdateDeviceStatusRequest.getUsername();
                    jsonWriter.name("Username");
                    jsonWriter.value(userPoolId);
                }
                if (adminUpdateDeviceStatusRequest.getDeviceKey() != null) {
                    userPoolId = adminUpdateDeviceStatusRequest.getDeviceKey();
                    jsonWriter.name("DeviceKey");
                    jsonWriter.value(userPoolId);
                }
                if (adminUpdateDeviceStatusRequest.getDeviceRememberedStatus() != null) {
                    adminUpdateDeviceStatusRequest = adminUpdateDeviceStatusRequest.getDeviceRememberedStatus();
                    jsonWriter.name("DeviceRememberedStatus");
                    jsonWriter.value(adminUpdateDeviceStatusRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                adminUpdateDeviceStatusRequest = stringWriter.toString();
                byte[] bytes = adminUpdateDeviceStatusRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(adminUpdateDeviceStatusRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (AdminUpdateDeviceStatusRequest adminUpdateDeviceStatusRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(adminUpdateDeviceStatusRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), adminUpdateDeviceStatusRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(AdminUpdateDeviceStatusRequest)");
        }
    }
}
