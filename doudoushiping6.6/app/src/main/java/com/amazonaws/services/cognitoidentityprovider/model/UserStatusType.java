package com.amazonaws.services.cognitoidentityprovider.model;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public enum UserStatusType {
    UNCONFIRMED("UNCONFIRMED"),
    CONFIRMED("CONFIRMED"),
    ARCHIVED("ARCHIVED"),
    COMPROMISED("COMPROMISED"),
    RESET_REQUIRED("RESET_REQUIRED"),
    FORCE_CHANGE_PASSWORD("FORCE_CHANGE_PASSWORD");
    

    /* renamed from: a */
    private static final Map<String, UserStatusType> f7906a = new HashMap();
    private String value;

    static {
        f7906a.put("UNCONFIRMED", UNCONFIRMED);
        f7906a.put("CONFIRMED", CONFIRMED);
        f7906a.put("ARCHIVED", ARCHIVED);
        f7906a.put("COMPROMISED", COMPROMISED);
        f7906a.put("RESET_REQUIRED", RESET_REQUIRED);
        f7906a.put("FORCE_CHANGE_PASSWORD", FORCE_CHANGE_PASSWORD);
    }

    UserStatusType(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }

    public static UserStatusType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (f7906a.containsKey(str)) {
            return f7906a.get(str);
        } else {
            throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
        }
    }
}
