package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.ResourceServerScopeType;
import com.amazonaws.util.json.AwsJsonWriter;

/* loaded from: classes2.dex */
class ResourceServerScopeTypeJsonMarshaller {

    /* renamed from: a */
    private static ResourceServerScopeTypeJsonMarshaller f8057a;

    ResourceServerScopeTypeJsonMarshaller() {
    }

    /* renamed from: a */
    public void m63964a(ResourceServerScopeType resourceServerScopeType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (resourceServerScopeType.getScopeName() != null) {
            String scopeName = resourceServerScopeType.getScopeName();
            awsJsonWriter.mo61786a("ScopeName");
            awsJsonWriter.mo61781b(scopeName);
        }
        if (resourceServerScopeType.getScopeDescription() != null) {
            String scopeDescription = resourceServerScopeType.getScopeDescription();
            awsJsonWriter.mo61786a("ScopeDescription");
            awsJsonWriter.mo61781b(scopeDescription);
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static ResourceServerScopeTypeJsonMarshaller m63965a() {
        if (f8057a == null) {
            f8057a = new ResourceServerScopeTypeJsonMarshaller();
        }
        return f8057a;
    }
}
