package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.GetDeviceRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class GetDeviceRequestMarshaller implements Marshaller<Request<GetDeviceRequest>, GetDeviceRequest> {
    public Request<GetDeviceRequest> marshall(GetDeviceRequest getDeviceRequest) {
        if (getDeviceRequest != null) {
            Request<GetDeviceRequest> defaultRequest = new DefaultRequest(getDeviceRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.GetDevice");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (getDeviceRequest.getDeviceKey() != null) {
                    String deviceKey = getDeviceRequest.getDeviceKey();
                    jsonWriter.name("DeviceKey");
                    jsonWriter.value(deviceKey);
                }
                if (getDeviceRequest.getAccessToken() != null) {
                    getDeviceRequest = getDeviceRequest.getAccessToken();
                    jsonWriter.name("AccessToken");
                    jsonWriter.value(getDeviceRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                getDeviceRequest = stringWriter.toString();
                byte[] bytes = getDeviceRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(getDeviceRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (GetDeviceRequest getDeviceRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(getDeviceRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), getDeviceRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(GetDeviceRequest)");
        }
    }
}
