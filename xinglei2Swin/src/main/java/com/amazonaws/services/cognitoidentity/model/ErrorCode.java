package com.amazonaws.services.cognitoidentity.model;

import java.util.HashMap;
import java.util.Map;

public enum ErrorCode {
    AccessDenied(r2),
    InternalServerError(r4);
    
    private static final Map<String, ErrorCode> enumMap = null;
    private String value;

    static {
        enumMap = new HashMap();
        enumMap.put(r2, AccessDenied);
        enumMap.put(r4, InternalServerError);
    }

    private ErrorCode(String str) {
        this.value = str;
    }

    public String toString() {
        return this.value;
    }

    public static ErrorCode fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (enumMap.containsKey(str)) {
            return (ErrorCode) enumMap.get(str);
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Cannot create enum from ");
            stringBuilder.append(str);
            stringBuilder.append(" value!");
            throw new IllegalArgumentException(stringBuilder.toString());
        }
    }
}
