package com.amazonaws.services.cognitoidentity.model.transform;

import com.amazonaws.services.cognitoidentity.model.RoleMapping;
import com.amazonaws.services.cognitoidentity.model.RulesConfigurationType;
import com.amazonaws.util.json.AwsJsonWriter;

/* loaded from: classes2.dex */
class RoleMappingJsonMarshaller {

    /* renamed from: a */
    private static RoleMappingJsonMarshaller f7834a;

    RoleMappingJsonMarshaller() {
    }

    /* renamed from: a */
    public void m64459a(RoleMapping roleMapping, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (roleMapping.getType() != null) {
            String type = roleMapping.getType();
            awsJsonWriter.mo61786a("Type");
            awsJsonWriter.mo61781b(type);
        }
        if (roleMapping.getAmbiguousRoleResolution() != null) {
            String ambiguousRoleResolution = roleMapping.getAmbiguousRoleResolution();
            awsJsonWriter.mo61786a("AmbiguousRoleResolution");
            awsJsonWriter.mo61781b(ambiguousRoleResolution);
        }
        if (roleMapping.getRulesConfiguration() != null) {
            RulesConfigurationType rulesConfiguration = roleMapping.getRulesConfiguration();
            awsJsonWriter.mo61786a("RulesConfiguration");
            RulesConfigurationTypeJsonMarshaller.m64456a().m64455a(rulesConfiguration, awsJsonWriter);
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static RoleMappingJsonMarshaller m64460a() {
        if (f7834a == null) {
            f7834a = new RoleMappingJsonMarshaller();
        }
        return f7834a;
    }
}
