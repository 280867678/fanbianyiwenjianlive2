package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.AdminSetUserMFAPreferenceRequest;
import com.amazonaws.services.cognitoidentityprovider.model.SMSMfaSettingsType;
import com.amazonaws.services.cognitoidentityprovider.model.SoftwareTokenMfaSettingsType;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;

/* loaded from: classes2.dex */
public class AdminSetUserMFAPreferenceRequestMarshaller implements Marshaller<Request<AdminSetUserMFAPreferenceRequest>, AdminSetUserMFAPreferenceRequest> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Request<AdminSetUserMFAPreferenceRequest> mo62079a(AdminSetUserMFAPreferenceRequest adminSetUserMFAPreferenceRequest) {
        if (adminSetUserMFAPreferenceRequest != null) {
            DefaultRequest defaultRequest = new DefaultRequest(adminSetUserMFAPreferenceRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.mo66330a("X-Amz-Target", "AWSCognitoIdentityProviderService.AdminSetUserMFAPreference");
            defaultRequest.mo66334a(HttpMethodName.POST);
            defaultRequest.mo66331a("/");
            try {
                StringWriter stringWriter = new StringWriter();
                AwsJsonWriter a = JsonUtils.m61772a(stringWriter);
                a.mo61780c();
                if (adminSetUserMFAPreferenceRequest.getSMSMfaSettings() != null) {
                    SMSMfaSettingsType sMSMfaSettings = adminSetUserMFAPreferenceRequest.getSMSMfaSettings();
                    a.mo61786a("SMSMfaSettings");
                    SMSMfaSettingsTypeJsonMarshaller.m63946a().m63945a(sMSMfaSettings, a);
                }
                if (adminSetUserMFAPreferenceRequest.getSoftwareTokenMfaSettings() != null) {
                    SoftwareTokenMfaSettingsType softwareTokenMfaSettings = adminSetUserMFAPreferenceRequest.getSoftwareTokenMfaSettings();
                    a.mo61786a("SoftwareTokenMfaSettings");
                    SoftwareTokenMfaSettingsTypeJsonMarshaller.m63908a().m63907a(softwareTokenMfaSettings, a);
                }
                if (adminSetUserMFAPreferenceRequest.getUsername() != null) {
                    String username = adminSetUserMFAPreferenceRequest.getUsername();
                    a.mo61786a("Username");
                    a.mo61781b(username);
                }
                if (adminSetUserMFAPreferenceRequest.getUserPoolId() != null) {
                    String userPoolId = adminSetUserMFAPreferenceRequest.getUserPoolId();
                    a.mo61786a("UserPoolId");
                    a.mo61781b(userPoolId);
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
            throw new AmazonClientException("Invalid argument passed to marshall(AdminSetUserMFAPreferenceRequest)");
        }
    }
}
