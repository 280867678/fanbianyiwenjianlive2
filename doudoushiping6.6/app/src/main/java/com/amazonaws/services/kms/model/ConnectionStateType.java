package com.amazonaws.services.kms.model;

import java.util.HashMap;
import java.util.Map;
import org.eclipse.jetty.util.p573b.AbstractC20884a;

/* loaded from: classes2.dex */
public enum ConnectionStateType {
    CONNECTED("CONNECTED"),
    CONNECTING("CONNECTING"),
    FAILED(AbstractC20884a.FAILED),
    DISCONNECTED("DISCONNECTED"),
    DISCONNECTING("DISCONNECTING");
    

    /* renamed from: a */
    private static final Map<String, ConnectionStateType> f8131a = new HashMap();
    private String value;

    static {
        f8131a.put("CONNECTED", CONNECTED);
        f8131a.put("CONNECTING", CONNECTING);
        f8131a.put(AbstractC20884a.FAILED, FAILED);
        f8131a.put("DISCONNECTED", DISCONNECTED);
        f8131a.put("DISCONNECTING", DISCONNECTING);
    }

    ConnectionStateType(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }

    public static ConnectionStateType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (f8131a.containsKey(str)) {
            return f8131a.get(str);
        } else {
            throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
        }
    }
}
