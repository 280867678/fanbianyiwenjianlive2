package com.amazonaws.services.cognitosync.model;

/* loaded from: classes.dex */
public enum Operation {
    Replace("replace"),
    Remove("remove");
    
    private String value;

    Operation(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }

    public static Operation fromValue(String str) {
        if (str == null || "".equals(str)) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if ("replace".equals(str)) {
            return Replace;
        } else {
            if ("remove".equals(str)) {
                return Remove;
            }
            throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
        }
    }
}
