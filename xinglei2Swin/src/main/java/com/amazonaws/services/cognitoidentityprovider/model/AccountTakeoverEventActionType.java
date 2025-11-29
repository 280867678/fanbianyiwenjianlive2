package com.amazonaws.services.cognitoidentityprovider.model;

import java.util.HashMap;
import java.util.Map;

public enum AccountTakeoverEventActionType {
    BLOCK(r2),
    MFA_IF_CONFIGURED(r4),
    MFA_REQUIRED(r6),
    NO_ACTION(r8);
    
    private static final Map<String, AccountTakeoverEventActionType> enumMap = null;
    private String value;

    static {
        enumMap = new HashMap();
        enumMap.put(r2, BLOCK);
        enumMap.put(r4, MFA_IF_CONFIGURED);
        enumMap.put(r6, MFA_REQUIRED);
        enumMap.put(r8, NO_ACTION);
    }

    private AccountTakeoverEventActionType(String str) {
        this.value = str;
    }

    public String toString() {
        return this.value;
    }

    public static AccountTakeoverEventActionType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (enumMap.containsKey(str)) {
            return (AccountTakeoverEventActionType) enumMap.get(str);
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Cannot create enum from ");
            stringBuilder.append(str);
            stringBuilder.append(" value!");
            throw new IllegalArgumentException(stringBuilder.toString());
        }
    }
}
