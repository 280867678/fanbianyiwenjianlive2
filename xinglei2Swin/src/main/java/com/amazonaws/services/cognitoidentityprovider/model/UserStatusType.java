package com.amazonaws.services.cognitoidentityprovider.model;

import java.util.HashMap;
import java.util.Map;

public enum UserStatusType {
    UNCONFIRMED(r2),
    CONFIRMED(r4),
    ARCHIVED(r6),
    COMPROMISED(r8),
    RESET_REQUIRED(r10),
    FORCE_CHANGE_PASSWORD(r12);
    
    private static final Map<String, UserStatusType> enumMap = null;
    private String value;

    static {
        enumMap = new HashMap();
        enumMap.put(r2, UNCONFIRMED);
        enumMap.put(r4, CONFIRMED);
        enumMap.put(r6, ARCHIVED);
        enumMap.put(r8, COMPROMISED);
        enumMap.put(r10, RESET_REQUIRED);
        enumMap.put(r12, FORCE_CHANGE_PASSWORD);
    }

    private UserStatusType(String str) {
        this.value = str;
    }

    public String toString() {
        return this.value;
    }

    public static UserStatusType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (enumMap.containsKey(str)) {
            return (UserStatusType) enumMap.get(str);
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Cannot create enum from ");
            stringBuilder.append(str);
            stringBuilder.append(" value!");
            throw new IllegalArgumentException(stringBuilder.toString());
        }
    }
}
