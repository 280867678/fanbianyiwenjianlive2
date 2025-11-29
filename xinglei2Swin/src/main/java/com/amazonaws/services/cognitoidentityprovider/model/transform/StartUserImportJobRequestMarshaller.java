package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.StartUserImportJobRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class StartUserImportJobRequestMarshaller implements Marshaller<Request<StartUserImportJobRequest>, StartUserImportJobRequest> {
    public Request<StartUserImportJobRequest> marshall(StartUserImportJobRequest startUserImportJobRequest) {
        if (startUserImportJobRequest != null) {
            Request<StartUserImportJobRequest> defaultRequest = new DefaultRequest(startUserImportJobRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.StartUserImportJob");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (startUserImportJobRequest.getUserPoolId() != null) {
                    String userPoolId = startUserImportJobRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(userPoolId);
                }
                if (startUserImportJobRequest.getJobId() != null) {
                    startUserImportJobRequest = startUserImportJobRequest.getJobId();
                    jsonWriter.name("JobId");
                    jsonWriter.value(startUserImportJobRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                startUserImportJobRequest = stringWriter.toString();
                byte[] bytes = startUserImportJobRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(startUserImportJobRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (StartUserImportJobRequest startUserImportJobRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(startUserImportJobRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), startUserImportJobRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(StartUserImportJobRequest)");
        }
    }
}
