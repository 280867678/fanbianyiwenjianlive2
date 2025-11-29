package com.amazonaws.services.cognitoidentityprovider.model;

import java.util.HashMap;
import java.util.Map;

public enum DomainStatusType {
    CREATING(r2),
    DELETING(r4),
    UPDATING(r6),
    ACTIVE(r8),
    FAILED(r10);
    
    private static final Map<String, DomainStatusType> enumMap = null;
    private String value;

    static {
        enumMap = new HashMap();
        enumMap.put(r2, CREATING);
        enumMap.put(r4, DELETING);
        enumMap.put(r6, UPDATING);
        enumMap.put(r8, ACTIVE);
        enumMap.put(r10, FAILED);
    }

    private DomainStatusType(String str) {
        this.value = str;
    }

    public String toString() {
        return this.value;
    }

    public static DomainStatusType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (enumMap.containsKey(str)) {
            return (DomainStatusType) enumMap.get(str);
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Cannot create enum from ");
            stringBuilder.append(str);
            stringBuilder.append(" value!");
            throw new IllegalArgumentException(stringBuilder.toString());
        }
    }
}
