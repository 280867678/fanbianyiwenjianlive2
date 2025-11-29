package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.ListResourceServersRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class ListResourceServersRequestMarshaller implements Marshaller<Request<ListResourceServersRequest>, ListResourceServersRequest> {
    public Request<ListResourceServersRequest> marshall(ListResourceServersRequest listResourceServersRequest) {
        if (listResourceServersRequest != null) {
            Request<ListResourceServersRequest> defaultRequest = new DefaultRequest(listResourceServersRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.ListResourceServers");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (listResourceServersRequest.getUserPoolId() != null) {
                    String userPoolId = listResourceServersRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(userPoolId);
                }
                if (listResourceServersRequest.getMaxResults() != null) {
                    Number maxResults = listResourceServersRequest.getMaxResults();
                    jsonWriter.name("MaxResults");
                    jsonWriter.value(maxResults);
                }
                if (listResourceServersRequest.getNextToken() != null) {
                    listResourceServersRequest = listResourceServersRequest.getNextToken();
                    jsonWriter.name("NextToken");
                    jsonWriter.value(listResourceServersRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                listResourceServersRequest = stringWriter.toString();
                byte[] bytes = listResourceServersRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(listResourceServersRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (ListResourceServersRequest listResourceServersRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(listResourceServersRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), listResourceServersRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(ListResourceServersRequest)");
        }
    }
}
