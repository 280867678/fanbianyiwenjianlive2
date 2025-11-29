package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.DeleteIdentityProviderRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class DeleteIdentityProviderRequestMarshaller implements Marshaller<Request<DeleteIdentityProviderRequest>, DeleteIdentityProviderRequest> {
    public Request<DeleteIdentityProviderRequest> marshall(DeleteIdentityProviderRequest deleteIdentityProviderRequest) {
        if (deleteIdentityProviderRequest != null) {
            Request<DeleteIdentityProviderRequest> defaultRequest = new DefaultRequest(deleteIdentityProviderRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.DeleteIdentityProvider");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (deleteIdentityProviderRequest.getUserPoolId() != null) {
                    String userPoolId = deleteIdentityProviderRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(userPoolId);
                }
                if (deleteIdentityProviderRequest.getProviderName() != null) {
                    deleteIdentityProviderRequest = deleteIdentityProviderRequest.getProviderName();
                    jsonWriter.name("ProviderName");
                    jsonWriter.value(deleteIdentityProviderRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                deleteIdentityProviderRequest = stringWriter.toString();
                byte[] bytes = deleteIdentityProviderRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(deleteIdentityProviderRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (DeleteIdentityProviderRequest deleteIdentityProviderRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(deleteIdentityProviderRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), deleteIdentityProviderRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(DeleteIdentityProviderRequest)");
        }
    }
}
