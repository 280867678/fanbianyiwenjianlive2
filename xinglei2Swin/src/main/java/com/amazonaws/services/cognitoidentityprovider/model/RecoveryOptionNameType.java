package com.amazonaws.services.cognitoidentityprovider.model;

import java.util.HashMap;
import java.util.Map;

public enum RecoveryOptionNameType {
    Verified_email(r1),
    Verified_phone_number(r3),
    Admin_only(r5);
    
    private static final Map<String, RecoveryOptionNameType> enumMap = null;
    private String value;

    static {
        enumMap = new HashMap();
        enumMap.put(r1, Verified_email);
        enumMap.put(r3, Verified_phone_number);
        enumMap.put(r5, Admin_only);
    }

    private RecoveryOptionNameType(String str) {
        this.value = str;
    }

    public String toString() {
        return this.value;
    }

    public static RecoveryOptionNameType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (enumMap.containsKey(str)) {
            return (RecoveryOptionNameType) enumMap.get(str);
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Cannot create enum from ");
            stringBuilder.append(str);
            stringBuilder.append(" value!");
            throw new IllegalArgumentException(stringBuilder.toString());
        }
    }
}
