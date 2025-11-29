package com.amazonaws.services.cognitoidentityprovider.model;

import java.util.HashMap;
import java.util.Map;

public enum AliasAttributeType {
    Phone_number(r1),
    Email(r3),
    Preferred_username(r5);
    
    private static final Map<String, AliasAttributeType> enumMap = null;
    private String value;

    static {
        enumMap = new HashMap();
        enumMap.put(r1, Phone_number);
        enumMap.put(r3, Email);
        enumMap.put(r5, Preferred_username);
    }

    private AliasAttributeType(String str) {
        this.value = str;
    }

    public String toString() {
        return this.value;
    }

    public static AliasAttributeType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (enumMap.containsKey(str)) {
            return (AliasAttributeType) enumMap.get(str);
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Cannot create enum from ");
            stringBuilder.append(str);
            stringBuilder.append(" value!");
            throw new IllegalArgumentException(stringBuilder.toString());
        }
    }
}
