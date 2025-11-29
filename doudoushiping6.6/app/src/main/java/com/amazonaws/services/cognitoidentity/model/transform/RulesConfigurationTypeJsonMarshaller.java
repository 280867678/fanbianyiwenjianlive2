package com.amazonaws.services.cognitoidentity.model.transform;

import com.amazonaws.services.cognitoidentity.model.MappingRule;
import com.amazonaws.services.cognitoidentity.model.RulesConfigurationType;
import com.amazonaws.util.json.AwsJsonWriter;
import java.util.List;

/* loaded from: classes2.dex */
class RulesConfigurationTypeJsonMarshaller {

    /* renamed from: a */
    private static RulesConfigurationTypeJsonMarshaller f7836a;

    RulesConfigurationTypeJsonMarshaller() {
    }

    /* renamed from: a */
    public void m64455a(RulesConfigurationType rulesConfigurationType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (rulesConfigurationType.getRules() != null) {
            List<MappingRule> rules = rulesConfigurationType.getRules();
            awsJsonWriter.mo61786a("Rules");
            awsJsonWriter.mo61790a();
            for (MappingRule mappingRule : rules) {
                if (mappingRule != null) {
                    MappingRuleJsonMarshaller.m64467a().m64466a(mappingRule, awsJsonWriter);
                }
            }
            awsJsonWriter.mo61782b();
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static RulesConfigurationTypeJsonMarshaller m64456a() {
        if (f7836a == null) {
            f7836a = new RulesConfigurationTypeJsonMarshaller();
        }
        return f7836a;
    }
}
