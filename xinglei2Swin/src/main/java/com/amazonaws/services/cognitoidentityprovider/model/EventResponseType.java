package com.amazonaws.services.cognitoidentityprovider.model;

import java.util.HashMap;
import java.util.Map;

public enum EventResponseType {
    Success(r2),
    Failure(r4);
    
    private static final Map<String, EventResponseType> enumMap = null;
    private String value;

    static {
        enumMap = new HashMap();
        enumMap.put(r2, Success);
        enumMap.put(r4, Failure);
    }

    private EventResponseType(String str) {
        this.value = str;
    }

    public String toString() {
        return this.value;
    }

    public static EventResponseType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (enumMap.containsKey(str)) {
            return (EventResponseType) enumMap.get(str);
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Cannot create enum from ");
            stringBuilder.append(str);
            stringBuilder.append(" value!");
            throw new IllegalArgumentException(stringBuilder.toString());
        }
    }
}
