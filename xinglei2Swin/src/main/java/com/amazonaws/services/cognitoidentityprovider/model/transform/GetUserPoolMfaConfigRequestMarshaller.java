package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.GetUserPoolMfaConfigRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class GetUserPoolMfaConfigRequestMarshaller implements Marshaller<Request<GetUserPoolMfaConfigRequest>, GetUserPoolMfaConfigRequest> {
    public Request<GetUserPoolMfaConfigRequest> marshall(GetUserPoolMfaConfigRequest getUserPoolMfaConfigRequest) {
        if (getUserPoolMfaConfigRequest != null) {
            Request<GetUserPoolMfaConfigRequest> defaultRequest = new DefaultRequest(getUserPoolMfaConfigRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.GetUserPoolMfaConfig");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (getUserPoolMfaConfigRequest.getUserPoolId() != null) {
                    getUserPoolMfaConfigRequest = getUserPoolMfaConfigRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(getUserPoolMfaConfigRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                getUserPoolMfaConfigRequest = stringWriter.toString();
                byte[] bytes = getUserPoolMfaConfigRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(getUserPoolMfaConfigRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (GetUserPoolMfaConfigRequest getUserPoolMfaConfigRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(getUserPoolMfaConfigRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), getUserPoolMfaConfigRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(GetUserPoolMfaConfigRequest)");
        }
    }
}
