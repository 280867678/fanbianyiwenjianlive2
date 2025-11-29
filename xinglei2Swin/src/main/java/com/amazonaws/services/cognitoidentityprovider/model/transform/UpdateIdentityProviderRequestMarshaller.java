package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.UpdateIdentityProviderRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;
import java.util.Map;
import java.util.Map.Entry;

public class UpdateIdentityProviderRequestMarshaller implements Marshaller<Request<UpdateIdentityProviderRequest>, UpdateIdentityProviderRequest> {
    public Request<UpdateIdentityProviderRequest> marshall(UpdateIdentityProviderRequest updateIdentityProviderRequest) {
        if (updateIdentityProviderRequest != null) {
            Request<UpdateIdentityProviderRequest> defaultRequest = new DefaultRequest(updateIdentityProviderRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.UpdateIdentityProvider");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                String userPoolId;
                Map providerDetails;
                String str;
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (updateIdentityProviderRequest.getUserPoolId() != null) {
                    userPoolId = updateIdentityProviderRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(userPoolId);
                }
                if (updateIdentityProviderRequest.getProviderName() != null) {
                    userPoolId = updateIdentityProviderRequest.getProviderName();
                    jsonWriter.name("ProviderName");
                    jsonWriter.value(userPoolId);
                }
                if (updateIdentityProviderRequest.getProviderDetails() != null) {
                    providerDetails = updateIdentityProviderRequest.getProviderDetails();
                    jsonWriter.name("ProviderDetails");
                    jsonWriter.beginObject();
                    for (Entry entry : providerDetails.entrySet()) {
                        str = (String) entry.getValue();
                        if (str != null) {
                            jsonWriter.name((String) entry.getKey());
                            jsonWriter.value(str);
                        }
                    }
                    jsonWriter.endObject();
                }
                if (updateIdentityProviderRequest.getAttributeMapping() != null) {
                    providerDetails = updateIdentityProviderRequest.getAttributeMapping();
                    jsonWriter.name("AttributeMapping");
                    jsonWriter.beginObject();
                    for (Entry entry2 : providerDetails.entrySet()) {
                        str = (String) entry2.getValue();
                        if (str != null) {
                            jsonWriter.name((String) entry2.getKey());
                            jsonWriter.value(str);
                        }
                    }
                    jsonWriter.endObject();
                }
                if (updateIdentityProviderRequest.getIdpIdentifiers() != null) {
                    UpdateIdentityProviderRequest<String> idpIdentifiers = updateIdentityProviderRequest.getIdpIdentifiers();
                    jsonWriter.name("IdpIdentifiers");
                    jsonWriter.beginArray();
                    for (String userPoolId2 : idpIdentifiers) {
                        if (userPoolId2 != null) {
                            jsonWriter.value(userPoolId2);
                        }
                    }
                    jsonWriter.endArray();
                }
                jsonWriter.endObject();
                jsonWriter.close();
                updateIdentityProviderRequest = stringWriter.toString();
                byte[] bytes = updateIdentityProviderRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(updateIdentityProviderRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str2 = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str2) == null) {
                    defaultRequest.addHeader(str2, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (UpdateIdentityProviderRequest updateIdentityProviderRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(updateIdentityProviderRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), updateIdentityProviderRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(UpdateIdentityProviderRequest)");
        }
    }
}
