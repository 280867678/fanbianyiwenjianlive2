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
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class UpdateIdentityProviderRequestMarshaller implements Marshaller<Request<UpdateIdentityProviderRequest>, UpdateIdentityProviderRequest> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Request<UpdateIdentityProviderRequest> mo62079a(UpdateIdentityProviderRequest updateIdentityProviderRequest) {
        if (updateIdentityProviderRequest != null) {
            DefaultRequest defaultRequest = new DefaultRequest(updateIdentityProviderRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.mo66330a("X-Amz-Target", "AWSCognitoIdentityProviderService.UpdateIdentityProvider");
            defaultRequest.mo66334a(HttpMethodName.POST);
            defaultRequest.mo66331a("/");
            try {
                StringWriter stringWriter = new StringWriter();
                AwsJsonWriter a = JsonUtils.m61772a(stringWriter);
                a.mo61780c();
                if (updateIdentityProviderRequest.getUserPoolId() != null) {
                    String userPoolId = updateIdentityProviderRequest.getUserPoolId();
                    a.mo61786a("UserPoolId");
                    a.mo61781b(userPoolId);
                }
                if (updateIdentityProviderRequest.getProviderName() != null) {
                    String providerName = updateIdentityProviderRequest.getProviderName();
                    a.mo61786a("ProviderName");
                    a.mo61781b(providerName);
                }
                if (updateIdentityProviderRequest.getProviderDetails() != null) {
                    Map<String, String> providerDetails = updateIdentityProviderRequest.getProviderDetails();
                    a.mo61786a("ProviderDetails");
                    a.mo61780c();
                    for (Map.Entry<String, String> entry : providerDetails.entrySet()) {
                        String value = entry.getValue();
                        if (value != null) {
                            a.mo61786a(entry.getKey());
                            a.mo61781b(value);
                        }
                    }
                    a.mo61779d();
                }
                if (updateIdentityProviderRequest.getAttributeMapping() != null) {
                    Map<String, String> attributeMapping = updateIdentityProviderRequest.getAttributeMapping();
                    a.mo61786a("AttributeMapping");
                    a.mo61780c();
                    for (Map.Entry<String, String> entry2 : attributeMapping.entrySet()) {
                        String value2 = entry2.getValue();
                        if (value2 != null) {
                            a.mo61786a(entry2.getKey());
                            a.mo61781b(value2);
                        }
                    }
                    a.mo61779d();
                }
                if (updateIdentityProviderRequest.getIdpIdentifiers() != null) {
                    List<String> idpIdentifiers = updateIdentityProviderRequest.getIdpIdentifiers();
                    a.mo61786a("IdpIdentifiers");
                    a.mo61790a();
                    for (String str : idpIdentifiers) {
                        if (str != null) {
                            a.mo61781b(str);
                        }
                    }
                    a.mo61782b();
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
            throw new AmazonClientException("Invalid argument passed to marshall(UpdateIdentityProviderRequest)");
        }
    }
}
