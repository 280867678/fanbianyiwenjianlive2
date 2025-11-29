package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.ListUsersRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;
import java.util.List;

public class ListUsersRequestMarshaller implements Marshaller<Request<ListUsersRequest>, ListUsersRequest> {
    public Request<ListUsersRequest> marshall(ListUsersRequest listUsersRequest) {
        if (listUsersRequest != null) {
            Request<ListUsersRequest> defaultRequest = new DefaultRequest(listUsersRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.ListUsers");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                String userPoolId;
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (listUsersRequest.getUserPoolId() != null) {
                    userPoolId = listUsersRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(userPoolId);
                }
                if (listUsersRequest.getAttributesToGet() != null) {
                    List<String> attributesToGet = listUsersRequest.getAttributesToGet();
                    jsonWriter.name("AttributesToGet");
                    jsonWriter.beginArray();
                    for (String str : attributesToGet) {
                        if (str != null) {
                            jsonWriter.value(str);
                        }
                    }
                    jsonWriter.endArray();
                }
                if (listUsersRequest.getLimit() != null) {
                    Number limit = listUsersRequest.getLimit();
                    jsonWriter.name("Limit");
                    jsonWriter.value(limit);
                }
                if (listUsersRequest.getPaginationToken() != null) {
                    userPoolId = listUsersRequest.getPaginationToken();
                    jsonWriter.name("PaginationToken");
                    jsonWriter.value(userPoolId);
                }
                if (listUsersRequest.getFilter() != null) {
                    listUsersRequest = listUsersRequest.getFilter();
                    jsonWriter.name("Filter");
                    jsonWriter.value(listUsersRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                listUsersRequest = stringWriter.toString();
                byte[] bytes = listUsersRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(listUsersRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str2 = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str2) == null) {
                    defaultRequest.addHeader(str2, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (ListUsersRequest listUsersRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(listUsersRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), listUsersRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(ListUsersRequest)");
        }
    }
}
