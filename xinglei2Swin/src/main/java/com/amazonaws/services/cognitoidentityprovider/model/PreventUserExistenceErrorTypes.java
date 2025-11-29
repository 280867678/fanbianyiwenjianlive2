package com.amazonaws.services.cognitoidentityprovider.model;

import java.util.HashMap;
import java.util.Map;

public enum PreventUserExistenceErrorTypes {
    LEGACY(r2),
    ENABLED(r4);
    
    private static final Map<String, PreventUserExistenceErrorTypes> enumMap = null;
    private String value;

    static {
        enumMap = new HashMap();
        enumMap.put(r2, LEGACY);
        enumMap.put(r4, ENABLED);
    }

    private PreventUserExistenceErrorTypes(String str) {
        this.value = str;
    }

    public String toString() {
        return this.value;
    }

    public static PreventUserExistenceErrorTypes fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (enumMap.containsKey(str)) {
            return (PreventUserExistenceErrorTypes) enumMap.get(str);
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Cannot create enum from ");
            stringBuilder.append(str);
            stringBuilder.append(" value!");
            throw new IllegalArgumentException(stringBuilder.toString());
        }
    }
}
