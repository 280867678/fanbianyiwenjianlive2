package com.amazonaws.services.kms.model;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public enum OriginType {
    AWS_KMS("AWS_KMS"),
    EXTERNAL("EXTERNAL"),
    AWS_CLOUDHSM("AWS_CLOUDHSM");
    

    /* renamed from: a */
    private static final Map<String, OriginType> f8153a = new HashMap();
    private String value;

    static {
        f8153a.put("AWS_KMS", AWS_KMS);
        f8153a.put("EXTERNAL", EXTERNAL);
        f8153a.put("AWS_CLOUDHSM", AWS_CLOUDHSM);
    }

    OriginType(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }

    public static OriginType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (f8153a.containsKey(str)) {
            return f8153a.get(str);
        } else {
            throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
        }
    }
}
