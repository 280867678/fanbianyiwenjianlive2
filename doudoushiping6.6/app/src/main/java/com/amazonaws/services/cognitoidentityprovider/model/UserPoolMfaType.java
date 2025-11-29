package com.amazonaws.services.cognitoidentityprovider.model;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public enum UserPoolMfaType {
    OFF("OFF"),
    ON("ON"),
    OPTIONAL("OPTIONAL");
    

    /* renamed from: a */
    private static final Map<String, UserPoolMfaType> f7903a = new HashMap();
    private String value;

    static {
        f7903a.put("OFF", OFF);
        f7903a.put("ON", ON);
        f7903a.put("OPTIONAL", OPTIONAL);
    }

    UserPoolMfaType(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }

    public static UserPoolMfaType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (f7903a.containsKey(str)) {
            return f7903a.get(str);
        } else {
            throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
        }
    }
}
