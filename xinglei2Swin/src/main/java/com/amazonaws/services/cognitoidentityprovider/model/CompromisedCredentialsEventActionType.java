package com.amazonaws.services.cognitoidentityprovider.model;

import java.util.HashMap;
import java.util.Map;

public enum CompromisedCredentialsEventActionType {
    BLOCK(r2),
    NO_ACTION(r4);
    
    private static final Map<String, CompromisedCredentialsEventActionType> enumMap = null;
    private String value;

    static {
        enumMap = new HashMap();
        enumMap.put(r2, BLOCK);
        enumMap.put(r4, NO_ACTION);
    }

    private CompromisedCredentialsEventActionType(String str) {
        this.value = str;
    }

    public String toString() {
        return this.value;
    }

    public static CompromisedCredentialsEventActionType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (enumMap.containsKey(str)) {
            return (CompromisedCredentialsEventActionType) enumMap.get(str);
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Cannot create enum from ");
            stringBuilder.append(str);
            stringBuilder.append(" value!");
            throw new IllegalArgumentException(stringBuilder.toString());
        }
    }
}
