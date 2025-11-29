package com.amazonaws.services.cognitoidentity.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentity.model.CognitoIdentityProvider;
import com.amazonaws.services.cognitoidentity.model.CreateIdentityPoolRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.io.Writer;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public class CreateIdentityPoolRequestMarshaller implements Marshaller<Request<CreateIdentityPoolRequest>, CreateIdentityPoolRequest> {
    public Request<CreateIdentityPoolRequest> marshall(CreateIdentityPoolRequest createIdentityPoolRequest) {
        if (createIdentityPoolRequest != null) {
            Request<CreateIdentityPoolRequest> defaultRequest = new DefaultRequest(createIdentityPoolRequest, "AmazonCognitoIdentity");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityService.CreateIdentityPool");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                String identityPoolName;
                Boolean allowUnauthenticatedIdentities;
                List<String> openIdConnectProviderARNs;
                String str;
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (createIdentityPoolRequest.getIdentityPoolName() != null) {
                    identityPoolName = createIdentityPoolRequest.getIdentityPoolName();
                    jsonWriter.name("IdentityPoolName");
                    jsonWriter.value(identityPoolName);
                }
                if (createIdentityPoolRequest.getAllowUnauthenticatedIdentities() != null) {
                    allowUnauthenticatedIdentities = createIdentityPoolRequest.getAllowUnauthenticatedIdentities();
                    jsonWriter.name("AllowUnauthenticatedIdentities");
                    jsonWriter.value(allowUnauthenticatedIdentities.booleanValue());
                }
                if (createIdentityPoolRequest.getAllowClassicFlow() != null) {
                    allowUnauthenticatedIdentities = createIdentityPoolRequest.getAllowClassicFlow();
                    jsonWriter.name("AllowClassicFlow");
                    jsonWriter.value(allowUnauthenticatedIdentities.booleanValue());
                }
                if (createIdentityPoolRequest.getSupportedLoginProviders() != null) {
                    Map supportedLoginProviders = createIdentityPoolRequest.getSupportedLoginProviders();
                    jsonWriter.name("SupportedLoginProviders");
                    jsonWriter.beginObject();
                    for (Entry entry : supportedLoginProviders.entrySet()) {
                        String str2 = (String) entry.getValue();
                        if (str2 != null) {
                            jsonWriter.name((String) entry.getKey());
                            jsonWriter.value(str2);
                        }
                    }
                    jsonWriter.endObject();
                }
                if (createIdentityPoolRequest.getDeveloperProviderName() != null) {
                    identityPoolName = createIdentityPoolRequest.getDeveloperProviderName();
                    jsonWriter.name("DeveloperProviderName");
                    jsonWriter.value(identityPoolName);
                }
                if (createIdentityPoolRequest.getOpenIdConnectProviderARNs() != null) {
                    openIdConnectProviderARNs = createIdentityPoolRequest.getOpenIdConnectProviderARNs();
                    jsonWriter.name("OpenIdConnectProviderARNs");
                    jsonWriter.beginArray();
                    for (String str3 : openIdConnectProviderARNs) {
                        if (str3 != null) {
                            jsonWriter.value(str3);
                        }
                    }
                    jsonWriter.endArray();
                }
                if (createIdentityPoolRequest.getCognitoIdentityProviders() != null) {
                    List<CognitoIdentityProvider> cognitoIdentityProviders = createIdentityPoolRequest.getCognitoIdentityProviders();
                    jsonWriter.name("CognitoIdentityProviders");
                    jsonWriter.beginArray();
                    for (CognitoIdentityProvider cognitoIdentityProvider : cognitoIdentityProviders) {
                        if (cognitoIdentityProvider != null) {
                            CognitoIdentityProviderJsonMarshaller.getInstance().marshall(cognitoIdentityProvider, jsonWriter);
                        }
                    }
                    jsonWriter.endArray();
                }
                if (createIdentityPoolRequest.getSamlProviderARNs() != null) {
                    openIdConnectProviderARNs = createIdentityPoolRequest.getSamlProviderARNs();
                    jsonWriter.name("SamlProviderARNs");
                    jsonWriter.beginArray();
                    for (String str32 : openIdConnectProviderARNs) {
                        if (str32 != null) {
                            jsonWriter.value(str32);
                        }
                    }
                    jsonWriter.endArray();
                }
                if (createIdentityPoolRequest.getIdentityPoolTags() != null) {
                    createIdentityPoolRequest = createIdentityPoolRequest.getIdentityPoolTags();
                    jsonWriter.name("IdentityPoolTags");
                    jsonWriter.beginObject();
                    for (Entry entry2 : createIdentityPoolRequest.entrySet()) {
                        str32 = (String) entry2.getValue();
                        if (str32 != null) {
                            jsonWriter.name((String) entry2.getKey());
                            jsonWriter.value(str32);
                        }
                    }
                    jsonWriter.endObject();
                }
                jsonWriter.endObject();
                jsonWriter.close();
                createIdentityPoolRequest = stringWriter.toString();
                byte[] bytes = createIdentityPoolRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(createIdentityPoolRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str4 = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str4) == null) {
                    defaultRequest.addHeader(str4, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (CreateIdentityPoolRequest createIdentityPoolRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(createIdentityPoolRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), createIdentityPoolRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(CreateIdentityPoolRequest)");
        }
    }
}
