package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.AccountTakeoverActionType;
import com.amazonaws.services.cognitoidentityprovider.model.AccountTakeoverActionsType;
import com.amazonaws.util.json.AwsJsonWriter;

/* loaded from: classes2.dex */
class AccountTakeoverActionsTypeJsonMarshaller {

    /* renamed from: a */
    private static AccountTakeoverActionsTypeJsonMarshaller f7918a;

    AccountTakeoverActionsTypeJsonMarshaller() {
    }

    /* renamed from: a */
    public void m64320a(AccountTakeoverActionsType accountTakeoverActionsType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (accountTakeoverActionsType.getLowAction() != null) {
            AccountTakeoverActionType lowAction = accountTakeoverActionsType.getLowAction();
            awsJsonWriter.mo61786a("LowAction");
            AccountTakeoverActionTypeJsonMarshaller.m64325a().m64324a(lowAction, awsJsonWriter);
        }
        if (accountTakeoverActionsType.getMediumAction() != null) {
            AccountTakeoverActionType mediumAction = accountTakeoverActionsType.getMediumAction();
            awsJsonWriter.mo61786a("MediumAction");
            AccountTakeoverActionTypeJsonMarshaller.m64325a().m64324a(mediumAction, awsJsonWriter);
        }
        if (accountTakeoverActionsType.getHighAction() != null) {
            AccountTakeoverActionType highAction = accountTakeoverActionsType.getHighAction();
            awsJsonWriter.mo61786a("HighAction");
            AccountTakeoverActionTypeJsonMarshaller.m64325a().m64324a(highAction, awsJsonWriter);
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static AccountTakeoverActionsTypeJsonMarshaller m64321a() {
        if (f7918a == null) {
            f7918a = new AccountTakeoverActionsTypeJsonMarshaller();
        }
        return f7918a;
    }
}
