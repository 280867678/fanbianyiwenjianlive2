package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.ListUserPoolClientsRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class ListUserPoolClientsRequestMarshaller implements Marshaller<Request<ListUserPoolClientsRequest>, ListUserPoolClientsRequest> {
    public Request<ListUserPoolClientsRequest> marshall(ListUserPoolClientsRequest listUserPoolClientsRequest) {
        if (listUserPoolClientsRequest != null) {
            Request<ListUserPoolClientsRequest> defaultRequest = new DefaultRequest(listUserPoolClientsRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.ListUserPoolClients");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (listUserPoolClientsRequest.getUserPoolId() != null) {
                    String userPoolId = listUserPoolClientsRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(userPoolId);
                }
                if (listUserPoolClientsRequest.getMaxResults() != null) {
                    Number maxResults = listUserPoolClientsRequest.getMaxResults();
                    jsonWriter.name("MaxResults");
                    jsonWriter.value(maxResults);
                }
                if (listUserPoolClientsRequest.getNextToken() != null) {
                    listUserPoolClientsRequest = listUserPoolClientsRequest.getNextToken();
                    jsonWriter.name("NextToken");
                    jsonWriter.value(listUserPoolClientsRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                listUserPoolClientsRequest = stringWriter.toString();
                byte[] bytes = listUserPoolClientsRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(listUserPoolClientsRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (ListUserPoolClientsRequest listUserPoolClientsRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(listUserPoolClientsRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), listUserPoolClientsRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(ListUserPoolClientsRequest)");
        }
    }
}
