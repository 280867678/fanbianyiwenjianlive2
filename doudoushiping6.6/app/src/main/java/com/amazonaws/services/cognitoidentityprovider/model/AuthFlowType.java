package com.amazonaws.services.cognitoidentityprovider.model;

import com.amazonaws.mobileconnectors.cognitoidentityprovider.util.CognitoServiceConstants;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public enum AuthFlowType {
    USER_SRP_AUTH(CognitoServiceConstants.f7330a),
    REFRESH_TOKEN_AUTH(CognitoServiceConstants.f7331b),
    REFRESH_TOKEN(CognitoServiceConstants.f7344o),
    CUSTOM_AUTH(CognitoServiceConstants.f7332c),
    ADMIN_NO_SRP_AUTH("ADMIN_NO_SRP_AUTH"),
    USER_PASSWORD_AUTH(CognitoServiceConstants.f7333d),
    ADMIN_USER_PASSWORD_AUTH("ADMIN_USER_PASSWORD_AUTH");
    

    /* renamed from: a */
    private static final Map<String, AuthFlowType> f7853a = new HashMap();
    private String value;

    static {
        f7853a.put(CognitoServiceConstants.f7330a, USER_SRP_AUTH);
        f7853a.put(CognitoServiceConstants.f7331b, REFRESH_TOKEN_AUTH);
        f7853a.put(CognitoServiceConstants.f7344o, REFRESH_TOKEN);
        f7853a.put(CognitoServiceConstants.f7332c, CUSTOM_AUTH);
        f7853a.put("ADMIN_NO_SRP_AUTH", ADMIN_NO_SRP_AUTH);
        f7853a.put(CognitoServiceConstants.f7333d, USER_PASSWORD_AUTH);
        f7853a.put("ADMIN_USER_PASSWORD_AUTH", ADMIN_USER_PASSWORD_AUTH);
    }

    AuthFlowType(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }

    public static AuthFlowType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (f7853a.containsKey(str)) {
            return f7853a.get(str);
        } else {
            throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
        }
    }
}
