package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.SMSMfaSettingsType;
import com.amazonaws.services.cognitoidentityprovider.model.SetUserMFAPreferenceRequest;
import com.amazonaws.services.cognitoidentityprovider.model.SoftwareTokenMfaSettingsType;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class SetUserMFAPreferenceRequestMarshaller implements Marshaller<Request<SetUserMFAPreferenceRequest>, SetUserMFAPreferenceRequest> {
    public Request<SetUserMFAPreferenceRequest> marshall(SetUserMFAPreferenceRequest setUserMFAPreferenceRequest) {
        if (setUserMFAPreferenceRequest != null) {
            Request<SetUserMFAPreferenceRequest> defaultRequest = new DefaultRequest(setUserMFAPreferenceRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.SetUserMFAPreference");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (setUserMFAPreferenceRequest.getSMSMfaSettings() != null) {
                    SMSMfaSettingsType sMSMfaSettings = setUserMFAPreferenceRequest.getSMSMfaSettings();
                    jsonWriter.name("SMSMfaSettings");
                    SMSMfaSettingsTypeJsonMarshaller.getInstance().marshall(sMSMfaSettings, jsonWriter);
                }
                if (setUserMFAPreferenceRequest.getSoftwareTokenMfaSettings() != null) {
                    SoftwareTokenMfaSettingsType softwareTokenMfaSettings = setUserMFAPreferenceRequest.getSoftwareTokenMfaSettings();
                    jsonWriter.name("SoftwareTokenMfaSettings");
                    SoftwareTokenMfaSettingsTypeJsonMarshaller.getInstance().marshall(softwareTokenMfaSettings, jsonWriter);
                }
                if (setUserMFAPreferenceRequest.getAccessToken() != null) {
                    setUserMFAPreferenceRequest = setUserMFAPreferenceRequest.getAccessToken();
                    jsonWriter.name("AccessToken");
                    jsonWriter.value(setUserMFAPreferenceRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                setUserMFAPreferenceRequest = stringWriter.toString();
                byte[] bytes = setUserMFAPreferenceRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(setUserMFAPreferenceRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (SetUserMFAPreferenceRequest setUserMFAPreferenceRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(setUserMFAPreferenceRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), setUserMFAPreferenceRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(SetUserMFAPreferenceRequest)");
        }
    }
}
