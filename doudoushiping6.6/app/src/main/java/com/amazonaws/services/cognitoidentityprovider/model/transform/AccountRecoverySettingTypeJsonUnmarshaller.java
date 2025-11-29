package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.AccountRecoverySettingType;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.ListUnmarshaller;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
class AccountRecoverySettingTypeJsonUnmarshaller implements Unmarshaller<AccountRecoverySettingType, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static AccountRecoverySettingTypeJsonUnmarshaller f7915a;

    AccountRecoverySettingTypeJsonUnmarshaller() {
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public AccountRecoverySettingType mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        if (!a.mo61799e()) {
            a.mo61794j();
            return null;
        }
        AccountRecoverySettingType accountRecoverySettingType = new AccountRecoverySettingType();
        a.mo61801c();
        while (a.mo61798f()) {
            if (a.mo61797g().equals("RecoveryMechanisms")) {
                accountRecoverySettingType.setRecoveryMechanisms(new ListUnmarshaller(RecoveryOptionTypeJsonUnmarshaller.m63970a()).mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return accountRecoverySettingType;
    }

    /* renamed from: a */
    public static AccountRecoverySettingTypeJsonUnmarshaller m64327a() {
        if (f7915a == null) {
            f7915a = new AccountRecoverySettingTypeJsonUnmarshaller();
        }
        return f7915a;
    }
}
