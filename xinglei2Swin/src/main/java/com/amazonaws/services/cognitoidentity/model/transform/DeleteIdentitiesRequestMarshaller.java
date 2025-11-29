package com.amazonaws.services.cognitoidentity.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentity.model.DeleteIdentitiesRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class DeleteIdentitiesRequestMarshaller implements Marshaller<Request<DeleteIdentitiesRequest>, DeleteIdentitiesRequest> {
    public Request<DeleteIdentitiesRequest> marshall(DeleteIdentitiesRequest deleteIdentitiesRequest) {
        if (deleteIdentitiesRequest != null) {
            Request<DeleteIdentitiesRequest> defaultRequest = new DefaultRequest(deleteIdentitiesRequest, "AmazonCognitoIdentity");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityService.DeleteIdentities");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (deleteIdentitiesRequest.getIdentityIdsToDelete() != null) {
                    DeleteIdentitiesRequest<String> identityIdsToDelete = deleteIdentitiesRequest.getIdentityIdsToDelete();
                    jsonWriter.name("IdentityIdsToDelete");
                    jsonWriter.beginArray();
                    for (String str : identityIdsToDelete) {
                        if (str != null) {
                            jsonWriter.value(str);
                        }
                    }
                    jsonWriter.endArray();
                }
                jsonWriter.endObject();
                jsonWriter.close();
                deleteIdentitiesRequest = stringWriter.toString();
                byte[] bytes = deleteIdentitiesRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(deleteIdentitiesRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str2 = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str2) == null) {
                    defaultRequest.addHeader(str2, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (DeleteIdentitiesRequest deleteIdentitiesRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(deleteIdentitiesRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), deleteIdentitiesRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(DeleteIdentitiesRequest)");
        }
    }
}
