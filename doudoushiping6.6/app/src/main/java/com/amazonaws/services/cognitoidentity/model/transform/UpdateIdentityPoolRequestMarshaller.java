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
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class UpdateIdentityPoolRequestMarshaller implements Marshaller<Request<UpdateIdentityPoolRequest>, UpdateIdentityPoolRequest> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Request<UpdateIdentityPoolRequest> mo62079a(UpdateIdentityPoolRequest updateIdentityPoolRequest) {
        if (updateIdentityPoolRequest != null) {
            DefaultRequest defaultRequest = new DefaultRequest(updateIdentityPoolRequest, "AmazonCognitoIdentity");
            defaultRequest.mo66330a("X-Amz-Target", "AWSCognitoIdentityService.UpdateIdentityPool");
            defaultRequest.mo66334a(HttpMethodName.POST);
            defaultRequest.mo66331a("/");
            try {
                StringWriter stringWriter = new StringWriter();
                AwsJsonWriter a = JsonUtils.m61772a(stringWriter);
                a.mo61780c();
                if (updateIdentityPoolRequest.getIdentityPoolId() != null) {
                    String identityPoolId = updateIdentityPoolRequest.getIdentityPoolId();
                    a.mo61786a("IdentityPoolId");
                    a.mo61781b(identityPoolId);
                }
                if (updateIdentityPoolRequest.getIdentityPoolName() != null) {
                    String identityPoolName = updateIdentityPoolRequest.getIdentityPoolName();
                    a.mo61786a("IdentityPoolName");
                    a.mo61781b(identityPoolName);
                }
                if (updateIdentityPoolRequest.getAllowUnauthenticatedIdentities() != null) {
                    Boolean allowUnauthenticatedIdentities = updateIdentityPoolRequest.getAllowUnauthenticatedIdentities();
                    a.mo61786a("AllowUnauthenticatedIdentities");
                    a.mo61783a(allowUnauthenticatedIdentities.booleanValue());
                }
                if (updateIdentityPoolRequest.getAllowClassicFlow() != null) {
                    Boolean allowClassicFlow = updateIdentityPoolRequest.getAllowClassicFlow();
                    a.mo61786a("AllowClassicFlow");
                    a.mo61783a(allowClassicFlow.booleanValue());
                }
                if (updateIdentityPoolRequest.getSupportedLoginProviders() != null) {
                    Map<String, String> supportedLoginProviders = updateIdentityPoolRequest.getSupportedLoginProviders();
                    a.mo61786a("SupportedLoginProviders");
                    a.mo61780c();
                    for (Map.Entry<String, String> entry : supportedLoginProviders.entrySet()) {
                        String value = entry.getValue();
                        if (value != null) {
                            a.mo61786a(entry.getKey());
                            a.mo61781b(value);
                        }
                    }
                    a.mo61779d();
                }
                if (updateIdentityPoolRequest.getDeveloperProviderName() != null) {
                    String developerProviderName = updateIdentityPoolRequest.getDeveloperProviderName();
                    a.mo61786a("DeveloperProviderName");
                    a.mo61781b(developerProviderName);
                }
                if (updateIdentityPoolRequest.getOpenIdConnectProviderARNs() != null) {
                    List<String> openIdConnectProviderARNs = updateIdentityPoolRequest.getOpenIdConnectProviderARNs();
                    a.mo61786a("OpenIdConnectProviderARNs");
                    a.mo61790a();
                    for (String str : openIdConnectProviderARNs) {
                        if (str != null) {
                            a.mo61781b(str);
                        }
                    }
                    a.mo61782b();
                }
                if (updateIdentityPoolRequest.getCognitoIdentityProviders() != null) {
                    List<CognitoIdentityProvider> cognitoIdentityProviders = updateIdentityPoolRequest.getCognitoIdentityProviders();
                    a.mo61786a("CognitoIdentityProviders");
                    a.mo61790a();
                    for (CognitoIdentityProvider cognitoIdentityProvider : cognitoIdentityProviders) {
                        if (cognitoIdentityProvider != null) {
                            CognitoIdentityProviderJsonMarshaller.m64523a().m64522a(cognitoIdentityProvider, a);
                        }
                    }
                    a.mo61782b();
                }
                if (updateIdentityPoolRequest.getSamlProviderARNs() != null) {
                    List<String> samlProviderARNs = updateIdentityPoolRequest.getSamlProviderARNs();
                    a.mo61786a("SamlProviderARNs");
                    a.mo61790a();
                    for (String str2 : samlProviderARNs) {
                        if (str2 != null) {
                            a.mo61781b(str2);
                        }
                    }
                    a.mo61782b();
                }
                if (updateIdentityPoolRequest.getIdentityPoolTags() != null) {
                    Map<String, String> identityPoolTags = updateIdentityPoolRequest.getIdentityPoolTags();
                    a.mo61786a("IdentityPoolTags");
                    a.mo61780c();
                    for (Map.Entry<String, String> entry2 : identityPoolTags.entrySet()) {
                        String value2 = entry2.getValue();
                        if (value2 != null) {
                            a.mo61786a(entry2.getKey());
                            a.mo61781b(value2);
                        }
                    }
                    a.mo61779d();
                }
                a.mo61779d();
                a.mo61776g();
                String stringWriter2 = stringWriter.toString();
                byte[] bytes = stringWriter2.getBytes(StringUtils.f9201a);
                defaultRequest.mo66332a(new StringInputStream(stringWriter2));
                defaultRequest.mo66330a("Content-Length", Integer.toString(bytes.length));
                if (!defaultRequest.mo66326b().containsKey("Content-Type")) {
                    defaultRequest.mo66330a("Content-Type", "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (Throwable th) {
                throw new AmazonClientException("Unable to marshall request to JSON: " + th.getMessage(), th);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(UpdateIdentityPoolRequest)");
        }
    }
}
