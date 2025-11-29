package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.DescribeRiskConfigurationRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class DescribeRiskConfigurationRequestMarshaller implements Marshaller<Request<DescribeRiskConfigurationRequest>, DescribeRiskConfigurationRequest> {
    public Request<DescribeRiskConfigurationRequest> marshall(DescribeRiskConfigurationRequest describeRiskConfigurationRequest) {
        if (describeRiskConfigurationRequest != null) {
            Request<DescribeRiskConfigurationRequest> defaultRequest = new DefaultRequest(describeRiskConfigurationRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.DescribeRiskConfiguration");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (describeRiskConfigurationRequest.getUserPoolId() != null) {
                    String userPoolId = describeRiskConfigurationRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(userPoolId);
                }
                if (describeRiskConfigurationRequest.getClientId() != null) {
                    describeRiskConfigurationRequest = describeRiskConfigurationRequest.getClientId();
                    jsonWriter.name("ClientId");
                    jsonWriter.value(describeRiskConfigurationRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                describeRiskConfigurationRequest = stringWriter.toString();
                byte[] bytes = describeRiskConfigurationRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(describeRiskConfigurationRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (DescribeRiskConfigurationRequest describeRiskConfigurationRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(describeRiskConfigurationRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), describeRiskConfigurationRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(DescribeRiskConfigurationRequest)");
        }
    }
}
