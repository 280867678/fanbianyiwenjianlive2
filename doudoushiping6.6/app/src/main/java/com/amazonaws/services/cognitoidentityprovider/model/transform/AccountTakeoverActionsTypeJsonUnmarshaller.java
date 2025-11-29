package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.AccountTakeoverActionsType;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
class AccountTakeoverActionsTypeJsonUnmarshaller implements Unmarshaller<AccountTakeoverActionsType, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static AccountTakeoverActionsTypeJsonUnmarshaller f7919a;

    AccountTakeoverActionsTypeJsonUnmarshaller() {
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public AccountTakeoverActionsType mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        if (!a.mo61799e()) {
            a.mo61794j();
            return null;
        }
        AccountTakeoverActionsType accountTakeoverActionsType = new AccountTakeoverActionsType();
        a.mo61801c();
        while (a.mo61798f()) {
            String g = a.mo61797g();
            if (g.equals("LowAction")) {
                accountTakeoverActionsType.setLowAction(AccountTakeoverActionTypeJsonUnmarshaller.m64323a().mo62018a(jsonUnmarshallerContext));
            } else if (g.equals("MediumAction")) {
                accountTakeoverActionsType.setMediumAction(AccountTakeoverActionTypeJsonUnmarshaller.m64323a().mo62018a(jsonUnmarshallerContext));
            } else if (g.equals("HighAction")) {
                accountTakeoverActionsType.setHighAction(AccountTakeoverActionTypeJsonUnmarshaller.m64323a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return accountTakeoverActionsType;
    }

    /* renamed from: a */
    public static AccountTakeoverActionsTypeJsonUnmarshaller m64319a() {
        if (f7919a == null) {
            f7919a = new AccountTakeoverActionsTypeJsonUnmarshaller();
        }
        return f7919a;
    }
}
