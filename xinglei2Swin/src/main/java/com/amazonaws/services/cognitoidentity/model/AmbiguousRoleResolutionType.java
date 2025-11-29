package com.amazonaws.services.cognitoidentity.model;

import java.util.HashMap;
import java.util.Map;

public enum AmbiguousRoleResolutionType {
    AuthenticatedRole(r2),
    Deny(r4);
    
    private static final Map<String, AmbiguousRoleResolutionType> enumMap = null;
    private String value;

    static {
        enumMap = new HashMap();
        enumMap.put(r2, AuthenticatedRole);
        enumMap.put(r4, Deny);
    }

    private AmbiguousRoleResolutionType(String str) {
        this.value = str;
    }

    public String toString() {
        return this.value;
    }

    public static AmbiguousRoleResolutionType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (enumMap.containsKey(str)) {
            return (AmbiguousRoleResolutionType) enumMap.get(str);
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Cannot create enum from ");
            stringBuilder.append(str);
            stringBuilder.append(" value!");
            throw new IllegalArgumentException(stringBuilder.toString());
        }
    }
}
