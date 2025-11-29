package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.VerifySoftwareTokenRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;

/* loaded from: classes2.dex */
public class VerifySoftwareTokenRequestMarshaller implements Marshaller<Request<VerifySoftwareTokenRequest>, VerifySoftwareTokenRequest> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Request<VerifySoftwareTokenRequest> mo62079a(VerifySoftwareTokenRequest verifySoftwareTokenRequest) {
        if (verifySoftwareTokenRequest != null) {
            DefaultRequest defaultRequest = new DefaultRequest(verifySoftwareTokenRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.mo66330a("X-Amz-Target", "AWSCognitoIdentityProviderService.VerifySoftwareToken");
            defaultRequest.mo66334a(HttpMethodName.POST);
            defaultRequest.mo66331a("/");
            try {
                StringWriter stringWriter = new StringWriter();
                AwsJsonWriter a = JsonUtils.m61772a(stringWriter);
                a.mo61780c();
                if (verifySoftwareTokenRequest.getAccessToken() != null) {
                    String accessToken = verifySoftwareTokenRequest.getAccessToken();
                    a.mo61786a("AccessToken");
                    a.mo61781b(accessToken);
                }
                if (verifySoftwareTokenRequest.getSession() != null) {
                    String session = verifySoftwareTokenRequest.getSession();
                    a.mo61786a("Session");
                    a.mo61781b(session);
                }
                if (verifySoftwareTokenRequest.getUserCode() != null) {
                    String userCode = verifySoftwareTokenRequest.getUserCode();
                    a.mo61786a("UserCode");
                    a.mo61781b(userCode);
                }
                if (verifySoftwareTokenRequest.getFriendlyDeviceName() != null) {
                    String friendlyDeviceName = verifySoftwareTokenRequest.getFriendlyDeviceName();
                    a.mo61786a("FriendlyDeviceName");
                    a.mo61781b(friendlyDeviceName);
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
            throw new AmazonClientException("Invalid argument passed to marshall(VerifySoftwareTokenRequest)");
        }
    }
}
