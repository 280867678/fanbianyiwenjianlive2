package com.amazonaws.services.kms.model;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public enum KeyUsageType {
    SIGN_VERIFY("SIGN_VERIFY"),
    ENCRYPT_DECRYPT("ENCRYPT_DECRYPT");
    

    /* renamed from: a */
    private static final Map<String, KeyUsageType> f8149a = new HashMap();
    private String value;

    static {
        f8149a.put("SIGN_VERIFY", SIGN_VERIFY);
        f8149a.put("ENCRYPT_DECRYPT", ENCRYPT_DECRYPT);
    }

    KeyUsageType(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }

    public static KeyUsageType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (f8149a.containsKey(str)) {
            return f8149a.get(str);
        } else {
            throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
        }
    }
}
