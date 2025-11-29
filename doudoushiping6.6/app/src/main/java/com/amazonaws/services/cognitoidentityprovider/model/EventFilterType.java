package com.amazonaws.services.cognitoidentityprovider.model;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public enum EventFilterType {
    SIGN_IN("SIGN_IN"),
    PASSWORD_CHANGE("PASSWORD_CHANGE"),
    SIGN_UP("SIGN_UP");
    

    /* renamed from: a */
    private static final Map<String, EventFilterType> f7873a = new HashMap();
    private String value;

    static {
        f7873a.put("SIGN_IN", SIGN_IN);
        f7873a.put("PASSWORD_CHANGE", PASSWORD_CHANGE);
        f7873a.put("SIGN_UP", SIGN_UP);
    }

    EventFilterType(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }

    public static EventFilterType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (f7873a.containsKey(str)) {
            return f7873a.get(str);
        } else {
            throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
        }
    }
}
