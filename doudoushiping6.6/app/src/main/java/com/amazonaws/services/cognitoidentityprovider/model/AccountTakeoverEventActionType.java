package com.amazonaws.services.cognitoidentityprovider.model;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public enum AccountTakeoverEventActionType {
    BLOCK("BLOCK"),
    MFA_IF_CONFIGURED("MFA_IF_CONFIGURED"),
    MFA_REQUIRED("MFA_REQUIRED"),
    NO_ACTION("NO_ACTION");
    

    /* renamed from: a */
    private static final Map<String, AccountTakeoverEventActionType> f7845a = new HashMap();
    private String value;

    static {
        f7845a.put("BLOCK", BLOCK);
        f7845a.put("MFA_IF_CONFIGURED", MFA_IF_CONFIGURED);
        f7845a.put("MFA_REQUIRED", MFA_REQUIRED);
        f7845a.put("NO_ACTION", NO_ACTION);
    }

    AccountTakeoverEventActionType(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }

    public static AccountTakeoverEventActionType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (f7845a.containsKey(str)) {
            return f7845a.get(str);
        } else {
            throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
        }
    }
}
