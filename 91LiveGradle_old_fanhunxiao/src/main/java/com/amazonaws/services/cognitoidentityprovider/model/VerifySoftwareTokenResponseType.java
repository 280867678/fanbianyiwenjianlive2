package com.amazonaws.services.cognitoidentityprovider.model;

import java.util.HashMap;
import java.util.Map;

public enum VerifySoftwareTokenResponseType {
    SUCCESS("SUCCESS"),
    ERROR("ERROR");
    
    private static final Map<String, VerifySoftwareTokenResponseType> enumMap = new HashMap();
    private String value;

    static {
        enumMap.put("SUCCESS", SUCCESS);
        enumMap.put("ERROR", ERROR);
    }

    private VerifySoftwareTokenResponseType(String str) {
        this.value = str;
    }

    public String toString() {
        return this.value;
    }

    public static VerifySoftwareTokenResponseType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (enumMap.containsKey(str)) {
            return enumMap.get(str);
        } else {
            throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
        }
    }
}
