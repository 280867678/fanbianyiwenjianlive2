package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.DescribeResourceServerRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class DescribeResourceServerRequestMarshaller implements Marshaller<Request<DescribeResourceServerRequest>, DescribeResourceServerRequest> {
    public Request<DescribeResourceServerRequest> marshall(DescribeResourceServerRequest describeResourceServerRequest) {
        if (describeResourceServerRequest != null) {
            Request<DescribeResourceServerRequest> defaultRequest = new DefaultRequest(describeResourceServerRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.DescribeResourceServer");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (describeResourceServerRequest.getUserPoolId() != null) {
                    String userPoolId = describeResourceServerRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(userPoolId);
                }
                if (describeResourceServerRequest.getIdentifier() != null) {
                    describeResourceServerRequest = describeResourceServerRequest.getIdentifier();
                    jsonWriter.name("Identifier");
                    jsonWriter.value(describeResourceServerRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                describeResourceServerRequest = stringWriter.toString();
                byte[] bytes = describeResourceServerRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(describeResourceServerRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (DescribeResourceServerRequest describeResourceServerRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(describeResourceServerRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), describeResourceServerRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(DescribeResourceServerRequest)");
        }
    }
}
