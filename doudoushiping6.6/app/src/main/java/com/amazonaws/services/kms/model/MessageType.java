package com.amazonaws.services.kms.model;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public enum MessageType {
    RAW("RAW"),
    DIGEST("DIGEST");
    

    /* renamed from: a */
    private static final Map<String, MessageType> f8151a = new HashMap();
    private String value;

    static {
        f8151a.put("RAW", RAW);
        f8151a.put("DIGEST", DIGEST);
    }

    MessageType(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }

    public static MessageType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (f8151a.containsKey(str)) {
            return f8151a.get(str);
        } else {
            throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
        }
    }
}
