package com.amazonaws.services.kms.model;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public enum DataKeySpec {
    AES_256("AES_256"),
    AES_128("AES_128");
    

    /* renamed from: a */
    private static final Map<String, DataKeySpec> f8137a = new HashMap();
    private String value;

    static {
        f8137a.put("AES_256", AES_256);
        f8137a.put("AES_128", AES_128);
    }

    DataKeySpec(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }

    public static DataKeySpec fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (f8137a.containsKey(str)) {
            return f8137a.get(str);
        } else {
            throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
        }
    }
}
