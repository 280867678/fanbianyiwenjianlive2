package com.amazonaws.services.cognitoidentityprovider.model;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public enum CompromisedCredentialsEventActionType {
    BLOCK("BLOCK"),
    NO_ACTION("NO_ACTION");
    

    /* renamed from: a */
    private static final Map<String, CompromisedCredentialsEventActionType> f7861a = new HashMap();
    private String value;

    static {
        f7861a.put("BLOCK", BLOCK);
        f7861a.put("NO_ACTION", NO_ACTION);
    }

    CompromisedCredentialsEventActionType(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }

    public static CompromisedCredentialsEventActionType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (f7861a.containsKey(str)) {
            return f7861a.get(str);
        } else {
            throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
        }
    }
}
