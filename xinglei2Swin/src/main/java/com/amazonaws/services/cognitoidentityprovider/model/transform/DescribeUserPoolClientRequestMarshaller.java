package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.DescribeUserPoolClientRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class DescribeUserPoolClientRequestMarshaller implements Marshaller<Request<DescribeUserPoolClientRequest>, DescribeUserPoolClientRequest> {
    public Request<DescribeUserPoolClientRequest> marshall(DescribeUserPoolClientRequest describeUserPoolClientRequest) {
        if (describeUserPoolClientRequest != null) {
            Request<DescribeUserPoolClientRequest> defaultRequest = new DefaultRequest(describeUserPoolClientRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.DescribeUserPoolClient");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (describeUserPoolClientRequest.getUserPoolId() != null) {
                    String userPoolId = describeUserPoolClientRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(userPoolId);
                }
                if (describeUserPoolClientRequest.getClientId() != null) {
                    describeUserPoolClientRequest = describeUserPoolClientRequest.getClientId();
                    jsonWriter.name("ClientId");
                    jsonWriter.value(describeUserPoolClientRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                describeUserPoolClientRequest = stringWriter.toString();
                byte[] bytes = describeUserPoolClientRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(describeUserPoolClientRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (DescribeUserPoolClientRequest describeUserPoolClientRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(describeUserPoolClientRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), describeUserPoolClientRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(DescribeUserPoolClientRequest)");
        }
    }
}
