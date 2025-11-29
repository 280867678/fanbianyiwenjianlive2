package com.amazonaws.services.cognitoidentityprovider.model;

import java.util.HashMap;
import java.util.Map;

public enum UserPoolMfaType {
    OFF(r2),
    ON(r4),
    OPTIONAL(r6);
    
    private static final Map<String, UserPoolMfaType> enumMap = null;
    private String value;

    static {
        enumMap = new HashMap();
        enumMap.put(r2, OFF);
        enumMap.put(r4, ON);
        enumMap.put(r6, OPTIONAL);
    }

    private UserPoolMfaType(String str) {
        this.value = str;
    }

    public String toString() {
        return this.value;
    }

    public static UserPoolMfaType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (enumMap.containsKey(str)) {
            return (UserPoolMfaType) enumMap.get(str);
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Cannot create enum from ");
            stringBuilder.append(str);
            stringBuilder.append(" value!");
            throw new IllegalArgumentException(stringBuilder.toString());
        }
    }
}
