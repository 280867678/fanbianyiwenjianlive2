package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.ChangePasswordRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class ChangePasswordRequestMarshaller implements Marshaller<Request<ChangePasswordRequest>, ChangePasswordRequest> {
    public Request<ChangePasswordRequest> marshall(ChangePasswordRequest changePasswordRequest) {
        if (changePasswordRequest != null) {
            Request<ChangePasswordRequest> defaultRequest = new DefaultRequest(changePasswordRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.ChangePassword");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                String previousPassword;
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (changePasswordRequest.getPreviousPassword() != null) {
                    previousPassword = changePasswordRequest.getPreviousPassword();
                    jsonWriter.name("PreviousPassword");
                    jsonWriter.value(previousPassword);
                }
                if (changePasswordRequest.getProposedPassword() != null) {
                    previousPassword = changePasswordRequest.getProposedPassword();
                    jsonWriter.name("ProposedPassword");
                    jsonWriter.value(previousPassword);
                }
                if (changePasswordRequest.getAccessToken() != null) {
                    changePasswordRequest = changePasswordRequest.getAccessToken();
                    jsonWriter.name("AccessToken");
                    jsonWriter.value(changePasswordRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                changePasswordRequest = stringWriter.toString();
                byte[] bytes = changePasswordRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(changePasswordRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (ChangePasswordRequest changePasswordRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(changePasswordRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), changePasswordRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(ChangePasswordRequest)");
        }
    }
}
