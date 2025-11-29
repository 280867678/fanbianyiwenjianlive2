package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.ResourceServerScopeType;
import com.amazonaws.services.cognitoidentityprovider.model.UpdateResourceServerRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;

public class UpdateResourceServerRequestMarshaller implements Marshaller<Request<UpdateResourceServerRequest>, UpdateResourceServerRequest> {
    public Request<UpdateResourceServerRequest> marshall(UpdateResourceServerRequest updateResourceServerRequest) {
        if (updateResourceServerRequest != null) {
            Request<UpdateResourceServerRequest> defaultRequest = new DefaultRequest(updateResourceServerRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.UpdateResourceServer");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                String userPoolId;
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (updateResourceServerRequest.getUserPoolId() != null) {
                    userPoolId = updateResourceServerRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(userPoolId);
                }
                if (updateResourceServerRequest.getIdentifier() != null) {
                    userPoolId = updateResourceServerRequest.getIdentifier();
                    jsonWriter.name("Identifier");
                    jsonWriter.value(userPoolId);
                }
                if (updateResourceServerRequest.getName() != null) {
                    userPoolId = updateResourceServerRequest.getName();
                    jsonWriter.name("Name");
                    jsonWriter.value(userPoolId);
                }
                if (updateResourceServerRequest.getScopes() != null) {
                    UpdateResourceServerRequest<ResourceServerScopeType> scopes = updateResourceServerRequest.getScopes();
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
                updateResourceServerRequest = stringWriter.toString();
                byte[] bytes = updateResourceServerRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(updateResourceServerRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str) == null) {
                    defaultRequest.addHeader(str, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (UpdateResourceServerRequest updateResourceServerRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(updateResourceServerRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), updateResourceServerRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(UpdateResourceServerRequest)");
        }
    }
}
