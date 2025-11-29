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

/* loaded from: classes.dex */
public class RegisterDeviceRequestMarshaller implements Marshaller<Request<RegisterDeviceRequest>, RegisterDeviceRequest> {
    public Request<RegisterDeviceRequest> marshall(RegisterDeviceRequest registerDeviceRequest) {
        if (registerDeviceRequest != null) {
            DefaultRequest defaultRequest = new DefaultRequest(registerDeviceRequest, "AmazonCognitoSync");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoSyncService.RegisterDevice");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            String str = "";
            String replace = "/identitypools/{IdentityPoolId}/identity/{IdentityId}/device".replace("{IdentityPoolId}", registerDeviceRequest.getIdentityPoolId() == null ? str : StringUtils.fromString(registerDeviceRequest.getIdentityPoolId()));
            if (registerDeviceRequest.getIdentityId() != null) {
                str = StringUtils.fromString(registerDeviceRequest.getIdentityId());
            }
            String replaceAll = replace.replace("{IdentityId}", str).replaceAll("//", "/");
            if (replaceAll.contains("?")) {
                String substring = replaceAll.substring(replaceAll.indexOf("?") + 1);
                replaceAll = replaceAll.substring(0, replaceAll.indexOf("?"));
                for (String str2 : substring.split("[;&]")) {
                    String[] split = str2.split("=");
                    if (split.length == 2 && !split[1].isEmpty()) {
                        defaultRequest.addParameter(split[0], split[1]);
                    }
                }
            }
            defaultRequest.setResourcePath(replaceAll);
            try {
                StringWriter stringWriter = new StringWriter();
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
                String stringWriter2 = stringWriter.toString();
                byte[] bytes = stringWriter2.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(stringWriter2));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
                return defaultRequest;
            } catch (Throwable th) {
                throw new AmazonClientException("Unable to marshall request to JSON: " + th.getMessage(), th);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(...)");
        }
    }
}
