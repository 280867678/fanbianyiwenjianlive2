package com.amazonaws.services.kms.model;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public enum AlgorithmSpec {
    RSAES_PKCS1_V1_5("RSAES_PKCS1_V1_5"),
    RSAES_OAEP_SHA_1("RSAES_OAEP_SHA_1"),
    RSAES_OAEP_SHA_256("RSAES_OAEP_SHA_256");
    

    /* renamed from: a */
    private static final Map<String, AlgorithmSpec> f8127a = new HashMap();
    private String value;

    static {
        f8127a.put("RSAES_PKCS1_V1_5", RSAES_PKCS1_V1_5);
        f8127a.put("RSAES_OAEP_SHA_1", RSAES_OAEP_SHA_1);
        f8127a.put("RSAES_OAEP_SHA_256", RSAES_OAEP_SHA_256);
    }

    AlgorithmSpec(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }

    public static AlgorithmSpec fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (f8127a.containsKey(str)) {
            return f8127a.get(str);
        } else {
            throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
        }
    }
}
