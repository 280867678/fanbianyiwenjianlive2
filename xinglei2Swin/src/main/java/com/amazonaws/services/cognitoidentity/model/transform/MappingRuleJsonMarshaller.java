package com.amazonaws.services.cognitoidentity.model.transform;

import com.amazonaws.services.cognitoidentity.model.MappingRule;
import com.amazonaws.util.json.AwsJsonWriter;

class MappingRuleJsonMarshaller {
    private static MappingRuleJsonMarshaller instance;

    MappingRuleJsonMarshaller() {
    }

    public void marshall(MappingRule mappingRule, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.beginObject();
        if (mappingRule.getClaim() != null) {
            String claim = mappingRule.getClaim();
            awsJsonWriter.name("Claim");
            awsJsonWriter.value(claim);
        }
        if (mappingRule.getMatchType() != null) {
            claim = mappingRule.getMatchType();
            awsJsonWriter.name("MatchType");
            awsJsonWriter.value(claim);
        }
        if (mappingRule.getValue() != null) {
            claim = mappingRule.getValue();
            awsJsonWriter.name("Value");
            awsJsonWriter.value(claim);
        }
        if (mappingRule.getRoleARN() != null) {
            mappingRule = mappingRule.getRoleARN();
            awsJsonWriter.name("RoleARN");
            awsJsonWriter.value(mappingRule);
        }
        awsJsonWriter.endObject();
    }

    public static MappingRuleJsonMarshaller getInstance() {
        if (instance == null) {
            instance = new MappingRuleJsonMarshaller();
        }
        return instance;
    }
}
