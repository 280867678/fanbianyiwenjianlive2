package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.AdminForgetDeviceRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class AdminForgetDeviceRequestMarshaller implements Marshaller<Request<AdminForgetDeviceRequest>, AdminForgetDeviceRequest> {
    public Request<AdminForgetDeviceRequest> marshall(AdminForgetDeviceRequest adminForgetDeviceRequest) {
        if (adminForgetDeviceRequest != null) {
            Request<AdminForgetDeviceRequest> defaultRequest = new DefaultRequest(adminForgetDeviceRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.AdminForgetDevice");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                String userPoolId;
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (adminForgetDeviceRequest.getUserPoolId() != null) {
                    userPoolId = adminForgetDeviceRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(userPoolId);
                }
                if (adminForgetDeviceRequest.getUsername() != null) {
                    userPoolId = adminForgetDeviceRequest.getUsername();
                    jsonWriter.name("Username");
                    jsonWriter.value(userPoolId);
                }
                if (adminForgetDeviceRequest.getDeviceKey() != null) {
                    adminForgetDeviceRequest = adminForgetDeviceRequest.getDeviceKey();
                    jsonWriter.name("DeviceKey");
                    jsonWriter.value(adminForgetDeviceRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                adminForgetDeviceRequest = stringWriter.toString();
                byte[] bytes = adminForgetDeviceRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(adminForgetDeviceRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (AdminForgetDeviceRequest adminForgetDeviceRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(adminForgetDeviceRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), adminForgetDeviceRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(AdminForgetDeviceRequest)");
        }
    }
}
