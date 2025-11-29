package com.amazonaws.services.cognitoidentityprovider.model;

import java.util.HashMap;
import java.util.Map;

public enum AuthFlowType {
    USER_SRP_AUTH(r2),
    REFRESH_TOKEN_AUTH(r4),
    REFRESH_TOKEN(r6),
    CUSTOM_AUTH(r8),
    ADMIN_NO_SRP_AUTH(r10),
    USER_PASSWORD_AUTH(r12),
    ADMIN_USER_PASSWORD_AUTH(r14);
    
    private static final Map<String, AuthFlowType> enumMap = null;
    private String value;

    static {
        enumMap = new HashMap();
        enumMap.put(r2, USER_SRP_AUTH);
        enumMap.put(r4, REFRESH_TOKEN_AUTH);
        enumMap.put(r6, REFRESH_TOKEN);
        enumMap.put(r8, CUSTOM_AUTH);
        enumMap.put(r10, ADMIN_NO_SRP_AUTH);
        enumMap.put(r12, USER_PASSWORD_AUTH);
        enumMap.put(r14, ADMIN_USER_PASSWORD_AUTH);
    }

    private AuthFlowType(String str) {
        this.value = str;
    }

    public String toString() {
        return this.value;
    }

    public static AuthFlowType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (enumMap.containsKey(str)) {
            return (AuthFlowType) enumMap.get(str);
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Cannot create enum from ");
            stringBuilder.append(str);
            stringBuilder.append(" value!");
            throw new IllegalArgumentException(stringBuilder.toString());
        }
    }
}
