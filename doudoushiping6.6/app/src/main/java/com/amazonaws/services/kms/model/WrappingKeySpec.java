package com.amazonaws.services.kms.model;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public enum WrappingKeySpec {
    RSA_2048("RSA_2048");
    

    /* renamed from: a */
    private static final Map<String, WrappingKeySpec> f8157a = new HashMap();
    private String value;

    static {
        f8157a.put("RSA_2048", RSA_2048);
    }

    WrappingKeySpec(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }

    public static WrappingKeySpec fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (f8157a.containsKey(str)) {
            return f8157a.get(str);
        } else {
            throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
        }
    }
}
