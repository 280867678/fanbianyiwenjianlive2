package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.ListUserPoolsRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class ListUserPoolsRequestMarshaller implements Marshaller<Request<ListUserPoolsRequest>, ListUserPoolsRequest> {
    public Request<ListUserPoolsRequest> marshall(ListUserPoolsRequest listUserPoolsRequest) {
        if (listUserPoolsRequest != null) {
            Request<ListUserPoolsRequest> defaultRequest = new DefaultRequest(listUserPoolsRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.ListUserPools");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (listUserPoolsRequest.getNextToken() != null) {
                    String nextToken = listUserPoolsRequest.getNextToken();
                    jsonWriter.name("NextToken");
                    jsonWriter.value(nextToken);
                }
                if (listUserPoolsRequest.getMaxResults() != null) {
                    listUserPoolsRequest = listUserPoolsRequest.getMaxResults();
                    jsonWriter.name("MaxResults");
                    jsonWriter.value(listUserPoolsRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                listUserPoolsRequest = stringWriter.toString();
                byte[] bytes = listUserPoolsRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(listUserPoolsRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (ListUserPoolsRequest listUserPoolsRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(listUserPoolsRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), listUserPoolsRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(ListUserPoolsRequest)");
        }
    }
}
