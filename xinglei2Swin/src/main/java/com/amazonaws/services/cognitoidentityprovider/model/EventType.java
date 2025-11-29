package com.amazonaws.services.cognitoidentityprovider.model;

import java.util.HashMap;
import java.util.Map;

public enum EventType {
    SignIn(r2),
    SignUp(r4),
    ForgotPassword(r6);
    
    private static final Map<String, EventType> enumMap = null;
    private String value;

    static {
        enumMap = new HashMap();
        enumMap.put(r2, SignIn);
        enumMap.put(r4, SignUp);
        enumMap.put(r6, ForgotPassword);
    }

    private EventType(String str) {
        this.value = str;
    }

    public String toString() {
        return this.value;
    }

    public static EventType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (enumMap.containsKey(str)) {
            return (EventType) enumMap.get(str);
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Cannot create enum from ");
            stringBuilder.append(str);
            stringBuilder.append(" value!");
            throw new IllegalArgumentException(stringBuilder.toString());
        }
    }
}
