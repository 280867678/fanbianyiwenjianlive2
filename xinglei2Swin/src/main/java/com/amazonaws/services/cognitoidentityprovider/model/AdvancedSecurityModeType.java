package com.amazonaws.services.cognitoidentityprovider.model;

import java.util.HashMap;
import java.util.Map;

public enum AdvancedSecurityModeType {
    OFF(r2),
    AUDIT(r4),
    ENFORCED(r6);
    
    private static final Map<String, AdvancedSecurityModeType> enumMap = null;
    private String value;

    static {
        enumMap = new HashMap();
        enumMap.put(r2, OFF);
        enumMap.put(r4, AUDIT);
        enumMap.put(r6, ENFORCED);
    }

    private AdvancedSecurityModeType(String str) {
        this.value = str;
    }

    public String toString() {
        return this.value;
    }

    public static AdvancedSecurityModeType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (enumMap.containsKey(str)) {
            return (AdvancedSecurityModeType) enumMap.get(str);
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Cannot create enum from ");
            stringBuilder.append(str);
            stringBuilder.append(" value!");
            throw new IllegalArgumentException(stringBuilder.toString());
        }
    }
}
