package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.CompromisedCredentialsActionsType;
import com.amazonaws.services.cognitoidentityprovider.model.CompromisedCredentialsRiskConfigurationType;
import com.amazonaws.util.json.AwsJsonWriter;
import java.util.List;

/* loaded from: classes2.dex */
class CompromisedCredentialsRiskConfigurationTypeJsonMarshaller {

    /* renamed from: a */
    private static CompromisedCredentialsRiskConfigurationTypeJsonMarshaller f7965a;

    CompromisedCredentialsRiskConfigurationTypeJsonMarshaller() {
    }

    /* renamed from: a */
    public void m64197a(CompromisedCredentialsRiskConfigurationType compromisedCredentialsRiskConfigurationType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (compromisedCredentialsRiskConfigurationType.getEventFilter() != null) {
            List<String> eventFilter = compromisedCredentialsRiskConfigurationType.getEventFilter();
            awsJsonWriter.mo61786a("EventFilter");
            awsJsonWriter.mo61790a();
            for (String str : eventFilter) {
                if (str != null) {
                    awsJsonWriter.mo61781b(str);
                }
            }
            awsJsonWriter.mo61782b();
        }
        if (compromisedCredentialsRiskConfigurationType.getActions() != null) {
            CompromisedCredentialsActionsType actions = compromisedCredentialsRiskConfigurationType.getActions();
            awsJsonWriter.mo61786a("Actions");
            CompromisedCredentialsActionsTypeJsonMarshaller.m64202a().m64201a(actions, awsJsonWriter);
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static CompromisedCredentialsRiskConfigurationTypeJsonMarshaller m64198a() {
        if (f7965a == null) {
            f7965a = new CompromisedCredentialsRiskConfigurationTypeJsonMarshaller();
        }
        return f7965a;
    }
}
