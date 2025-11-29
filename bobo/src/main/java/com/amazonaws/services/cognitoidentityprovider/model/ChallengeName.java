package com.amazonaws.services.cognitoidentityprovider.model;

import java.util.HashMap;
import java.util.Map;

public enum ChallengeName {
    Password("Password"),
    Mfa("Mfa");
    
    private static final Map<String, ChallengeName> enumMap = new HashMap();
    private String value;

    static {
        enumMap.put("Password", Password);
        enumMap.put("Mfa", Mfa);
    }

    private ChallengeName(String str) {
        this.value = str;
    }

    public String toString() {
        return this.value;
    }

    public static ChallengeName fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (enumMap.containsKey(str)) {
            return enumMap.get(str);
        } else {
            throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
        }
    }
}
