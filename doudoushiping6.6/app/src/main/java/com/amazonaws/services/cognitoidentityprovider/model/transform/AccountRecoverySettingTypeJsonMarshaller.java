package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.AccountRecoverySettingType;
import com.amazonaws.services.cognitoidentityprovider.model.RecoveryOptionType;
import com.amazonaws.util.json.AwsJsonWriter;
import java.util.List;

/* loaded from: classes2.dex */
class AccountRecoverySettingTypeJsonMarshaller {

    /* renamed from: a */
    private static AccountRecoverySettingTypeJsonMarshaller f7914a;

    AccountRecoverySettingTypeJsonMarshaller() {
    }

    /* renamed from: a */
    public void m64328a(AccountRecoverySettingType accountRecoverySettingType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (accountRecoverySettingType.getRecoveryMechanisms() != null) {
            List<RecoveryOptionType> recoveryMechanisms = accountRecoverySettingType.getRecoveryMechanisms();
            awsJsonWriter.mo61786a("RecoveryMechanisms");
            awsJsonWriter.mo61790a();
            for (RecoveryOptionType recoveryOptionType : recoveryMechanisms) {
                if (recoveryOptionType != null) {
                    RecoveryOptionTypeJsonMarshaller.m63972a().m63971a(recoveryOptionType, awsJsonWriter);
                }
            }
            awsJsonWriter.mo61782b();
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static AccountRecoverySettingTypeJsonMarshaller m64329a() {
        if (f7914a == null) {
            f7914a = new AccountRecoverySettingTypeJsonMarshaller();
        }
        return f7914a;
    }
}
