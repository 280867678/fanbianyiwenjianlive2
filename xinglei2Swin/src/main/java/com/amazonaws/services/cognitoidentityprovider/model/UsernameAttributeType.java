package com.amazonaws.services.cognitoidentityprovider.model;

import java.util.HashMap;
import java.util.Map;

public enum UsernameAttributeType {
    Phone_number(r1),
    Email(r3);
    
    private static final Map<String, UsernameAttributeType> enumMap = null;
    private String value;

    static {
        enumMap = new HashMap();
        enumMap.put(r1, Phone_number);
        enumMap.put(r3, Email);
    }

    private UsernameAttributeType(String str) {
        this.value = str;
    }

    public String toString() {
        return this.value;
    }

    public static UsernameAttributeType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (enumMap.containsKey(str)) {
            return (UsernameAttributeType) enumMap.get(str);
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Cannot create enum from ");
            stringBuilder.append(str);
            stringBuilder.append(" value!");
            throw new IllegalArgumentException(stringBuilder.toString());
        }
    }
}
