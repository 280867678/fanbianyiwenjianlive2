package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.DeleteUserPoolClientRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class DeleteUserPoolClientRequestMarshaller implements Marshaller<Request<DeleteUserPoolClientRequest>, DeleteUserPoolClientRequest> {
    public Request<DeleteUserPoolClientRequest> marshall(DeleteUserPoolClientRequest deleteUserPoolClientRequest) {
        if (deleteUserPoolClientRequest != null) {
            Request<DeleteUserPoolClientRequest> defaultRequest = new DefaultRequest(deleteUserPoolClientRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.DeleteUserPoolClient");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (deleteUserPoolClientRequest.getUserPoolId() != null) {
                    String userPoolId = deleteUserPoolClientRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(userPoolId);
                }
                if (deleteUserPoolClientRequest.getClientId() != null) {
                    deleteUserPoolClientRequest = deleteUserPoolClientRequest.getClientId();
                    jsonWriter.name("ClientId");
                    jsonWriter.value(deleteUserPoolClientRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                deleteUserPoolClientRequest = stringWriter.toString();
                byte[] bytes = deleteUserPoolClientRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(deleteUserPoolClientRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (DeleteUserPoolClientRequest deleteUserPoolClientRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(deleteUserPoolClientRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), deleteUserPoolClientRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(DeleteUserPoolClientRequest)");
        }
    }
}
