package com.amazonaws.services.cognitosync.model;

/* loaded from: classes.dex */
public enum Platform {
    APNS("APNS"),
    APNS_SANDBOX("APNS_SANDBOX"),
    GCM("GCM"),
    ADM("ADM");
    
    private String value;

    Platform(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }

    public static Platform fromValue(String str) {
        if (str == null || "".equals(str)) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if ("APNS".equals(str)) {
            return APNS;
        } else {
            if ("APNS_SANDBOX".equals(str)) {
                return APNS_SANDBOX;
            }
            if ("GCM".equals(str)) {
                return GCM;
            }
            if ("ADM".equals(str)) {
                return ADM;
            }
            throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
        }
    }
}
