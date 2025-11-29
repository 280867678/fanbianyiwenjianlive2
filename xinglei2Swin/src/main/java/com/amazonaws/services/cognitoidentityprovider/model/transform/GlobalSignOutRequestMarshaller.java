package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.GlobalSignOutRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class GlobalSignOutRequestMarshaller implements Marshaller<Request<GlobalSignOutRequest>, GlobalSignOutRequest> {
    public Request<GlobalSignOutRequest> marshall(GlobalSignOutRequest globalSignOutRequest) {
        if (globalSignOutRequest != null) {
            Request<GlobalSignOutRequest> defaultRequest = new DefaultRequest(globalSignOutRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.GlobalSignOut");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (globalSignOutRequest.getAccessToken() != null) {
                    globalSignOutRequest = globalSignOutRequest.getAccessToken();
                    jsonWriter.name("AccessToken");
                    jsonWriter.value(globalSignOutRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                globalSignOutRequest = stringWriter.toString();
                byte[] bytes = globalSignOutRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(globalSignOutRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (GlobalSignOutRequest globalSignOutRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(globalSignOutRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), globalSignOutRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(GlobalSignOutRequest)");
        }
    }
}
