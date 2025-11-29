package com.amazonaws.services.cognitoidentity.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentity.model.ListIdentitiesRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class ListIdentitiesRequestMarshaller implements Marshaller<Request<ListIdentitiesRequest>, ListIdentitiesRequest> {
    public Request<ListIdentitiesRequest> marshall(ListIdentitiesRequest listIdentitiesRequest) {
        if (listIdentitiesRequest != null) {
            Request<ListIdentitiesRequest> defaultRequest = new DefaultRequest(listIdentitiesRequest, "AmazonCognitoIdentity");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityService.ListIdentities");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                String identityPoolId;
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (listIdentitiesRequest.getIdentityPoolId() != null) {
                    identityPoolId = listIdentitiesRequest.getIdentityPoolId();
                    jsonWriter.name("IdentityPoolId");
                    jsonWriter.value(identityPoolId);
                }
                if (listIdentitiesRequest.getMaxResults() != null) {
                    Number maxResults = listIdentitiesRequest.getMaxResults();
                    jsonWriter.name("MaxResults");
                    jsonWriter.value(maxResults);
                }
                if (listIdentitiesRequest.getNextToken() != null) {
                    identityPoolId = listIdentitiesRequest.getNextToken();
                    jsonWriter.name("NextToken");
                    jsonWriter.value(identityPoolId);
                }
                if (listIdentitiesRequest.getHideDisabled() != null) {
                    listIdentitiesRequest = listIdentitiesRequest.getHideDisabled();
                    jsonWriter.name("HideDisabled");
                    jsonWriter.value(listIdentitiesRequest.booleanValue());
                }
                jsonWriter.endObject();
                jsonWriter.close();
                listIdentitiesRequest = stringWriter.toString();
                byte[] bytes = listIdentitiesRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(listIdentitiesRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (ListIdentitiesRequest listIdentitiesRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(listIdentitiesRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), listIdentitiesRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(ListIdentitiesRequest)");
        }
    }
}
