package com.amazonaws.services.cognitoidentityprovider.model;

import java.util.HashMap;
import java.util.Map;
import org.eclipse.jetty.util.p573b.AbstractC20884a;

/* loaded from: classes2.dex */
public enum DomainStatusType {
    CREATING("CREATING"),
    DELETING("DELETING"),
    UPDATING("UPDATING"),
    ACTIVE("ACTIVE"),
    FAILED(AbstractC20884a.FAILED);
    

    /* renamed from: a */
    private static final Map<String, DomainStatusType> f7869a = new HashMap();
    private String value;

    static {
        f7869a.put("CREATING", CREATING);
        f7869a.put("DELETING", DELETING);
        f7869a.put("UPDATING", UPDATING);
        f7869a.put("ACTIVE", ACTIVE);
        f7869a.put(AbstractC20884a.FAILED, FAILED);
    }

    DomainStatusType(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }

    public static DomainStatusType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (f7869a.containsKey(str)) {
            return f7869a.get(str);
        } else {
            throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
        }
    }
}
