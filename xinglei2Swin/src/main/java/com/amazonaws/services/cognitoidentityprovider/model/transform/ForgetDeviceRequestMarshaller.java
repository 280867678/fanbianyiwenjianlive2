package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.ForgetDeviceRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class ForgetDeviceRequestMarshaller implements Marshaller<Request<ForgetDeviceRequest>, ForgetDeviceRequest> {
    public Request<ForgetDeviceRequest> marshall(ForgetDeviceRequest forgetDeviceRequest) {
        if (forgetDeviceRequest != null) {
            Request<ForgetDeviceRequest> defaultRequest = new DefaultRequest(forgetDeviceRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.ForgetDevice");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (forgetDeviceRequest.getAccessToken() != null) {
                    String accessToken = forgetDeviceRequest.getAccessToken();
                    jsonWriter.name("AccessToken");
                    jsonWriter.value(accessToken);
                }
                if (forgetDeviceRequest.getDeviceKey() != null) {
                    forgetDeviceRequest = forgetDeviceRequest.getDeviceKey();
                    jsonWriter.name("DeviceKey");
                    jsonWriter.value(forgetDeviceRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                forgetDeviceRequest = stringWriter.toString();
                byte[] bytes = forgetDeviceRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(forgetDeviceRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (ForgetDeviceRequest forgetDeviceRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(forgetDeviceRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), forgetDeviceRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(ForgetDeviceRequest)");
        }
    }
}
