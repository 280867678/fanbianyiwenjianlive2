package com.amazonaws.services.cognitosync.model;

public enum Operation {
    Replace("replace"),
    Remove("remove");
    
    private String value;

    private Operation(String str) {
        this.value = str;
    }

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
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Cannot create enum from ");
            stringBuilder.append(str);
            stringBuilder.append(" value!");
            throw new IllegalArgumentException(stringBuilder.toString());
        }
    }
}
