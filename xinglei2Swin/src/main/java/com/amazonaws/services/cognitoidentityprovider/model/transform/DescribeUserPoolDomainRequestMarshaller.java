package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.DescribeUserPoolDomainRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class DescribeUserPoolDomainRequestMarshaller implements Marshaller<Request<DescribeUserPoolDomainRequest>, DescribeUserPoolDomainRequest> {
    public Request<DescribeUserPoolDomainRequest> marshall(DescribeUserPoolDomainRequest describeUserPoolDomainRequest) {
        if (describeUserPoolDomainRequest != null) {
            Request<DescribeUserPoolDomainRequest> defaultRequest = new DefaultRequest(describeUserPoolDomainRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.DescribeUserPoolDomain");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (describeUserPoolDomainRequest.getDomain() != null) {
                    describeUserPoolDomainRequest = describeUserPoolDomainRequest.getDomain();
                    jsonWriter.name("Domain");
                    jsonWriter.value(describeUserPoolDomainRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                describeUserPoolDomainRequest = stringWriter.toString();
                byte[] bytes = describeUserPoolDomainRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(describeUserPoolDomainRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (DescribeUserPoolDomainRequest describeUserPoolDomainRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(describeUserPoolDomainRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), describeUserPoolDomainRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(DescribeUserPoolDomainRequest)");
        }
    }
}
