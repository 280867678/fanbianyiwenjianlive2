package com.amazonaws.services.cognitoidentityprovider.model;

import java.util.HashMap;
import java.util.Map;

public enum FeedbackValueType {
    Valid(r2),
    Invalid(r4);
    
    private static final Map<String, FeedbackValueType> enumMap = null;
    private String value;

    static {
        enumMap = new HashMap();
        enumMap.put(r2, Valid);
        enumMap.put(r4, Invalid);
    }

    private FeedbackValueType(String str) {
        this.value = str;
    }

    public String toString() {
        return this.value;
    }

    public static FeedbackValueType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (enumMap.containsKey(str)) {
            return (FeedbackValueType) enumMap.get(str);
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Cannot create enum from ");
            stringBuilder.append(str);
            stringBuilder.append(" value!");
            throw new IllegalArgumentException(stringBuilder.toString());
        }
    }
}
