package com.amazonaws.services.cognitoidentityprovider.model;

import java.util.HashMap;
import java.util.Map;

public enum DefaultEmailOptionType {
    CONFIRM_WITH_LINK(r2),
    CONFIRM_WITH_CODE(r4);
    
    private static final Map<String, DefaultEmailOptionType> enumMap = null;
    private String value;

    static {
        enumMap = new HashMap();
        enumMap.put(r2, CONFIRM_WITH_LINK);
        enumMap.put(r4, CONFIRM_WITH_CODE);
    }

    private DefaultEmailOptionType(String str) {
        this.value = str;
    }

    public String toString() {
        return this.value;
    }

    public static DefaultEmailOptionType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (enumMap.containsKey(str)) {
            return (DefaultEmailOptionType) enumMap.get(str);
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Cannot create enum from ");
            stringBuilder.append(str);
            stringBuilder.append(" value!");
            throw new IllegalArgumentException(stringBuilder.toString());
        }
    }
}
