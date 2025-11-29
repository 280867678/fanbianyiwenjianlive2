package com.amazonaws.services.cognitoidentityprovider.model;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public enum ChallengeName {
    Password("Password"),
    Mfa("Mfa");
    

    /* renamed from: a */
    private static final Map<String, ChallengeName> f7855a = new HashMap();
    private String value;

    static {
        f7855a.put("Password", Password);
        f7855a.put("Mfa", Mfa);
    }

    ChallengeName(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }

    public static ChallengeName fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (f7855a.containsKey(str)) {
            return f7855a.get(str);
        } else {
            throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
        }
    }
}
