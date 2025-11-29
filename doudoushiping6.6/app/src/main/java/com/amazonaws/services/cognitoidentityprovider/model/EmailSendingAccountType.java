package com.amazonaws.services.cognitoidentityprovider.model;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public enum EmailSendingAccountType {
    COGNITO_DEFAULT("COGNITO_DEFAULT"),
    DEVELOPER("DEVELOPER");
    

    /* renamed from: a */
    private static final Map<String, EmailSendingAccountType> f7871a = new HashMap();
    private String value;

    static {
        f7871a.put("COGNITO_DEFAULT", COGNITO_DEFAULT);
        f7871a.put("DEVELOPER", DEVELOPER);
    }

    EmailSendingAccountType(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }

    public static EmailSendingAccountType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (f7871a.containsKey(str)) {
            return f7871a.get(str);
        } else {
            throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
        }
    }
}
