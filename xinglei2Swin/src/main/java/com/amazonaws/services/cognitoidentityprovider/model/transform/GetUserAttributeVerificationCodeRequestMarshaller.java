package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.GetUserAttributeVerificationCodeRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;
import java.util.Map.Entry;

public class GetUserAttributeVerificationCodeRequestMarshaller implements Marshaller<Request<GetUserAttributeVerificationCodeRequest>, GetUserAttributeVerificationCodeRequest> {
    public Request<GetUserAttributeVerificationCodeRequest> marshall(GetUserAttributeVerificationCodeRequest getUserAttributeVerificationCodeRequest) {
        if (getUserAttributeVerificationCodeRequest != null) {
            Request<GetUserAttributeVerificationCodeRequest> defaultRequest = new DefaultRequest(getUserAttributeVerificationCodeRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.GetUserAttributeVerificationCode");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                String accessToken;
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (getUserAttributeVerificationCodeRequest.getAccessToken() != null) {
                    accessToken = getUserAttributeVerificationCodeRequest.getAccessToken();
                    jsonWriter.name("AccessToken");
                    jsonWriter.value(accessToken);
                }
                if (getUserAttributeVerificationCodeRequest.getAttributeName() != null) {
                    accessToken = getUserAttributeVerificationCodeRequest.getAttributeName();
                    jsonWriter.name("AttributeName");
                    jsonWriter.value(accessToken);
                }
                if (getUserAttributeVerificationCodeRequest.getClientMetadata() != null) {
                    getUserAttributeVerificationCodeRequest = getUserAttributeVerificationCodeRequest.getClientMetadata();
                    jsonWriter.name("ClientMetadata");
                    jsonWriter.beginObject();
                    for (Entry entry : getUserAttributeVerificationCodeRequest.entrySet()) {
                        String str = (String) entry.getValue();
                        if (str != null) {
                            jsonWriter.name((String) entry.getKey());
                            jsonWriter.value(str);
                        }
                    }
                    jsonWriter.endObject();
                }
                jsonWriter.endObject();
                jsonWriter.close();
                getUserAttributeVerificationCodeRequest = stringWriter.toString();
                byte[] bytes = getUserAttributeVerificationCodeRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(getUserAttributeVerificationCodeRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str2 = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str2) == null) {
                    defaultRequest.addHeader(str2, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (GetUserAttributeVerificationCodeRequest getUserAttributeVerificationCodeRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(getUserAttributeVerificationCodeRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), getUserAttributeVerificationCodeRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(GetUserAttributeVerificationCodeRequest)");
        }
    }
}
