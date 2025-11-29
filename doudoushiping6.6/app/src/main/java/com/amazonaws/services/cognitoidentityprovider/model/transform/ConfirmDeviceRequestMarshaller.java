package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.cognito.clientcontext.datacollection.DataRecordKey;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.ConfirmDeviceRequest;
import com.amazonaws.services.cognitoidentityprovider.model.DeviceSecretVerifierConfigType;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;

/* loaded from: classes2.dex */
public class ConfirmDeviceRequestMarshaller implements Marshaller<Request<ConfirmDeviceRequest>, ConfirmDeviceRequest> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Request<ConfirmDeviceRequest> mo62079a(ConfirmDeviceRequest confirmDeviceRequest) {
        if (confirmDeviceRequest != null) {
            DefaultRequest defaultRequest = new DefaultRequest(confirmDeviceRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.mo66330a("X-Amz-Target", "AWSCognitoIdentityProviderService.ConfirmDevice");
            defaultRequest.mo66334a(HttpMethodName.POST);
            defaultRequest.mo66331a("/");
            try {
                StringWriter stringWriter = new StringWriter();
                AwsJsonWriter a = JsonUtils.m61772a(stringWriter);
                a.mo61780c();
                if (confirmDeviceRequest.getAccessToken() != null) {
                    String accessToken = confirmDeviceRequest.getAccessToken();
                    a.mo61786a("AccessToken");
                    a.mo61781b(accessToken);
                }
                if (confirmDeviceRequest.getDeviceKey() != null) {
                    String deviceKey = confirmDeviceRequest.getDeviceKey();
                    a.mo61786a("DeviceKey");
                    a.mo61781b(deviceKey);
                }
                if (confirmDeviceRequest.getDeviceSecretVerifierConfig() != null) {
                    DeviceSecretVerifierConfigType deviceSecretVerifierConfig = confirmDeviceRequest.getDeviceSecretVerifierConfig();
                    a.mo61786a("DeviceSecretVerifierConfig");
                    DeviceSecretVerifierConfigTypeJsonMarshaller.m64119a().m64118a(deviceSecretVerifierConfig, a);
                }
                if (confirmDeviceRequest.getDeviceName() != null) {
                    String deviceName = confirmDeviceRequest.getDeviceName();
                    a.mo61786a(DataRecordKey.f6187i);
                    a.mo61781b(deviceName);
                }
                a.mo61779d();
                a.mo61776g();
                String stringWriter2 = stringWriter.toString();
                byte[] bytes = stringWriter2.getBytes(StringUtils.f9201a);
                defaultRequest.mo66332a(new StringInputStream(stringWriter2));
                defaultRequest.mo66330a("Content-Length", Integer.toString(bytes.length));
                if (!defaultRequest.mo66326b().containsKey("Content-Type")) {
                    defaultRequest.mo66330a("Content-Type", "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (Throwable th) {
                throw new AmazonClientException("Unable to marshall request to JSON: " + th.getMessage(), th);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(ConfirmDeviceRequest)");
        }
    }
}
