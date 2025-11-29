package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.DeleteResourceServerRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class DeleteResourceServerRequestMarshaller implements Marshaller<Request<DeleteResourceServerRequest>, DeleteResourceServerRequest> {
    public Request<DeleteResourceServerRequest> marshall(DeleteResourceServerRequest deleteResourceServerRequest) {
        if (deleteResourceServerRequest != null) {
            Request<DeleteResourceServerRequest> defaultRequest = new DefaultRequest(deleteResourceServerRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.DeleteResourceServer");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (deleteResourceServerRequest.getUserPoolId() != null) {
                    String userPoolId = deleteResourceServerRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(userPoolId);
                }
                if (deleteResourceServerRequest.getIdentifier() != null) {
                    deleteResourceServerRequest = deleteResourceServerRequest.getIdentifier();
                    jsonWriter.name("Identifier");
                    jsonWriter.value(deleteResourceServerRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                deleteResourceServerRequest = stringWriter.toString();
                byte[] bytes = deleteResourceServerRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(deleteResourceServerRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (DeleteResourceServerRequest deleteResourceServerRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(deleteResourceServerRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), deleteResourceServerRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(DeleteResourceServerRequest)");
        }
    }
}
