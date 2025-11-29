package com.amazonaws.services.cognitosync.model;

public enum StreamingStatus {
    ENABLED(r2),
    DISABLED(r3);
    
    private String value;

    private StreamingStatus(String str) {
        this.value = str;
    }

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
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Cannot create enum from ");
            stringBuilder.append(str);
            stringBuilder.append(" value!");
            throw new IllegalArgumentException(stringBuilder.toString());
        }
    }
}
