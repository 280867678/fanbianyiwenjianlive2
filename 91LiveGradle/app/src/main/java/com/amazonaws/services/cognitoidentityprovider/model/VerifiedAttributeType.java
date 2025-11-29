package com.amazonaws.services.cognitoidentityprovider.model;

import android.support.v4.app.NotificationCompat;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public enum VerifiedAttributeType {
    Phone_number("phone_number"),
    Email(NotificationCompat.CATEGORY_EMAIL);
    
    private static final Map<String, VerifiedAttributeType> enumMap = new HashMap();
    private String value;

    static {
        enumMap.put("phone_number", Phone_number);
        enumMap.put(NotificationCompat.CATEGORY_EMAIL, Email);
    }

    VerifiedAttributeType(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }

    public static VerifiedAttributeType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (enumMap.containsKey(str)) {
            return enumMap.get(str);
        } else {
            throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
        }
    }
}
