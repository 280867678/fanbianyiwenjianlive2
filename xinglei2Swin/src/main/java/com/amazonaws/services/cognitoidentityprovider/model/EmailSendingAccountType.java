package com.amazonaws.services.cognitoidentityprovider.model;

import java.util.HashMap;
import java.util.Map;

public enum EmailSendingAccountType {
    COGNITO_DEFAULT(r2),
    DEVELOPER(r4);
    
    private static final Map<String, EmailSendingAccountType> enumMap = null;
    private String value;

    static {
        enumMap = new HashMap();
        enumMap.put(r2, COGNITO_DEFAULT);
        enumMap.put(r4, DEVELOPER);
    }

    private EmailSendingAccountType(String str) {
        this.value = str;
    }

    public String toString() {
        return this.value;
    }

    public static EmailSendingAccountType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (enumMap.containsKey(str)) {
            return (EmailSendingAccountType) enumMap.get(str);
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Cannot create enum from ");
            stringBuilder.append(str);
            stringBuilder.append(" value!");
            throw new IllegalArgumentException(stringBuilder.toString());
        }
    }
}
