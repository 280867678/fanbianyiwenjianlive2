package com.amazonaws.services.cognitoidentityprovider.model;

import java.util.HashMap;
import java.util.Map;

public enum RiskLevelType {
    Low(r2),
    Medium(r4),
    High(r6);
    
    private static final Map<String, RiskLevelType> enumMap = null;
    private String value;

    static {
        enumMap = new HashMap();
        enumMap.put(r2, Low);
        enumMap.put(r4, Medium);
        enumMap.put(r6, High);
    }

    private RiskLevelType(String str) {
        this.value = str;
    }

    public String toString() {
        return this.value;
    }

    public static RiskLevelType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (enumMap.containsKey(str)) {
            return (RiskLevelType) enumMap.get(str);
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Cannot create enum from ");
            stringBuilder.append(str);
            stringBuilder.append(" value!");
            throw new IllegalArgumentException(stringBuilder.toString());
        }
    }
}
