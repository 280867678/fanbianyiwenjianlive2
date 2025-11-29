package com.amazonaws.services.cognitoidentityprovider.model;

import java.util.HashMap;
import java.util.Map;

public enum RiskLevelType {
    Low("Low"),
    Medium("Medium"),
    High("High");
    
    private static final Map<String, RiskLevelType> enumMap = new HashMap();
    private String value;

    static {
        enumMap.put("Low", Low);
        enumMap.put("Medium", Medium);
        enumMap.put("High", High);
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
            return enumMap.get(str);
        } else {
            throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
        }
    }
}
