package com.amazonaws.services.cognitoidentityprovider.model;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public enum PreventUserExistenceErrorTypes {
    LEGACY("LEGACY"),
    ENABLED("ENABLED");
    

    /* renamed from: a */
    private static final Map<String, PreventUserExistenceErrorTypes> f7889a = new HashMap();
    private String value;

    static {
        f7889a.put("LEGACY", LEGACY);
        f7889a.put("ENABLED", ENABLED);
    }

    PreventUserExistenceErrorTypes(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }

    public static PreventUserExistenceErrorTypes fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (f7889a.containsKey(str)) {
            return f7889a.get(str);
        } else {
            throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
        }
    }
}
