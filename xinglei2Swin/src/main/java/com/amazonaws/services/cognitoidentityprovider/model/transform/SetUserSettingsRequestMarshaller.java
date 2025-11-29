package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.MFAOptionType;
import com.amazonaws.services.cognitoidentityprovider.model.SetUserSettingsRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class SetUserSettingsRequestMarshaller implements Marshaller<Request<SetUserSettingsRequest>, SetUserSettingsRequest> {
    public Request<SetUserSettingsRequest> marshall(SetUserSettingsRequest setUserSettingsRequest) {
        if (setUserSettingsRequest != null) {
            Request<SetUserSettingsRequest> defaultRequest = new DefaultRequest(setUserSettingsRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.SetUserSettings");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (setUserSettingsRequest.getAccessToken() != null) {
                    String accessToken = setUserSettingsRequest.getAccessToken();
                    jsonWriter.name("AccessToken");
                    jsonWriter.value(accessToken);
                }
                if (setUserSettingsRequest.getMFAOptions() != null) {
                    SetUserSettingsRequest<MFAOptionType> mFAOptions = setUserSettingsRequest.getMFAOptions();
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
                setUserSettingsRequest = stringWriter.toString();
                byte[] bytes = setUserSettingsRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(setUserSettingsRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (SetUserSettingsRequest setUserSettingsRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(setUserSettingsRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), setUserSettingsRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(SetUserSettingsRequest)");
        }
    }
}
