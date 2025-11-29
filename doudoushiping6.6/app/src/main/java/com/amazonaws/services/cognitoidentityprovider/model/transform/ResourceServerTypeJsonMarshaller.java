package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.ResourceServerScopeType;
import com.amazonaws.services.cognitoidentityprovider.model.ResourceServerType;
import com.amazonaws.util.json.AwsJsonWriter;
import java.util.List;

/* loaded from: classes2.dex */
class ResourceServerTypeJsonMarshaller {

    /* renamed from: a */
    private static ResourceServerTypeJsonMarshaller f8059a;

    ResourceServerTypeJsonMarshaller() {
    }

    /* renamed from: a */
    public void m63960a(ResourceServerType resourceServerType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (resourceServerType.getUserPoolId() != null) {
            String userPoolId = resourceServerType.getUserPoolId();
            awsJsonWriter.mo61786a("UserPoolId");
            awsJsonWriter.mo61781b(userPoolId);
        }
        if (resourceServerType.getIdentifier() != null) {
            String identifier = resourceServerType.getIdentifier();
            awsJsonWriter.mo61786a("Identifier");
            awsJsonWriter.mo61781b(identifier);
        }
        if (resourceServerType.getName() != null) {
            String name = resourceServerType.getName();
            awsJsonWriter.mo61786a("Name");
            awsJsonWriter.mo61781b(name);
        }
        if (resourceServerType.getScopes() != null) {
            List<ResourceServerScopeType> scopes = resourceServerType.getScopes();
            awsJsonWriter.mo61786a("Scopes");
            awsJsonWriter.mo61790a();
            for (ResourceServerScopeType resourceServerScopeType : scopes) {
                if (resourceServerScopeType != null) {
                    ResourceServerScopeTypeJsonMarshaller.m63965a().m63964a(resourceServerScopeType, awsJsonWriter);
                }
            }
            awsJsonWriter.mo61782b();
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static ResourceServerTypeJsonMarshaller m63961a() {
        if (f8059a == null) {
            f8059a = new ResourceServerTypeJsonMarshaller();
        }
        return f8059a;
    }
}
