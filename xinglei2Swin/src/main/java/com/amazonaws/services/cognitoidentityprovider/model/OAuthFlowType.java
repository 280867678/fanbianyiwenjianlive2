package com.amazonaws.services.cognitoidentityprovider.model;

import java.util.HashMap;
import java.util.Map;

public enum OAuthFlowType {
    Code(r1),
    Implicit(r3),
    Client_credentials(r5);
    
    private static final Map<String, OAuthFlowType> enumMap = null;
    private String value;

    static {
        enumMap = new HashMap();
        enumMap.put(r1, Code);
        enumMap.put(r3, Implicit);
        enumMap.put(r5, Client_credentials);
    }

    private OAuthFlowType(String str) {
        this.value = str;
    }

    public String toString() {
        return this.value;
    }

    public static OAuthFlowType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (enumMap.containsKey(str)) {
            return (OAuthFlowType) enumMap.get(str);
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Cannot create enum from ");
            stringBuilder.append(str);
            stringBuilder.append(" value!");
            throw new IllegalArgumentException(stringBuilder.toString());
        }
    }
}
