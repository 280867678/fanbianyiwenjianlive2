package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.DeleteUserPoolDomainRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class DeleteUserPoolDomainRequestMarshaller implements Marshaller<Request<DeleteUserPoolDomainRequest>, DeleteUserPoolDomainRequest> {
    public Request<DeleteUserPoolDomainRequest> marshall(DeleteUserPoolDomainRequest deleteUserPoolDomainRequest) {
        if (deleteUserPoolDomainRequest != null) {
            Request<DeleteUserPoolDomainRequest> defaultRequest = new DefaultRequest(deleteUserPoolDomainRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.DeleteUserPoolDomain");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (deleteUserPoolDomainRequest.getDomain() != null) {
                    String domain = deleteUserPoolDomainRequest.getDomain();
                    jsonWriter.name("Domain");
                    jsonWriter.value(domain);
                }
                if (deleteUserPoolDomainRequest.getUserPoolId() != null) {
                    deleteUserPoolDomainRequest = deleteUserPoolDomainRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(deleteUserPoolDomainRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                deleteUserPoolDomainRequest = stringWriter.toString();
                byte[] bytes = deleteUserPoolDomainRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(deleteUserPoolDomainRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (DeleteUserPoolDomainRequest deleteUserPoolDomainRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(deleteUserPoolDomainRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), deleteUserPoolDomainRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(DeleteUserPoolDomainRequest)");
        }
    }
}
