package com.amazonaws.services.cognitoidentityprovider.model;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public enum RecoveryOptionNameType {
    Verified_email("verified_email"),
    Verified_phone_number("verified_phone_number"),
    Admin_only("admin_only");
    

    /* renamed from: a */
    private static final Map<String, RecoveryOptionNameType> f7891a = new HashMap();
    private String value;

    static {
        f7891a.put("verified_email", Verified_email);
        f7891a.put("verified_phone_number", Verified_phone_number);
        f7891a.put("admin_only", Admin_only);
    }

    RecoveryOptionNameType(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }

    public static RecoveryOptionNameType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (f7891a.containsKey(str)) {
            return f7891a.get(str);
        } else {
            throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
        }
    }
}
