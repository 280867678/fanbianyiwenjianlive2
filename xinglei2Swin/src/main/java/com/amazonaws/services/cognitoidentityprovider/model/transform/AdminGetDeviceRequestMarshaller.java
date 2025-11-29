package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.AdminGetDeviceRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class AdminGetDeviceRequestMarshaller implements Marshaller<Request<AdminGetDeviceRequest>, AdminGetDeviceRequest> {
    public Request<AdminGetDeviceRequest> marshall(AdminGetDeviceRequest adminGetDeviceRequest) {
        if (adminGetDeviceRequest != null) {
            Request<AdminGetDeviceRequest> defaultRequest = new DefaultRequest(adminGetDeviceRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.AdminGetDevice");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                String deviceKey;
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (adminGetDeviceRequest.getDeviceKey() != null) {
                    deviceKey = adminGetDeviceRequest.getDeviceKey();
                    jsonWriter.name("DeviceKey");
                    jsonWriter.value(deviceKey);
                }
                if (adminGetDeviceRequest.getUserPoolId() != null) {
                    deviceKey = adminGetDeviceRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(deviceKey);
                }
                if (adminGetDeviceRequest.getUsername() != null) {
                    adminGetDeviceRequest = adminGetDeviceRequest.getUsername();
                    jsonWriter.name("Username");
                    jsonWriter.value(adminGetDeviceRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                adminGetDeviceRequest = stringWriter.toString();
                byte[] bytes = adminGetDeviceRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(adminGetDeviceRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (AdminGetDeviceRequest adminGetDeviceRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(adminGetDeviceRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), adminGetDeviceRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(AdminGetDeviceRequest)");
        }
    }
}
