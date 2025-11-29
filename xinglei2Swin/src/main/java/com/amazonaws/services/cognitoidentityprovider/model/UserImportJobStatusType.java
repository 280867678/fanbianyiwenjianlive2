package com.amazonaws.services.cognitoidentityprovider.model;

import java.util.HashMap;
import java.util.Map;

public enum UserImportJobStatusType {
    Created(r2),
    Pending(r4),
    InProgress(r6),
    Stopping(r8),
    Expired(r10),
    Stopped(r12),
    Failed(r14),
    Succeeded(r15);
    
    private static final Map<String, UserImportJobStatusType> enumMap = null;
    private String value;

    static {
        enumMap = new HashMap();
        enumMap.put(r2, Created);
        enumMap.put(r4, Pending);
        enumMap.put(r6, InProgress);
        enumMap.put(r8, Stopping);
        enumMap.put(r10, Expired);
        enumMap.put(r12, Stopped);
        enumMap.put(r14, Failed);
        enumMap.put(r15, Succeeded);
    }

    private UserImportJobStatusType(String str) {
        this.value = str;
    }

    public String toString() {
        return this.value;
    }

    public static UserImportJobStatusType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (enumMap.containsKey(str)) {
            return (UserImportJobStatusType) enumMap.get(str);
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Cannot create enum from ");
            stringBuilder.append(str);
            stringBuilder.append(" value!");
            throw new IllegalArgumentException(stringBuilder.toString());
        }
    }
}
