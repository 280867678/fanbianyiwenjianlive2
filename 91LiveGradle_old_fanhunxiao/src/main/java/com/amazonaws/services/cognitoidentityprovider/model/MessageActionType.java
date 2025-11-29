package com.amazonaws.services.cognitoidentityprovider.model;

import java.util.HashMap;
import java.util.Map;

public enum MessageActionType {
    RESEND("RESEND"),
    SUPPRESS("SUPPRESS");
    
    private static final Map<String, MessageActionType> enumMap = new HashMap();
    private String value;

    static {
        enumMap.put("RESEND", RESEND);
        enumMap.put("SUPPRESS", SUPPRESS);
    }

    private MessageActionType(String str) {
        this.value = str;
    }

    public String toString() {
        return this.value;
    }

    public static MessageActionType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (enumMap.containsKey(str)) {
            return enumMap.get(str);
        } else {
            throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
        }
    }
}
