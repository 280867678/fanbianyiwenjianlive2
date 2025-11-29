package com.amazonaws.services.cognitosync.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.cognito.clientcontext.datacollection.DataRecordKey;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitosync.model.RegisterDeviceRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class RegisterDeviceRequestMarshaller implements Marshaller<Request<RegisterDeviceRequest>, RegisterDeviceRequest> {
    public Request<RegisterDeviceRequest> marshall(RegisterDeviceRequest registerDeviceRequest) {
        if (registerDeviceRequest != null) {
            Request<RegisterDeviceRequest> defaultRequest = new DefaultRequest(registerDeviceRequest, "AmazonCognitoSync");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoSyncService.RegisterDevice");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            CharSequence charSequence = "";
            String replace = "/identitypools/{IdentityPoolId}/identity/{IdentityId}/device".replace("{IdentityPoolId}", registerDeviceRequest.getIdentityPoolId() == null ? charSequence : StringUtils.fromString(registerDeviceRequest.getIdentityPoolId()));
            if (registerDeviceRequest.getIdentityId() != null) {
                charSequence = StringUtils.fromString(registerDeviceRequest.getIdentityId());
            }
            replace = replace.replace("{IdentityId}", charSequence).replaceAll("//", "/");
            String str = "?";
            if (replace.contains(str)) {
                String substring = replace.substring(replace.indexOf(str) + 1);
                replace = replace.substring(0, replace.indexOf(str));
                for (String split : substring.split("[;&]")) {
                    String[] split2 = split.split("=");
                    if (split2.length == 2 && !split2[1].isEmpty()) {
                        defaultRequest.addParameter(split2[0], split2[1]);
                    }
                }
            }
            defaultRequest.setResourcePath(replace);
            try {
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (registerDeviceRequest.getPlatform() != null) {
                    jsonWriter.name(DataRecordKey.PLATFORM).value(registerDeviceRequest.getPlatform());
                }
                if (registerDeviceRequest.getToken() != null) {
                    jsonWriter.name("Token").value(registerDeviceRequest.getToken());
                }
                jsonWriter.endObject();
                jsonWriter.close();
                registerDeviceRequest = stringWriter.toString();
                byte[] bytes = registerDeviceRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(registerDeviceRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
                return defaultRequest;
            } catch (RegisterDeviceRequest registerDeviceRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(registerDeviceRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), registerDeviceRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(...)");
        }
    }
}
