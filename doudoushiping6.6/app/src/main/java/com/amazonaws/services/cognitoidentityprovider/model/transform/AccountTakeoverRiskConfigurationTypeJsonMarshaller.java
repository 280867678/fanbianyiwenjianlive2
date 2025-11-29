package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.AccountTakeoverActionsType;
import com.amazonaws.services.cognitoidentityprovider.model.AccountTakeoverRiskConfigurationType;
import com.amazonaws.services.cognitoidentityprovider.model.NotifyConfigurationType;
import com.amazonaws.util.json.AwsJsonWriter;

/* loaded from: classes2.dex */
class AccountTakeoverRiskConfigurationTypeJsonMarshaller {

    /* renamed from: a */
    private static AccountTakeoverRiskConfigurationTypeJsonMarshaller f7920a;

    AccountTakeoverRiskConfigurationTypeJsonMarshaller() {
    }

    /* renamed from: a */
    public void m64316a(AccountTakeoverRiskConfigurationType accountTakeoverRiskConfigurationType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (accountTakeoverRiskConfigurationType.getNotifyConfiguration() != null) {
            NotifyConfigurationType notifyConfiguration = accountTakeoverRiskConfigurationType.getNotifyConfiguration();
            awsJsonWriter.mo61786a("NotifyConfiguration");
            NotifyConfigurationTypeJsonMarshaller.m63996a().m63995a(notifyConfiguration, awsJsonWriter);
        }
        if (accountTakeoverRiskConfigurationType.getActions() != null) {
            AccountTakeoverActionsType actions = accountTakeoverRiskConfigurationType.getActions();
            awsJsonWriter.mo61786a("Actions");
            AccountTakeoverActionsTypeJsonMarshaller.m64321a().m64320a(actions, awsJsonWriter);
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static AccountTakeoverRiskConfigurationTypeJsonMarshaller m64317a() {
        if (f7920a == null) {
            f7920a = new AccountTakeoverRiskConfigurationTypeJsonMarshaller();
        }
        return f7920a;
    }
}
