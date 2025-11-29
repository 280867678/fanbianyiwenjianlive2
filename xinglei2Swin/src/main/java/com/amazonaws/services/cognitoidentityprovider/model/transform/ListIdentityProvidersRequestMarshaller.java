package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.ListIdentityProvidersRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class ListIdentityProvidersRequestMarshaller implements Marshaller<Request<ListIdentityProvidersRequest>, ListIdentityProvidersRequest> {
    public Request<ListIdentityProvidersRequest> marshall(ListIdentityProvidersRequest listIdentityProvidersRequest) {
        if (listIdentityProvidersRequest != null) {
            Request<ListIdentityProvidersRequest> defaultRequest = new DefaultRequest(listIdentityProvidersRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.ListIdentityProviders");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (listIdentityProvidersRequest.getUserPoolId() != null) {
                    String userPoolId = listIdentityProvidersRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(userPoolId);
                }
                if (listIdentityProvidersRequest.getMaxResults() != null) {
                    Number maxResults = listIdentityProvidersRequest.getMaxResults();
                    jsonWriter.name("MaxResults");
                    jsonWriter.value(maxResults);
                }
                if (listIdentityProvidersRequest.getNextToken() != null) {
                    listIdentityProvidersRequest = listIdentityProvidersRequest.getNextToken();
                    jsonWriter.name("NextToken");
                    jsonWriter.value(listIdentityProvidersRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                listIdentityProvidersRequest = stringWriter.toString();
                byte[] bytes = listIdentityProvidersRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(listIdentityProvidersRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (ListIdentityProvidersRequest listIdentityProvidersRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(listIdentityProvidersRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), listIdentityProvidersRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(ListIdentityProvidersRequest)");
        }
    }
}
