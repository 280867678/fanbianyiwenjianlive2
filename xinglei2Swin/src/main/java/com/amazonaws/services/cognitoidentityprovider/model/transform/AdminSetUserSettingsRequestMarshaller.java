package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.AdminSetUserSettingsRequest;
import com.amazonaws.services.cognitoidentityprovider.model.MFAOptionType;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class AdminSetUserSettingsRequestMarshaller implements Marshaller<Request<AdminSetUserSettingsRequest>, AdminSetUserSettingsRequest> {
    public Request<AdminSetUserSettingsRequest> marshall(AdminSetUserSettingsRequest adminSetUserSettingsRequest) {
        if (adminSetUserSettingsRequest != null) {
            Request<AdminSetUserSettingsRequest> defaultRequest = new DefaultRequest(adminSetUserSettingsRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.AdminSetUserSettings");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                String userPoolId;
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (adminSetUserSettingsRequest.getUserPoolId() != null) {
                    userPoolId = adminSetUserSettingsRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(userPoolId);
                }
                if (adminSetUserSettingsRequest.getUsername() != null) {
                    userPoolId = adminSetUserSettingsRequest.getUsername();
                    jsonWriter.name("Username");
                    jsonWriter.value(userPoolId);
                }
                if (adminSetUserSettingsRequest.getMFAOptions() != null) {
                    AdminSetUserSettingsRequest<MFAOptionType> mFAOptions = adminSetUserSettingsRequest.getMFAOptions();
                    jsonWriter.name("MFAOptions");
                    jsonWriter.beginArray();
                    for (MFAOptionType mFAOptionType : mFAOptions) {
                        if (mFAOptionType != null) {
                            MFAOptionTypeJsonMarshaller.getInstance().marshall(mFAOptionType, jsonWriter);
                        }
                    }
                    jsonWriter.endArray();
                }
                jsonWriter.endObject();
                jsonWriter.close();
                adminSetUserSettingsRequest = stringWriter.toString();
                byte[] bytes = adminSetUserSettingsRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(adminSetUserSettingsRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (AdminSetUserSettingsRequest adminSetUserSettingsRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(adminSetUserSettingsRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), adminSetUserSettingsRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(AdminSetUserSettingsRequest)");
        }
    }
}
