package com.amazonaws.services.cognitoidentityprovider.model;

import android.support.p002v4.app.NotificationCompat;
import java.util.HashMap;
import java.util.Map;

public enum UsernameAttributeType {
    Phone_number("phone_number"),
    Email(NotificationCompat.CATEGORY_EMAIL);
    
    private static final Map<String, UsernameAttributeType> enumMap = new HashMap();
    private String value;

    static {
        enumMap.put("phone_number", Phone_number);
        enumMap.put(NotificationCompat.CATEGORY_EMAIL, Email);
    }

    private UsernameAttributeType(String str) {
        this.value = str;
    }

    public String toString() {
        return this.value;
    }

    public static UsernameAttributeType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (enumMap.containsKey(str)) {
            return enumMap.get(str);
        } else {
            throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
        }
    }
}
