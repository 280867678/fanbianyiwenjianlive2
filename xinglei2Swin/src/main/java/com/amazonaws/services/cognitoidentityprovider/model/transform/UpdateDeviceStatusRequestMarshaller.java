package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.UpdateDeviceStatusRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class UpdateDeviceStatusRequestMarshaller implements Marshaller<Request<UpdateDeviceStatusRequest>, UpdateDeviceStatusRequest> {
    public Request<UpdateDeviceStatusRequest> marshall(UpdateDeviceStatusRequest updateDeviceStatusRequest) {
        if (updateDeviceStatusRequest != null) {
            Request<UpdateDeviceStatusRequest> defaultRequest = new DefaultRequest(updateDeviceStatusRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.UpdateDeviceStatus");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                String accessToken;
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (updateDeviceStatusRequest.getAccessToken() != null) {
                    accessToken = updateDeviceStatusRequest.getAccessToken();
                    jsonWriter.name("AccessToken");
                    jsonWriter.value(accessToken);
                }
                if (updateDeviceStatusRequest.getDeviceKey() != null) {
                    accessToken = updateDeviceStatusRequest.getDeviceKey();
                    jsonWriter.name("DeviceKey");
                    jsonWriter.value(accessToken);
                }
                if (updateDeviceStatusRequest.getDeviceRememberedStatus() != null) {
                    updateDeviceStatusRequest = updateDeviceStatusRequest.getDeviceRememberedStatus();
                    jsonWriter.name("DeviceRememberedStatus");
                    jsonWriter.value(updateDeviceStatusRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                updateDeviceStatusRequest = stringWriter.toString();
                byte[] bytes = updateDeviceStatusRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(updateDeviceStatusRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (UpdateDeviceStatusRequest updateDeviceStatusRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(updateDeviceStatusRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), updateDeviceStatusRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(UpdateDeviceStatusRequest)");
        }
    }
}
