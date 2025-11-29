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
import java.io.Writer;

public class VerifySoftwareTokenRequestMarshaller implements Marshaller<Request<VerifySoftwareTokenRequest>, VerifySoftwareTokenRequest> {
    public Request<VerifySoftwareTokenRequest> marshall(VerifySoftwareTokenRequest verifySoftwareTokenRequest) {
        if (verifySoftwareTokenRequest != null) {
            Request<VerifySoftwareTokenRequest> defaultRequest = new DefaultRequest(verifySoftwareTokenRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.VerifySoftwareToken");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                String accessToken;
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (verifySoftwareTokenRequest.getAccessToken() != null) {
                    accessToken = verifySoftwareTokenRequest.getAccessToken();
                    jsonWriter.name("AccessToken");
                    jsonWriter.value(accessToken);
                }
                if (verifySoftwareTokenRequest.getSession() != null) {
                    accessToken = verifySoftwareTokenRequest.getSession();
                    jsonWriter.name("Session");
                    jsonWriter.value(accessToken);
                }
                if (verifySoftwareTokenRequest.getUserCode() != null) {
                    accessToken = verifySoftwareTokenRequest.getUserCode();
                    jsonWriter.name("UserCode");
                    jsonWriter.value(accessToken);
                }
                if (verifySoftwareTokenRequest.getFriendlyDeviceName() != null) {
                    verifySoftwareTokenRequest = verifySoftwareTokenRequest.getFriendlyDeviceName();
                    jsonWriter.name("FriendlyDeviceName");
                    jsonWriter.value(verifySoftwareTokenRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                verifySoftwareTokenRequest = stringWriter.toString();
                byte[] bytes = verifySoftwareTokenRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(verifySoftwareTokenRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (VerifySoftwareTokenRequest verifySoftwareTokenRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(verifySoftwareTokenRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), verifySoftwareTokenRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(VerifySoftwareTokenRequest)");
        }
    }
}
