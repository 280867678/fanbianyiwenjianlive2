package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.CreateIdentityProviderRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;
import java.util.Map;
import java.util.Map.Entry;

public class CreateIdentityProviderRequestMarshaller implements Marshaller<Request<CreateIdentityProviderRequest>, CreateIdentityProviderRequest> {
    public Request<CreateIdentityProviderRequest> marshall(CreateIdentityProviderRequest createIdentityProviderRequest) {
        if (createIdentityProviderRequest != null) {
            Request<CreateIdentityProviderRequest> defaultRequest = new DefaultRequest(createIdentityProviderRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityProviderService.CreateIdentityProvider");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                String userPoolId;
                Map providerDetails;
                String str;
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (createIdentityProviderRequest.getUserPoolId() != null) {
                    userPoolId = createIdentityProviderRequest.getUserPoolId();
                    jsonWriter.name("UserPoolId");
                    jsonWriter.value(userPoolId);
                }
                if (createIdentityProviderRequest.getProviderName() != null) {
                    userPoolId = createIdentityProviderRequest.getProviderName();
                    jsonWriter.name("ProviderName");
                    jsonWriter.value(userPoolId);
                }
                if (createIdentityProviderRequest.getProviderType() != null) {
                    userPoolId = createIdentityProviderRequest.getProviderType();
                    jsonWriter.name("ProviderType");
                    jsonWriter.value(userPoolId);
                }
                if (createIdentityProviderRequest.getProviderDetails() != null) {
                    providerDetails = createIdentityProviderRequest.getProviderDetails();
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
                if (createIdentityProviderRequest.getAttributeMapping() != null) {
                    providerDetails = createIdentityProviderRequest.getAttributeMapping();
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
                if (createIdentityProviderRequest.getIdpIdentifiers() != null) {
                    CreateIdentityProviderRequest<String> idpIdentifiers = createIdentityProviderRequest.getIdpIdentifiers();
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
                createIdentityProviderRequest = stringWriter.toString();
                byte[] bytes = createIdentityProviderRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(createIdentityProviderRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str2 = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str2) == null) {
                    defaultRequest.addHeader(str2, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (CreateIdentityProviderRequest createIdentityProviderRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(createIdentityProviderRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), createIdentityProviderRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(CreateIdentityProviderRequest)");
        }
    }
}
