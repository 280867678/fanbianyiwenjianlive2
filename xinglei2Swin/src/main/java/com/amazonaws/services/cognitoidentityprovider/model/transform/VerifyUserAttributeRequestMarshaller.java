package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.VerifyUserAttributeRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class VerifyUserAttributeRequestMarshaller implements Marshaller<Request<VerifyUserAttributeRequest>, VerifyUserAttributeRequest> {
    public Request<VerifyUserAttributeRequest> marshall(VerifyUserAttributeRequest verifyUserAttributeRequest) {
        if (verifyUserAttributeRequest != null) {
            Request<VerifyUserAttributeRequest> defaultRequest = new DefaultRequest(verifyUserAttributeRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.VerifyUserAttribute");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                String accessToken;
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (verifyUserAttributeRequest.getAccessToken() != null) {
                    accessToken = verifyUserAttributeRequest.getAccessToken();
                    jsonWriter.name("AccessToken");
                    jsonWriter.value(accessToken);
                }
                if (verifyUserAttributeRequest.getAttributeName() != null) {
                    accessToken = verifyUserAttributeRequest.getAttributeName();
                    jsonWriter.name("AttributeName");
                    jsonWriter.value(accessToken);
                }
                if (verifyUserAttributeRequest.getCode() != null) {
                    verifyUserAttributeRequest = verifyUserAttributeRequest.getCode();
                    jsonWriter.name("Code");
                    jsonWriter.value(verifyUserAttributeRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                verifyUserAttributeRequest = stringWriter.toString();
                byte[] bytes = verifyUserAttributeRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(verifyUserAttributeRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (VerifyUserAttributeRequest verifyUserAttributeRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(verifyUserAttributeRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), verifyUserAttributeRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(VerifyUserAttributeRequest)");
        }
    }
}
