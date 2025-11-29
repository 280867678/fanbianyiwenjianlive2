package com.amazonaws.services.cognitoidentityprovider.model;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public enum DeviceRememberedStatusType {
    Remembered("remembered"),
    Not_remembered("not_remembered");
    

    /* renamed from: a */
    private static final Map<String, DeviceRememberedStatusType> f7867a = new HashMap();
    private String value;

    static {
        f7867a.put("remembered", Remembered);
        f7867a.put("not_remembered", Not_remembered);
    }

    DeviceRememberedStatusType(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }

    public static DeviceRememberedStatusType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (f7867a.containsKey(str)) {
            return f7867a.get(str);
        } else {
            throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
        }
    }
}
