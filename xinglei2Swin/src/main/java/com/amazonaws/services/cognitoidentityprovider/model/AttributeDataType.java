package com.amazonaws.services.cognitoidentityprovider.model;

import java.util.HashMap;
import java.util.Map;

public enum AttributeDataType {
    String(r2),
    Number(r4),
    DateTime(r6),
    Boolean(r8);
    
    private static final Map<String, AttributeDataType> enumMap = null;
    private String value;

    static {
        enumMap = new HashMap();
        enumMap.put(r2, String);
        enumMap.put(r4, Number);
        enumMap.put(r6, DateTime);
        enumMap.put(r8, Boolean);
    }

    private AttributeDataType(String str) {
        this.value = str;
    }

    public String toString() {
        return this.value;
    }

    public static AttributeDataType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (enumMap.containsKey(str)) {
            return (AttributeDataType) enumMap.get(str);
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Cannot create enum from ");
            stringBuilder.append(str);
            stringBuilder.append(" value!");
            throw new IllegalArgumentException(stringBuilder.toString());
        }
    }
}
