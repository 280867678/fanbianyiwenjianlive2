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
import java.io.Writer;

public class AdminSetUserMFAPreferenceRequestMarshaller implements Marshaller<Request<AdminSetUserMFAPreferenceRequest>, AdminSetUserMFAPreferenceRequest> {
    public Request<AdminSetUserMFAPreferenceRequest> marshall(AdminSetUserMFAPreferenceRequest adminSetUserMFAPreferenceRequest) {
        if (adminSetUserMFAPreferenceRequest != null) {
            Request<AdminSetUserMFAPreferenceRequest> defaultRequest = new DefaultRequest(adminSetUserMFAPreferenceRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.AdminSetUserMFAPreference");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (adminSetUserMFAPreferenceRequest.getSMSMfaSettings() != null) {
                    SMSMfaSettingsType sMSMfaSettings = adminSetUserMFAPreferenceRequest.getSMSMfaSettings();
                    jsonWriter.name("SMSMfaSettings");
                    SMSMfaSettingsTypeJsonMarshaller.getInstance().marshall(sMSMfaSettings, jsonWriter);
                }
                if (adminSetUserMFAPreferenceRequest.getSoftwareTokenMfaSettings() != null) {
                    SoftwareTokenMfaSettingsType softwareTokenMfaSettings = adminSetUserMFAPreferenceRequest.getSoftwareTokenMfaSettings();
                    jsonWriter.name("SoftwareTokenMfaSettings");
                    SoftwareTokenMfaSettingsTypeJsonMarshaller.getInstance().marshall(softwareTokenMfaSettings, jsonWriter);
                }
                if (adminSetUserMFAPreferenceRequest.getUsername() != null) {
                    String username = adminSetUserMFAPreferenceRequest.getUsername();
                    jsonWriter.name("Username");
                    jsonWriter.value(username);
                }
                if (adminSetUserMFAPreferenceRequest.getUserPoolId() != null) {
                    adminSetUserMFAPreferenceRequest = adminSetUserMFAPreferenceRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(adminSetUserMFAPreferenceRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                adminSetUserMFAPreferenceRequest = stringWriter.toString();
                byte[] bytes = adminSetUserMFAPreferenceRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(adminSetUserMFAPreferenceRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (AdminSetUserMFAPreferenceRequest adminSetUserMFAPreferenceRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(adminSetUserMFAPreferenceRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), adminSetUserMFAPreferenceRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(AdminSetUserMFAPreferenceRequest)");
        }
    }
}
