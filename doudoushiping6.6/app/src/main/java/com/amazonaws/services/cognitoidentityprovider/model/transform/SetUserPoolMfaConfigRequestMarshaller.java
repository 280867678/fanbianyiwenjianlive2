package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.SetUserPoolMfaConfigRequest;
import com.amazonaws.services.cognitoidentityprovider.model.SmsMfaConfigType;
import com.amazonaws.services.cognitoidentityprovider.model.SoftwareTokenMfaConfigType;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;

/* loaded from: classes2.dex */
public class SetUserPoolMfaConfigRequestMarshaller implements Marshaller<Request<SetUserPoolMfaConfigRequest>, SetUserPoolMfaConfigRequest> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Request<SetUserPoolMfaConfigRequest> mo62079a(SetUserPoolMfaConfigRequest setUserPoolMfaConfigRequest) {
        if (setUserPoolMfaConfigRequest != null) {
            DefaultRequest defaultRequest = new DefaultRequest(setUserPoolMfaConfigRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.mo66330a("X-Amz-Target", "AWSCognitoIdentityProviderService.SetUserPoolMfaConfig");
            defaultRequest.mo66334a(HttpMethodName.POST);
            defaultRequest.mo66331a("/");
            try {
                StringWriter stringWriter = new StringWriter();
                AwsJsonWriter a = JsonUtils.m61772a(stringWriter);
                a.mo61780c();
                if (setUserPoolMfaConfigRequest.getUserPoolId() != null) {
                    String userPoolId = setUserPoolMfaConfigRequest.getUserPoolId();
                    a.mo61786a("UserPoolId");
                    a.mo61781b(userPoolId);
                }
                if (setUserPoolMfaConfigRequest.getSmsMfaConfiguration() != null) {
                    SmsMfaConfigType smsMfaConfiguration = setUserPoolMfaConfigRequest.getSmsMfaConfiguration();
                    a.mo61786a("SmsMfaConfiguration");
                    SmsMfaConfigTypeJsonMarshaller.m63916a().m63915a(smsMfaConfiguration, a);
                }
                if (setUserPoolMfaConfigRequest.getSoftwareTokenMfaConfiguration() != null) {
                    SoftwareTokenMfaConfigType softwareTokenMfaConfiguration = setUserPoolMfaConfigRequest.getSoftwareTokenMfaConfiguration();
                    a.mo61786a("SoftwareTokenMfaConfiguration");
                    SoftwareTokenMfaConfigTypeJsonMarshaller.m63912a().m63911a(softwareTokenMfaConfiguration, a);
                }
                if (setUserPoolMfaConfigRequest.getMfaConfiguration() != null) {
                    String mfaConfiguration = setUserPoolMfaConfigRequest.getMfaConfiguration();
                    a.mo61786a("MfaConfiguration");
                    a.mo61781b(mfaConfiguration);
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
            throw new AmazonClientException("Invalid argument passed to marshall(SetUserPoolMfaConfigRequest)");
        }
    }
}
