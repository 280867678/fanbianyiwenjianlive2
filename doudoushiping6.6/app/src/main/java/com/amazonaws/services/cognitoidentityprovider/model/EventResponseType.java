package com.amazonaws.services.cognitoidentityprovider.model;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public enum EventResponseType {
    Success("Success"),
    Failure("Failure");
    

    /* renamed from: a */
    private static final Map<String, EventResponseType> f7875a = new HashMap();
    private String value;

    static {
        f7875a.put("Success", Success);
        f7875a.put("Failure", Failure);
    }

    EventResponseType(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }

    public static EventResponseType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (f7875a.containsKey(str)) {
            return f7875a.get(str);
        } else {
            throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
        }
    }
}
