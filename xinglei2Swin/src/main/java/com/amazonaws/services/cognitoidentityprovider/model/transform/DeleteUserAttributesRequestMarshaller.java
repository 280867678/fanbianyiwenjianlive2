package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.DeleteUserAttributesRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;
import java.util.List;

public class DeleteUserAttributesRequestMarshaller implements Marshaller<Request<DeleteUserAttributesRequest>, DeleteUserAttributesRequest> {
    public Request<DeleteUserAttributesRequest> marshall(DeleteUserAttributesRequest deleteUserAttributesRequest) {
        if (deleteUserAttributesRequest != null) {
            Request<DeleteUserAttributesRequest> defaultRequest = new DefaultRequest(deleteUserAttributesRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.DeleteUserAttributes");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (deleteUserAttributesRequest.getUserAttributeNames() != null) {
                    List<String> userAttributeNames = deleteUserAttributesRequest.getUserAttributeNames();
                    jsonWriter.name("UserAttributeNames");
                    jsonWriter.beginArray();
                    for (String str : userAttributeNames) {
                        if (str != null) {
                            jsonWriter.value(str);
                        }
                    }
                    jsonWriter.endArray();
                }
                if (deleteUserAttributesRequest.getAccessToken() != null) {
                    deleteUserAttributesRequest = deleteUserAttributesRequest.getAccessToken();
                    jsonWriter.name("AccessToken");
                    jsonWriter.value(deleteUserAttributesRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                deleteUserAttributesRequest = stringWriter.toString();
                byte[] bytes = deleteUserAttributesRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(deleteUserAttributesRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str2 = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str2) == null) {
                    defaultRequest.addHeader(str2, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (DeleteUserAttributesRequest deleteUserAttributesRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(deleteUserAttributesRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), deleteUserAttributesRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(DeleteUserAttributesRequest)");
        }
    }
}
