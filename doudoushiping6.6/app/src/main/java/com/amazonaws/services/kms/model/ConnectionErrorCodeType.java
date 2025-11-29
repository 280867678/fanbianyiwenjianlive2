package com.amazonaws.services.kms.model;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public enum ConnectionErrorCodeType {
    INVALID_CREDENTIALS("INVALID_CREDENTIALS"),
    CLUSTER_NOT_FOUND("CLUSTER_NOT_FOUND"),
    NETWORK_ERRORS("NETWORK_ERRORS"),
    INTERNAL_ERROR("INTERNAL_ERROR"),
    INSUFFICIENT_CLOUDHSM_HSMS("INSUFFICIENT_CLOUDHSM_HSMS"),
    USER_LOCKED_OUT("USER_LOCKED_OUT"),
    USER_NOT_FOUND("USER_NOT_FOUND"),
    USER_LOGGED_IN("USER_LOGGED_IN"),
    SUBNET_NOT_FOUND("SUBNET_NOT_FOUND");
    

    /* renamed from: a */
    private static final Map<String, ConnectionErrorCodeType> f8129a = new HashMap();
    private String value;

    static {
        f8129a.put("INVALID_CREDENTIALS", INVALID_CREDENTIALS);
        f8129a.put("CLUSTER_NOT_FOUND", CLUSTER_NOT_FOUND);
        f8129a.put("NETWORK_ERRORS", NETWORK_ERRORS);
        f8129a.put("INTERNAL_ERROR", INTERNAL_ERROR);
        f8129a.put("INSUFFICIENT_CLOUDHSM_HSMS", INSUFFICIENT_CLOUDHSM_HSMS);
        f8129a.put("USER_LOCKED_OUT", USER_LOCKED_OUT);
        f8129a.put("USER_NOT_FOUND", USER_NOT_FOUND);
        f8129a.put("USER_LOGGED_IN", USER_LOGGED_IN);
        f8129a.put("SUBNET_NOT_FOUND", SUBNET_NOT_FOUND);
    }

    ConnectionErrorCodeType(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }

    public static ConnectionErrorCodeType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (f8129a.containsKey(str)) {
            return f8129a.get(str);
        } else {
            throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
        }
    }
}
