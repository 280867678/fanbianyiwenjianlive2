package com.amazonaws.services.cognitoidentity.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentity.model.MergeDeveloperIdentitiesRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class MergeDeveloperIdentitiesRequestMarshaller implements Marshaller<Request<MergeDeveloperIdentitiesRequest>, MergeDeveloperIdentitiesRequest> {
    public Request<MergeDeveloperIdentitiesRequest> marshall(MergeDeveloperIdentitiesRequest mergeDeveloperIdentitiesRequest) {
        if (mergeDeveloperIdentitiesRequest != null) {
            Request<MergeDeveloperIdentitiesRequest> defaultRequest = new DefaultRequest(mergeDeveloperIdentitiesRequest, "AmazonCognitoIdentity");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityService.MergeDeveloperIdentities");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                String sourceUserIdentifier;
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (mergeDeveloperIdentitiesRequest.getSourceUserIdentifier() != null) {
                    sourceUserIdentifier = mergeDeveloperIdentitiesRequest.getSourceUserIdentifier();
                    jsonWriter.name("SourceUserIdentifier");
                    jsonWriter.value(sourceUserIdentifier);
                }
                if (mergeDeveloperIdentitiesRequest.getDestinationUserIdentifier() != null) {
                    sourceUserIdentifier = mergeDeveloperIdentitiesRequest.getDestinationUserIdentifier();
                    jsonWriter.name("DestinationUserIdentifier");
                    jsonWriter.value(sourceUserIdentifier);
                }
                if (mergeDeveloperIdentitiesRequest.getDeveloperProviderName() != null) {
                    sourceUserIdentifier = mergeDeveloperIdentitiesRequest.getDeveloperProviderName();
                    jsonWriter.name("DeveloperProviderName");
                    jsonWriter.value(sourceUserIdentifier);
                }
                if (mergeDeveloperIdentitiesRequest.getIdentityPoolId() != null) {
                    mergeDeveloperIdentitiesRequest = mergeDeveloperIdentitiesRequest.getIdentityPoolId();
                    jsonWriter.name("IdentityPoolId");
                    jsonWriter.value(mergeDeveloperIdentitiesRequest);
                }
                jsonWriter.endObject();
                jsonWriter.close();
                mergeDeveloperIdentitiesRequest = stringWriter.toString();
                byte[] bytes = mergeDeveloperIdentitiesRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(mergeDeveloperIdentitiesRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (MergeDeveloperIdentitiesRequest mergeDeveloperIdentitiesRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(mergeDeveloperIdentitiesRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), mergeDeveloperIdentitiesRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(MergeDeveloperIdentitiesRequest)");
        }
    }
}
