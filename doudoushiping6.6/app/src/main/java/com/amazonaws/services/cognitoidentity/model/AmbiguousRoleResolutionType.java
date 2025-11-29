package com.amazonaws.services.cognitoidentity.model;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public enum AmbiguousRoleResolutionType {
    AuthenticatedRole("AuthenticatedRole"),
    Deny("Deny");
    

    /* renamed from: a */
    private static final Map<String, AmbiguousRoleResolutionType> f7802a = new HashMap();
    private String value;

    static {
        f7802a.put("AuthenticatedRole", AuthenticatedRole);
        f7802a.put("Deny", Deny);
    }

    AmbiguousRoleResolutionType(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }

    public static AmbiguousRoleResolutionType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (f7802a.containsKey(str)) {
            return f7802a.get(str);
        } else {
            throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
        }
    }
}
