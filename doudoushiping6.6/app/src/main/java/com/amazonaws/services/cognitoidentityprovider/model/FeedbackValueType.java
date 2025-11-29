package com.amazonaws.services.cognitoidentityprovider.model;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public enum FeedbackValueType {
    Valid("Valid"),
    Invalid("Invalid");
    

    /* renamed from: a */
    private static final Map<String, FeedbackValueType> f7881a = new HashMap();
    private String value;

    static {
        f7881a.put("Valid", Valid);
        f7881a.put("Invalid", Invalid);
    }

    FeedbackValueType(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }

    public static FeedbackValueType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (f7881a.containsKey(str)) {
            return f7881a.get(str);
        } else {
            throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
        }
    }
}
