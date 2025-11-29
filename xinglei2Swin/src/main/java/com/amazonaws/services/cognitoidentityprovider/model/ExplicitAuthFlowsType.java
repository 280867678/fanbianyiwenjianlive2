package com.amazonaws.services.cognitoidentityprovider.model;

import java.util.HashMap;
import java.util.Map;

public enum ExplicitAuthFlowsType {
    ADMIN_NO_SRP_AUTH(r2),
    CUSTOM_AUTH_FLOW_ONLY(r4),
    USER_PASSWORD_AUTH(r6),
    ALLOW_ADMIN_USER_PASSWORD_AUTH(r8),
    ALLOW_CUSTOM_AUTH(r10),
    ALLOW_USER_PASSWORD_AUTH(r12),
    ALLOW_USER_SRP_AUTH(r14),
    ALLOW_REFRESH_TOKEN_AUTH(r15);
    
    private static final Map<String, ExplicitAuthFlowsType> enumMap = null;
    private String value;

    static {
        enumMap = new HashMap();
        enumMap.put(r2, ADMIN_NO_SRP_AUTH);
        enumMap.put(r4, CUSTOM_AUTH_FLOW_ONLY);
        enumMap.put(r6, USER_PASSWORD_AUTH);
        enumMap.put(r8, ALLOW_ADMIN_USER_PASSWORD_AUTH);
        enumMap.put(r10, ALLOW_CUSTOM_AUTH);
        enumMap.put(r12, ALLOW_USER_PASSWORD_AUTH);
        enumMap.put(r14, ALLOW_USER_SRP_AUTH);
        enumMap.put(r15, ALLOW_REFRESH_TOKEN_AUTH);
    }

    private ExplicitAuthFlowsType(String str) {
        this.value = str;
    }

    public String toString() {
        return this.value;
    }

    public static ExplicitAuthFlowsType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (enumMap.containsKey(str)) {
            return (ExplicitAuthFlowsType) enumMap.get(str);
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Cannot create enum from ");
            stringBuilder.append(str);
            stringBuilder.append(" value!");
            throw new IllegalArgumentException(stringBuilder.toString());
        }
    }
}
