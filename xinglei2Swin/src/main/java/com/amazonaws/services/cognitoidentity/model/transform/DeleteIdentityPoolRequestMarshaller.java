package com.amazonaws.services.cognitoidentity.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentity.model.DeleteIdentityPoolRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class DeleteIdentityPoolRequestMarshaller implements Marshaller<Request<DeleteIdentityPoolRequest>, DeleteIdentityPoolRequest> {
    public Request<DeleteIdentityPoolRequest> marshall(DeleteIdentityPoolRequest deleteIdentityPoolRequest) {
        if (deleteIdentityPoolRequest != null) {
            Request<DeleteIdentityPoolRequest> defaultRequest = new DefaultRequest(deleteIdentityPoolRequest, "AmazonCognitoIdentity");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityService.DeleteIdentityPool");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (deleteIdentityPoolRequest.getIdentityPoolId() != null) {
                    deleteIdentityPoolRequest = deleteIdentityPoolRequest.getIdentityPoolId();
                    jsonWriter.name("IdentityPoolId");
                    jsonWriter.value(deleteIdentityPoolRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                deleteIdentityPoolRequest = stringWriter.toString();
                byte[] bytes = deleteIdentityPoolRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(deleteIdentityPoolRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (DeleteIdentityPoolRequest deleteIdentityPoolRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(deleteIdentityPoolRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), deleteIdentityPoolRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(DeleteIdentityPoolRequest)");
        }
    }
}
