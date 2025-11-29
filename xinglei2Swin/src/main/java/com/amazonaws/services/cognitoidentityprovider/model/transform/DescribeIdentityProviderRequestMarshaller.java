package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.DescribeIdentityProviderRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class DescribeIdentityProviderRequestMarshaller implements Marshaller<Request<DescribeIdentityProviderRequest>, DescribeIdentityProviderRequest> {
    public Request<DescribeIdentityProviderRequest> marshall(DescribeIdentityProviderRequest describeIdentityProviderRequest) {
        if (describeIdentityProviderRequest != null) {
            Request<DescribeIdentityProviderRequest> defaultRequest = new DefaultRequest(describeIdentityProviderRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.DescribeIdentityProvider");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (describeIdentityProviderRequest.getUserPoolId() != null) {
                    String userPoolId = describeIdentityProviderRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(userPoolId);
                }
                if (describeIdentityProviderRequest.getProviderName() != null) {
                    describeIdentityProviderRequest = describeIdentityProviderRequest.getProviderName();
                    jsonWriter.name("ProviderName");
                    jsonWriter.value(describeIdentityProviderRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                describeIdentityProviderRequest = stringWriter.toString();
                byte[] bytes = describeIdentityProviderRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(describeIdentityProviderRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (DescribeIdentityProviderRequest describeIdentityProviderRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(describeIdentityProviderRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), describeIdentityProviderRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(DescribeIdentityProviderRequest)");
        }
    }
}
