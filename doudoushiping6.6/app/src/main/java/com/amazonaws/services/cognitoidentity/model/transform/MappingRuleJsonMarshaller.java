package com.amazonaws.services.cognitoidentity.model.transform;

import com.amazonaws.services.cognitoidentity.model.MappingRule;
import com.amazonaws.util.json.AwsJsonWriter;

/* loaded from: classes2.dex */
class MappingRuleJsonMarshaller {

    /* renamed from: a */
    private static MappingRuleJsonMarshaller f7831a;

    MappingRuleJsonMarshaller() {
    }

    /* renamed from: a */
    public void m64466a(MappingRule mappingRule, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (mappingRule.getClaim() != null) {
            String claim = mappingRule.getClaim();
            awsJsonWriter.mo61786a("Claim");
            awsJsonWriter.mo61781b(claim);
        }
        if (mappingRule.getMatchType() != null) {
            String matchType = mappingRule.getMatchType();
            awsJsonWriter.mo61786a("MatchType");
            awsJsonWriter.mo61781b(matchType);
        }
        if (mappingRule.getValue() != null) {
            String value = mappingRule.getValue();
            awsJsonWriter.mo61786a("Value");
            awsJsonWriter.mo61781b(value);
        }
        if (mappingRule.getRoleARN() != null) {
            String roleARN = mappingRule.getRoleARN();
            awsJsonWriter.mo61786a("RoleARN");
            awsJsonWriter.mo61781b(roleARN);
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static MappingRuleJsonMarshaller m64467a() {
        if (f7831a == null) {
            f7831a = new MappingRuleJsonMarshaller();
        }
        return f7831a;
    }
}
