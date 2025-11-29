package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.CreateUserImportJobRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class CreateUserImportJobRequestMarshaller implements Marshaller<Request<CreateUserImportJobRequest>, CreateUserImportJobRequest> {
    public Request<CreateUserImportJobRequest> marshall(CreateUserImportJobRequest createUserImportJobRequest) {
        if (createUserImportJobRequest != null) {
            Request<CreateUserImportJobRequest> defaultRequest = new DefaultRequest(createUserImportJobRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.CreateUserImportJob");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                String jobName;
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (createUserImportJobRequest.getJobName() != null) {
                    jobName = createUserImportJobRequest.getJobName();
                    jsonWriter.name("JobName");
                    jsonWriter.value(jobName);
                }
                if (createUserImportJobRequest.getUserPoolId() != null) {
                    jobName = createUserImportJobRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(jobName);
                }
                if (createUserImportJobRequest.getCloudWatchLogsRoleArn() != null) {
                    createUserImportJobRequest = createUserImportJobRequest.getCloudWatchLogsRoleArn();
                    jsonWriter.name("CloudWatchLogsRoleArn");
                    jsonWriter.value(createUserImportJobRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                createUserImportJobRequest = stringWriter.toString();
                byte[] bytes = createUserImportJobRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(createUserImportJobRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (CreateUserImportJobRequest createUserImportJobRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(createUserImportJobRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), createUserImportJobRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(CreateUserImportJobRequest)");
        }
    }
}
