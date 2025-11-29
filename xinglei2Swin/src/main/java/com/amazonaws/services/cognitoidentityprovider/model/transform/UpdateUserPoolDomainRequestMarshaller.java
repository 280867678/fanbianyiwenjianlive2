package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.UpdateUserPoolDomainRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class UpdateUserPoolDomainRequestMarshaller implements Marshaller<Request<UpdateUserPoolDomainRequest>, UpdateUserPoolDomainRequest> {
    public Request<UpdateUserPoolDomainRequest> marshall(UpdateUserPoolDomainRequest updateUserPoolDomainRequest) {
        if (updateUserPoolDomainRequest != null) {
            Request<UpdateUserPoolDomainRequest> defaultRequest = new DefaultRequest(updateUserPoolDomainRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.UpdateUserPoolDomain");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                String domain;
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (updateUserPoolDomainRequest.getDomain() != null) {
                    domain = updateUserPoolDomainRequest.getDomain();
                    jsonWriter.name("Domain");
                    jsonWriter.value(domain);
                }
                if (updateUserPoolDomainRequest.getUserPoolId() != null) {
                    domain = updateUserPoolDomainRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(domain);
                }
                if (updateUserPoolDomainRequest.getCustomDomainConfig() != null) {
                    updateUserPoolDomainRequest = updateUserPoolDomainRequest.getCustomDomainConfig();
                    jsonWriter.name("CustomDomainConfig");
                    CustomDomainConfigTypeJsonMarshaller.getInstance().marshall(updateUserPoolDomainRequest, jsonWriter);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                updateUserPoolDomainRequest = stringWriter.toString();
                byte[] bytes = updateUserPoolDomainRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(updateUserPoolDomainRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (UpdateUserPoolDomainRequest updateUserPoolDomainRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(updateUserPoolDomainRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), updateUserPoolDomainRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(UpdateUserPoolDomainRequest)");
        }
    }
}
