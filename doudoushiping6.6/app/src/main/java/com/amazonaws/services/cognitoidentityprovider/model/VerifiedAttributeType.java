package com.amazonaws.services.cognitoidentityprovider.model;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public enum VerifiedAttributeType {
    Phone_number("phone_number"),
    Email("email");
    

    /* renamed from: a */
    private static final Map<String, VerifiedAttributeType> f7910a = new HashMap();
    private String value;

    static {
        f7910a.put("phone_number", Phone_number);
        f7910a.put("email", Email);
    }

    VerifiedAttributeType(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }

    public static VerifiedAttributeType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (f7910a.containsKey(str)) {
            return f7910a.get(str);
        } else {
            throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
        }
    }
}
