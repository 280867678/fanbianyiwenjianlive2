package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.PasswordPolicyType;
import com.amazonaws.services.cognitoidentityprovider.model.UserPoolPolicyType;
import com.amazonaws.util.json.AwsJsonWriter;

/* loaded from: classes2.dex */
class UserPoolPolicyTypeJsonMarshaller {

    /* renamed from: a */
    private static UserPoolPolicyTypeJsonMarshaller f8113a;

    UserPoolPolicyTypeJsonMarshaller() {
    }

    /* renamed from: a */
    public void m63832a(UserPoolPolicyType userPoolPolicyType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (userPoolPolicyType.getPasswordPolicy() != null) {
            PasswordPolicyType passwordPolicy = userPoolPolicyType.getPasswordPolicy();
            awsJsonWriter.mo61786a("PasswordPolicy");
            PasswordPolicyTypeJsonMarshaller.m63984a().m63983a(passwordPolicy, awsJsonWriter);
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static UserPoolPolicyTypeJsonMarshaller m63833a() {
        if (f8113a == null) {
            f8113a = new UserPoolPolicyTypeJsonMarshaller();
        }
        return f8113a;
    }
}
