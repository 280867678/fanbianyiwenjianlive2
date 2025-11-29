package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.GetUserRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class GetUserRequestMarshaller implements Marshaller<Request<GetUserRequest>, GetUserRequest> {
    public Request<GetUserRequest> marshall(GetUserRequest getUserRequest) {
        if (getUserRequest != null) {
            Request<GetUserRequest> defaultRequest = new DefaultRequest(getUserRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.GetUser");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (getUserRequest.getAccessToken() != null) {
                    getUserRequest = getUserRequest.getAccessToken();
                    jsonWriter.name("AccessToken");
                    jsonWriter.value(getUserRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                getUserRequest = stringWriter.toString();
                byte[] bytes = getUserRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(getUserRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (GetUserRequest getUserRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(getUserRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), getUserRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(GetUserRequest)");
        }
    }
}
