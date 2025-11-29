package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.AccountTakeoverActionType;
import com.amazonaws.util.json.AwsJsonWriter;

/* loaded from: classes2.dex */
class AccountTakeoverActionTypeJsonMarshaller {

    /* renamed from: a */
    private static AccountTakeoverActionTypeJsonMarshaller f7916a;

    AccountTakeoverActionTypeJsonMarshaller() {
    }

    /* renamed from: a */
    public void m64324a(AccountTakeoverActionType accountTakeoverActionType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (accountTakeoverActionType.getNotify() != null) {
            Boolean notify = accountTakeoverActionType.getNotify();
            awsJsonWriter.mo61786a("Notify");
            awsJsonWriter.mo61783a(notify.booleanValue());
        }
        if (accountTakeoverActionType.getEventAction() != null) {
            String eventAction = accountTakeoverActionType.getEventAction();
            awsJsonWriter.mo61786a("EventAction");
            awsJsonWriter.mo61781b(eventAction);
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static AccountTakeoverActionTypeJsonMarshaller m64325a() {
        if (f7916a == null) {
            f7916a = new AccountTakeoverActionTypeJsonMarshaller();
        }
        return f7916a;
    }
}
