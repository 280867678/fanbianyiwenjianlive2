package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.DeleteUserPoolRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class DeleteUserPoolRequestMarshaller implements Marshaller<Request<DeleteUserPoolRequest>, DeleteUserPoolRequest> {
    public Request<DeleteUserPoolRequest> marshall(DeleteUserPoolRequest deleteUserPoolRequest) {
        if (deleteUserPoolRequest != null) {
            Request<DeleteUserPoolRequest> defaultRequest = new DefaultRequest(deleteUserPoolRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.DeleteUserPool");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (deleteUserPoolRequest.getUserPoolId() != null) {
                    deleteUserPoolRequest = deleteUserPoolRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(deleteUserPoolRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                deleteUserPoolRequest = stringWriter.toString();
                byte[] bytes = deleteUserPoolRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(deleteUserPoolRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (DeleteUserPoolRequest deleteUserPoolRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(deleteUserPoolRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), deleteUserPoolRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(DeleteUserPoolRequest)");
        }
    }
}
