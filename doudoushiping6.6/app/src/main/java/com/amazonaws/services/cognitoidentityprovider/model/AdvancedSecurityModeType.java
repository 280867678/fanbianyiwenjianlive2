package com.amazonaws.services.cognitoidentityprovider.model;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public enum AdvancedSecurityModeType {
    OFF("OFF"),
    AUDIT("AUDIT"),
    ENFORCED("ENFORCED");
    

    /* renamed from: a */
    private static final Map<String, AdvancedSecurityModeType> f7847a = new HashMap();
    private String value;

    static {
        f7847a.put("OFF", OFF);
        f7847a.put("AUDIT", AUDIT);
        f7847a.put("ENFORCED", ENFORCED);
    }

    AdvancedSecurityModeType(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }

    public static AdvancedSecurityModeType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (f7847a.containsKey(str)) {
            return f7847a.get(str);
        } else {
            throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
        }
    }
}
