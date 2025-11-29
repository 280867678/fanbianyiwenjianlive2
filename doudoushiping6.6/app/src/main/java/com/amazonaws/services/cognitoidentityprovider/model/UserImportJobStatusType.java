package com.amazonaws.services.cognitoidentityprovider.model;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public enum UserImportJobStatusType {
    Created("Created"),
    Pending("Pending"),
    InProgress("InProgress"),
    Stopping("Stopping"),
    Expired("Expired"),
    Stopped("Stopped"),
    Failed("Failed"),
    Succeeded("Succeeded");
    

    /* renamed from: a */
    private static final Map<String, UserImportJobStatusType> f7899a = new HashMap();
    private String value;

    static {
        f7899a.put("Created", Created);
        f7899a.put("Pending", Pending);
        f7899a.put("InProgress", InProgress);
        f7899a.put("Stopping", Stopping);
        f7899a.put("Expired", Expired);
        f7899a.put("Stopped", Stopped);
        f7899a.put("Failed", Failed);
        f7899a.put("Succeeded", Succeeded);
    }

    UserImportJobStatusType(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }

    public static UserImportJobStatusType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (f7899a.containsKey(str)) {
            return f7899a.get(str);
        } else {
            throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
        }
    }
}
