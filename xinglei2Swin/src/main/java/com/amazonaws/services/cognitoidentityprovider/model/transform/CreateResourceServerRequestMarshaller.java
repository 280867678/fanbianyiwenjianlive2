package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.CreateResourceServerRequest;
import com.amazonaws.services.cognitoidentityprovider.model.ResourceServerScopeType;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class CreateResourceServerRequestMarshaller implements Marshaller<Request<CreateResourceServerRequest>, CreateResourceServerRequest> {
    public Request<CreateResourceServerRequest> marshall(CreateResourceServerRequest createResourceServerRequest) {
        if (createResourceServerRequest != null) {
            Request<CreateResourceServerRequest> defaultRequest = new DefaultRequest(createResourceServerRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.CreateResourceServer");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                String userPoolId;
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (createResourceServerRequest.getUserPoolId() != null) {
                    userPoolId = createResourceServerRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(userPoolId);
                }
                if (createResourceServerRequest.getIdentifier() != null) {
                    userPoolId = createResourceServerRequest.getIdentifier();
                    jsonWriter.name("Identifier");
                    jsonWriter.value(userPoolId);
                }
                if (createResourceServerRequest.getName() != null) {
                    userPoolId = createResourceServerRequest.getName();
                    jsonWriter.name("Name");
                    jsonWriter.value(userPoolId);
                }
                if (createResourceServerRequest.getScopes() != null) {
                    CreateResourceServerRequest<ResourceServerScopeType> scopes = createResourceServerRequest.getScopes();
                    jsonWriter.name("Scopes");
                    jsonWriter.beginArray();
                    for (ResourceServerScopeType resourceServerScopeType : scopes) {
                        if (resourceServerScopeType != null) {
                            ResourceServerScopeTypeJsonMarshaller.getInstance().marshall(resourceServerScopeType, jsonWriter);
                        }
                    }
                    jsonWriter.endArray();
                }
                jsonWriter.endObject();
                jsonWriter.close();
                createResourceServerRequest = stringWriter.toString();
                byte[] bytes = createResourceServerRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(createResourceServerRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (CreateResourceServerRequest createResourceServerRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(createResourceServerRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), createResourceServerRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(CreateResourceServerRequest)");
        }
    }
}
