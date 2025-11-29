package com.amazonaws.services.cognitosync.model;

/* loaded from: classes.dex */
public enum StreamingStatus {
    ENABLED("ENABLED"),
    DISABLED("DISABLED");
    
    private String value;

    StreamingStatus(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }

    public static StreamingStatus fromValue(String str) {
        if (str == null || "".equals(str)) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if ("ENABLED".equals(str)) {
            return ENABLED;
        } else {
            if ("DISABLED".equals(str)) {
                return DISABLED;
            }
            throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
        }
    }
}
