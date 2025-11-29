package com.amazonaws.services.cognitoidentity.model.transform;

import com.amazonaws.services.cognitoidentity.model.RulesConfigurationType;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.ListUnmarshaller;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
class RulesConfigurationTypeJsonUnmarshaller implements Unmarshaller<RulesConfigurationType, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static RulesConfigurationTypeJsonUnmarshaller f7837a;

    RulesConfigurationTypeJsonUnmarshaller() {
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public RulesConfigurationType mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        if (!a.mo61799e()) {
            a.mo61794j();
            return null;
        }
        RulesConfigurationType rulesConfigurationType = new RulesConfigurationType();
        a.mo61801c();
        while (a.mo61798f()) {
            if (a.mo61797g().equals("Rules")) {
                rulesConfigurationType.setRules(new ListUnmarshaller(MappingRuleJsonUnmarshaller.m64465a()).mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return rulesConfigurationType;
    }

    /* renamed from: a */
    public static RulesConfigurationTypeJsonUnmarshaller m64454a() {
        if (f7837a == null) {
            f7837a = new RulesConfigurationTypeJsonUnmarshaller();
        }
        return f7837a;
    }
}
