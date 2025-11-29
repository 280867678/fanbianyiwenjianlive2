package com.amazonaws.services.cognitoidentityprovider.model;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public enum DefaultEmailOptionType {
    CONFIRM_WITH_LINK("CONFIRM_WITH_LINK"),
    CONFIRM_WITH_CODE("CONFIRM_WITH_CODE");
    

    /* renamed from: a */
    private static final Map<String, DefaultEmailOptionType> f7863a = new HashMap();
    private String value;

    static {
        f7863a.put("CONFIRM_WITH_LINK", CONFIRM_WITH_LINK);
        f7863a.put("CONFIRM_WITH_CODE", CONFIRM_WITH_CODE);
    }

    DefaultEmailOptionType(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }

    public static DefaultEmailOptionType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (f7863a.containsKey(str)) {
            return f7863a.get(str);
        } else {
            throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
        }
    }
}
