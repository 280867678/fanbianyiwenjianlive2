package com.amazonaws.services.cognitoidentityprovider.model;

import android.support.p014f.C0460a;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public enum AttributeDataType {
    String("String"),
    Number("Number"),
    DateTime(C0460a.f2041x),
    Boolean("Boolean");
    

    /* renamed from: a */
    private static final Map<String, AttributeDataType> f7851a = new HashMap();
    private String value;

    static {
        f7851a.put("String", String);
        f7851a.put("Number", Number);
        f7851a.put(C0460a.f2041x, DateTime);
        f7851a.put("Boolean", Boolean);
    }

    AttributeDataType(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }

    public static AttributeDataType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (f7851a.containsKey(str)) {
            return f7851a.get(str);
        } else {
            throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
        }
    }
}
