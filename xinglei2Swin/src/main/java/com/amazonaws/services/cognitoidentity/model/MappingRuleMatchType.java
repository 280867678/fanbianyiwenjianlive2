package com.amazonaws.services.cognitoidentity.model;

import java.util.HashMap;
import java.util.Map;

public enum MappingRuleMatchType {
    Equals(r2),
    Contains(r4),
    StartsWith(r6),
    NotEqual(r8);
    
    private static final Map<String, MappingRuleMatchType> enumMap = null;
    private String value;

    static {
        enumMap = new HashMap();
        enumMap.put(r2, Equals);
        enumMap.put(r4, Contains);
        enumMap.put(r6, StartsWith);
        enumMap.put(r8, NotEqual);
    }

    private MappingRuleMatchType(String str) {
        this.value = str;
    }

    public String toString() {
        return this.value;
    }

    public static MappingRuleMatchType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (enumMap.containsKey(str)) {
            return (MappingRuleMatchType) enumMap.get(str);
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Cannot create enum from ");
            stringBuilder.append(str);
            stringBuilder.append(" value!");
            throw new IllegalArgumentException(stringBuilder.toString());
        }
    }
}
