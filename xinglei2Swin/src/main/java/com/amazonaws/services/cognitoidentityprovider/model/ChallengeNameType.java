package com.amazonaws.services.cognitoidentityprovider.model;

import java.util.HashMap;
import java.util.Map;

public enum ChallengeNameType {
    SMS_MFA(r2),
    SOFTWARE_TOKEN_MFA(r4),
    SELECT_MFA_TYPE(r6),
    MFA_SETUP(r8),
    PASSWORD_VERIFIER(r10),
    CUSTOM_CHALLENGE(r11),
    DEVICE_SRP_AUTH(r12),
    DEVICE_PASSWORD_VERIFIER(r13),
    ADMIN_NO_SRP_AUTH(r14),
    NEW_PASSWORD_REQUIRED(r15);
    
    private static final Map<String, ChallengeNameType> enumMap = null;
    private String value;

    static {
        enumMap = new HashMap();
        enumMap.put(r2, SMS_MFA);
        enumMap.put(r4, SOFTWARE_TOKEN_MFA);
        enumMap.put(r6, SELECT_MFA_TYPE);
        enumMap.put(r8, MFA_SETUP);
        enumMap.put(r10, PASSWORD_VERIFIER);
        enumMap.put(r11, CUSTOM_CHALLENGE);
        enumMap.put(r12, DEVICE_SRP_AUTH);
        enumMap.put(r13, DEVICE_PASSWORD_VERIFIER);
        enumMap.put(r14, ADMIN_NO_SRP_AUTH);
        enumMap.put(r15, NEW_PASSWORD_REQUIRED);
    }

    private ChallengeNameType(String str) {
        this.value = str;
    }

    public String toString() {
        return this.value;
    }

    public static ChallengeNameType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (enumMap.containsKey(str)) {
            return (ChallengeNameType) enumMap.get(str);
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Cannot create enum from ");
            stringBuilder.append(str);
            stringBuilder.append(" value!");
            throw new IllegalArgumentException(stringBuilder.toString());
        }
    }
}
