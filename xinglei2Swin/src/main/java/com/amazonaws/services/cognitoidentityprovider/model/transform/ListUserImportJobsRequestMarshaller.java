package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.ListUserImportJobsRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class ListUserImportJobsRequestMarshaller implements Marshaller<Request<ListUserImportJobsRequest>, ListUserImportJobsRequest> {
    public Request<ListUserImportJobsRequest> marshall(ListUserImportJobsRequest listUserImportJobsRequest) {
        if (listUserImportJobsRequest != null) {
            Request<ListUserImportJobsRequest> defaultRequest = new DefaultRequest(listUserImportJobsRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.ListUserImportJobs");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (listUserImportJobsRequest.getUserPoolId() != null) {
                    String userPoolId = listUserImportJobsRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(userPoolId);
                }
                if (listUserImportJobsRequest.getMaxResults() != null) {
                    Number maxResults = listUserImportJobsRequest.getMaxResults();
                    jsonWriter.name("MaxResults");
                    jsonWriter.value(maxResults);
                }
                if (listUserImportJobsRequest.getPaginationToken() != null) {
                    listUserImportJobsRequest = listUserImportJobsRequest.getPaginationToken();
                    jsonWriter.name("PaginationToken");
                    jsonWriter.value(listUserImportJobsRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                listUserImportJobsRequest = stringWriter.toString();
                byte[] bytes = listUserImportJobsRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(listUserImportJobsRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (ListUserImportJobsRequest listUserImportJobsRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(listUserImportJobsRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), listUserImportJobsRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(ListUserImportJobsRequest)");
        }
    }
}
