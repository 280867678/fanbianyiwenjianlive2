package com.amazonaws.services.cognitoidentity.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentity.model.CognitoIdentityProvider;
import com.amazonaws.services.cognitoidentity.model.UpdateIdentityPoolRequest;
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

public class UpdateIdentityPoolRequestMarshaller implements Marshaller<Request<UpdateIdentityPoolRequest>, UpdateIdentityPoolRequest> {
    public Request<UpdateIdentityPoolRequest> marshall(UpdateIdentityPoolRequest updateIdentityPoolRequest) {
        if (updateIdentityPoolRequest != null) {
            Request<UpdateIdentityPoolRequest> defaultRequest = new DefaultRequest(updateIdentityPoolRequest, "AmazonCognitoIdentity");
            defaultRequest.addHeader("X-Amz-Target", "AWSCognitoIdentityService.UpdateIdentityPool");
            defaultRequest.setHttpMethod(HttpMethodName.POST);
            defaultRequest.setResourcePath("/");
            try {
                String identityPoolId;
                Boolean allowUnauthenticatedIdentities;
                List<String> openIdConnectProviderARNs;
                String str;
                Writer stringWriter = new StringWriter();
                AwsJsonWriter jsonWriter = JsonUtils.getJsonWriter(stringWriter);
                jsonWriter.beginObject();
                if (updateIdentityPoolRequest.getIdentityPoolId() != null) {
                    identityPoolId = updateIdentityPoolRequest.getIdentityPoolId();
                    jsonWriter.name("IdentityPoolId");
                    jsonWriter.value(identityPoolId);
                }
                if (updateIdentityPoolRequest.getIdentityPoolName() != null) {
                    identityPoolId = updateIdentityPoolRequest.getIdentityPoolName();
                    jsonWriter.name("IdentityPoolName");
                    jsonWriter.value(identityPoolId);
                }
                if (updateIdentityPoolRequest.getAllowUnauthenticatedIdentities() != null) {
                    allowUnauthenticatedIdentities = updateIdentityPoolRequest.getAllowUnauthenticatedIdentities();
                    jsonWriter.name("AllowUnauthenticatedIdentities");
                    jsonWriter.value(allowUnauthenticatedIdentities.booleanValue());
                }
                if (updateIdentityPoolRequest.getAllowClassicFlow() != null) {
                    allowUnauthenticatedIdentities = updateIdentityPoolRequest.getAllowClassicFlow();
                    jsonWriter.name("AllowClassicFlow");
                    jsonWriter.value(allowUnauthenticatedIdentities.booleanValue());
                }
                if (updateIdentityPoolRequest.getSupportedLoginProviders() != null) {
                    Map supportedLoginProviders = updateIdentityPoolRequest.getSupportedLoginProviders();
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
                if (updateIdentityPoolRequest.getDeveloperProviderName() != null) {
                    identityPoolId = updateIdentityPoolRequest.getDeveloperProviderName();
                    jsonWriter.name("DeveloperProviderName");
                    jsonWriter.value(identityPoolId);
                }
                if (updateIdentityPoolRequest.getOpenIdConnectProviderARNs() != null) {
                    openIdConnectProviderARNs = updateIdentityPoolRequest.getOpenIdConnectProviderARNs();
                    jsonWriter.name("OpenIdConnectProviderARNs");
                    jsonWriter.beginArray();
                    for (String str3 : openIdConnectProviderARNs) {
                        if (str3 != null) {
                            jsonWriter.value(str3);
                        }
                    }
                    jsonWriter.endArray();
                }
                if (updateIdentityPoolRequest.getCognitoIdentityProviders() != null) {
                    List<CognitoIdentityProvider> cognitoIdentityProviders = updateIdentityPoolRequest.getCognitoIdentityProviders();
                    jsonWriter.name("CognitoIdentityProviders");
                    jsonWriter.beginArray();
                    for (CognitoIdentityProvider cognitoIdentityProvider : cognitoIdentityProviders) {
                        if (cognitoIdentityProvider != null) {
                            CognitoIdentityProviderJsonMarshaller.getInstance().marshall(cognitoIdentityProvider, jsonWriter);
                        }
                    }
                    jsonWriter.endArray();
                }
                if (updateIdentityPoolRequest.getSamlProviderARNs() != null) {
                    openIdConnectProviderARNs = updateIdentityPoolRequest.getSamlProviderARNs();
                    jsonWriter.name("SamlProviderARNs");
                    jsonWriter.beginArray();
                    for (String str32 : openIdConnectProviderARNs) {
                        if (str32 != null) {
                            jsonWriter.value(str32);
                        }
                    }
                    jsonWriter.endArray();
                }
                if (updateIdentityPoolRequest.getIdentityPoolTags() != null) {
                    updateIdentityPoolRequest = updateIdentityPoolRequest.getIdentityPoolTags();
                    jsonWriter.name("IdentityPoolTags");
                    jsonWriter.beginObject();
                    for (Entry entry2 : updateIdentityPoolRequest.entrySet()) {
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
                updateIdentityPoolRequest = stringWriter.toString();
                byte[] bytes = updateIdentityPoolRequest.getBytes(StringUtils.UTF8);
                defaultRequest.setContent(new StringInputStream(updateIdentityPoolRequest));
                defaultRequest.addHeader("Content-Length", Integer.toString(bytes.length));
                String str4 = "Content-Type";
                if (defaultRequest.getHeaders().containsKey(str4) == null) {
                    defaultRequest.addHeader(str4, "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (UpdateIdentityPoolRequest updateIdentityPoolRequest2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to marshall request to JSON: ");
                stringBuilder.append(updateIdentityPoolRequest2.getMessage());
                AmazonClientException amazonClientException = new AmazonClientException(stringBuilder.toString(), updateIdentityPoolRequest2);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(UpdateIdentityPoolRequest)");
        }
    }
}
