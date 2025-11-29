package com.amazonaws.services.cognitoidentityprovider.model;

import com.sensorsdata.analytics.android.sdk.AopConstants;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public enum EventType {
    SignIn("SignIn"),
    SignUp(AopConstants.SIGN_UP_EVENT_NAME),
    ForgotPassword("ForgotPassword");
    

    /* renamed from: a */
    private static final Map<String, EventType> f7877a = new HashMap();
    private String value;

    static {
        f7877a.put("SignIn", SignIn);
        f7877a.put(AopConstants.SIGN_UP_EVENT_NAME, SignUp);
        f7877a.put("ForgotPassword", ForgotPassword);
    }

    EventType(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }

    public static EventType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (f7877a.containsKey(str)) {
            return f7877a.get(str);
        } else {
            throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
        }
    }
}
