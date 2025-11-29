package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.CreateUserPoolDomainRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class CreateUserPoolDomainRequestMarshaller implements Marshaller<Request<CreateUserPoolDomainRequest>, CreateUserPoolDomainRequest> {
    public Request<CreateUserPoolDomainRequest> marshall(CreateUserPoolDomainRequest createUserPoolDomainRequest) {
        if (createUserPoolDomainRequest != null) {
            Request<CreateUserPoolDomainRequest> defaultRequest = new DefaultRequest(createUserPoolDomainRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.CreateUserPoolDomain");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                String domain;
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (createUserPoolDomainRequest.getDomain() != null) {
                    domain = createUserPoolDomainRequest.getDomain();
                    jsonWriter.name("Domain");
                    jsonWriter.value(domain);
                }
                if (createUserPoolDomainRequest.getUserPoolId() != null) {
                    domain = createUserPoolDomainRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(domain);
                }
                if (createUserPoolDomainRequest.getCustomDomainConfig() != null) {
                    createUserPoolDomainRequest = createUserPoolDomainRequest.getCustomDomainConfig();
                    jsonWriter.name("CustomDomainConfig");
                    CustomDomainConfigTypeJsonMarshaller.getInstance().marshall(createUserPoolDomainRequest, jsonWriter);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                createUserPoolDomainRequest = stringWriter.toString();
                byte[] bytes = createUserPoolDomainRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(createUserPoolDomainRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (CreateUserPoolDomainRequest createUserPoolDomainRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(createUserPoolDomainRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), createUserPoolDomainRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(CreateUserPoolDomainRequest)");
        }
    }
}
