package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.DescribeUserImportJobRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class DescribeUserImportJobRequestMarshaller implements Marshaller<Request<DescribeUserImportJobRequest>, DescribeUserImportJobRequest> {
    public Request<DescribeUserImportJobRequest> marshall(DescribeUserImportJobRequest describeUserImportJobRequest) {
        if (describeUserImportJobRequest != null) {
            Request<DescribeUserImportJobRequest> defaultRequest = new DefaultRequest(describeUserImportJobRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.DescribeUserImportJob");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (describeUserImportJobRequest.getUserPoolId() != null) {
                    String userPoolId = describeUserImportJobRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(userPoolId);
                }
                if (describeUserImportJobRequest.getJobId() != null) {
                    describeUserImportJobRequest = describeUserImportJobRequest.getJobId();
                    jsonWriter.name("JobId");
                    jsonWriter.value(describeUserImportJobRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                describeUserImportJobRequest = stringWriter.toString();
                byte[] bytes = describeUserImportJobRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(describeUserImportJobRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (DescribeUserImportJobRequest describeUserImportJobRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(describeUserImportJobRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), describeUserImportJobRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(DescribeUserImportJobRequest)");
        }
    }
}
