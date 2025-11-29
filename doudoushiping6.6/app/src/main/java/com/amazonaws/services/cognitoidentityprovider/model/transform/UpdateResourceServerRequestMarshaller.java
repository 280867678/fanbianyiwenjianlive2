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
import java.util.List;

/* loaded from: classes2.dex */
public class UpdateResourceServerRequestMarshaller implements Marshaller<Request<UpdateResourceServerRequest>, UpdateResourceServerRequest> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Request<UpdateResourceServerRequest> mo62079a(UpdateResourceServerRequest updateResourceServerRequest) {
        if (updateResourceServerRequest != null) {
            DefaultRequest defaultRequest = new DefaultRequest(updateResourceServerRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.mo66330a("X-Amz-Target", "AWSCognitoIdentityProviderService.UpdateResourceServer");
            defaultRequest.mo66334a(HttpMethodName.POST);
            defaultRequest.mo66331a("/");
            try {
                StringWriter stringWriter = new StringWriter();
                AwsJsonWriter a = JsonUtils.m61772a(stringWriter);
                a.mo61780c();
                if (updateResourceServerRequest.getUserPoolId() != null) {
                    String userPoolId = updateResourceServerRequest.getUserPoolId();
                    a.mo61786a("UserPoolId");
                    a.mo61781b(userPoolId);
                }
                if (updateResourceServerRequest.getIdentifier() != null) {
                    String identifier = updateResourceServerRequest.getIdentifier();
                    a.mo61786a("Identifier");
                    a.mo61781b(identifier);
                }
                if (updateResourceServerRequest.getName() != null) {
                    String name = updateResourceServerRequest.getName();
                    a.mo61786a("Name");
                    a.mo61781b(name);
                }
                if (updateResourceServerRequest.getScopes() != null) {
                    List<ResourceServerScopeType> scopes = updateResourceServerRequest.getScopes();
                    a.mo61786a("Scopes");
                    a.mo61790a();
                    for (ResourceServerScopeType resourceServerScopeType : scopes) {
                        if (resourceServerScopeType != null) {
                            ResourceServerScopeTypeJsonMarshaller.m63965a().m63964a(resourceServerScopeType, a);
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
            throw new AmazonClientException("Invalid argument passed to marshall(UpdateResourceServerRequest)");
        }
    }
}
