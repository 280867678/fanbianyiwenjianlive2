package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.StopUserImportJobRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class StopUserImportJobRequestMarshaller implements Marshaller<Request<StopUserImportJobRequest>, StopUserImportJobRequest> {
    public Request<StopUserImportJobRequest> marshall(StopUserImportJobRequest stopUserImportJobRequest) {
        if (stopUserImportJobRequest != null) {
            Request<StopUserImportJobRequest> defaultRequest = new DefaultRequest(stopUserImportJobRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.StopUserImportJob");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (stopUserImportJobRequest.getUserPoolId() != null) {
                    String userPoolId = stopUserImportJobRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(userPoolId);
                }
                if (stopUserImportJobRequest.getJobId() != null) {
                    stopUserImportJobRequest = stopUserImportJobRequest.getJobId();
                    jsonWriter.name("JobId");
                    jsonWriter.value(stopUserImportJobRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                stopUserImportJobRequest = stringWriter.toString();
                byte[] bytes = stopUserImportJobRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(stopUserImportJobRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (StopUserImportJobRequest stopUserImportJobRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(stopUserImportJobRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), stopUserImportJobRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(StopUserImportJobRequest)");
        }
    }
}
