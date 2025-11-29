package com.amazonaws.services.cognitoidentityprovider.model;

import java.util.HashMap;
import java.util.Map;

public enum EventFilterType {
    SIGN_IN(r2),
    PASSWORD_CHANGE(r4),
    SIGN_UP(r6);
    
    private static final Map<String, EventFilterType> enumMap = null;
    private String value;

    static {
        enumMap = new HashMap();
        enumMap.put(r2, SIGN_IN);
        enumMap.put(r4, PASSWORD_CHANGE);
        enumMap.put(r6, SIGN_UP);
    }

    private EventFilterType(String str) {
        this.value = str;
    }

    public String toString() {
        return this.value;
    }

    public static EventFilterType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (enumMap.containsKey(str)) {
            return (EventFilterType) enumMap.get(str);
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Cannot create enum from ");
            stringBuilder.append(str);
            stringBuilder.append(" value!");
            throw new IllegalArgumentException(stringBuilder.toString());
        }
    }
}
