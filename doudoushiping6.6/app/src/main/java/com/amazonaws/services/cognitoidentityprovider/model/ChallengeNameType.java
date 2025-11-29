package com.amazonaws.services.cognitoidentityprovider.model;

import com.amazonaws.mobileconnectors.cognitoidentityprovider.util.CognitoServiceConstants;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public enum ChallengeNameType {
    SMS_MFA("SMS_MFA"),
    SOFTWARE_TOKEN_MFA(CognitoServiceConstants.f7337h),
    SELECT_MFA_TYPE(CognitoServiceConstants.f7335f),
    MFA_SETUP(CognitoServiceConstants.f7334e),
    PASSWORD_VERIFIER(CognitoServiceConstants.f7338i),
    CUSTOM_CHALLENGE(CognitoServiceConstants.f7339j),
    DEVICE_SRP_AUTH(CognitoServiceConstants.f7340k),
    DEVICE_PASSWORD_VERIFIER(CognitoServiceConstants.f7341l),
    ADMIN_NO_SRP_AUTH("ADMIN_NO_SRP_AUTH"),
    NEW_PASSWORD_REQUIRED(CognitoServiceConstants.f7342m);
    

    /* renamed from: a */
    private static final Map<String, ChallengeNameType> f7857a = new HashMap();
    private String value;

    static {
        f7857a.put("SMS_MFA", SMS_MFA);
        f7857a.put(CognitoServiceConstants.f7337h, SOFTWARE_TOKEN_MFA);
        f7857a.put(CognitoServiceConstants.f7335f, SELECT_MFA_TYPE);
        f7857a.put(CognitoServiceConstants.f7334e, MFA_SETUP);
        f7857a.put(CognitoServiceConstants.f7338i, PASSWORD_VERIFIER);
        f7857a.put(CognitoServiceConstants.f7339j, CUSTOM_CHALLENGE);
        f7857a.put(CognitoServiceConstants.f7340k, DEVICE_SRP_AUTH);
        f7857a.put(CognitoServiceConstants.f7341l, DEVICE_PASSWORD_VERIFIER);
        f7857a.put("ADMIN_NO_SRP_AUTH", ADMIN_NO_SRP_AUTH);
        f7857a.put(CognitoServiceConstants.f7342m, NEW_PASSWORD_REQUIRED);
    }

    ChallengeNameType(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }

    public static ChallengeNameType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (f7857a.containsKey(str)) {
            return f7857a.get(str);
        } else {
            throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
        }
    }
}
