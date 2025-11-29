package com.amazonaws.services.cognitosync.model;

public enum Platform {
    APNS(r2),
    APNS_SANDBOX(r3),
    GCM(r4),
    ADM(r5);
    
    private String value;

    private Platform(String str) {
        this.value = str;
    }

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
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Cannot create enum from ");
            stringBuilder.append(str);
            stringBuilder.append(" value!");
            throw new IllegalArgumentException(stringBuilder.toString());
        }
    }
}
