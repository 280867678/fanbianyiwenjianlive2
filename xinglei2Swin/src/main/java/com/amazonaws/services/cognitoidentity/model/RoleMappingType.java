package com.amazonaws.services.cognitoidentity.model;

import java.util.HashMap;
import java.util.Map;

public enum RoleMappingType {
    Token(r2),
    Rules(r4);
    
    private static final Map<String, RoleMappingType> enumMap = null;
    private String value;

    static {
        enumMap = new HashMap();
        enumMap.put(r2, Token);
        enumMap.put(r4, Rules);
    }

    private RoleMappingType(String str) {
        this.value = str;
    }

    public String toString() {
        return this.value;
    }

    public static RoleMappingType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (enumMap.containsKey(str)) {
            return (RoleMappingType) enumMap.get(str);
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Cannot create enum from ");
            stringBuilder.append(str);
            stringBuilder.append(" value!");
            throw new IllegalArgumentException(stringBuilder.toString());
        }
    }
}
