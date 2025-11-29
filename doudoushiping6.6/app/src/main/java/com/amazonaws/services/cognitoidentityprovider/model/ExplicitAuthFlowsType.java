package com.amazonaws.services.cognitoidentityprovider.model;

import com.amazonaws.mobileconnectors.cognitoidentityprovider.util.CognitoServiceConstants;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public enum ExplicitAuthFlowsType {
    ADMIN_NO_SRP_AUTH("ADMIN_NO_SRP_AUTH"),
    CUSTOM_AUTH_FLOW_ONLY("CUSTOM_AUTH_FLOW_ONLY"),
    USER_PASSWORD_AUTH(CognitoServiceConstants.f7333d),
    ALLOW_ADMIN_USER_PASSWORD_AUTH("ALLOW_ADMIN_USER_PASSWORD_AUTH"),
    ALLOW_CUSTOM_AUTH("ALLOW_CUSTOM_AUTH"),
    ALLOW_USER_PASSWORD_AUTH("ALLOW_USER_PASSWORD_AUTH"),
    ALLOW_USER_SRP_AUTH("ALLOW_USER_SRP_AUTH"),
    ALLOW_REFRESH_TOKEN_AUTH("ALLOW_REFRESH_TOKEN_AUTH");
    

    /* renamed from: a */
    private static final Map<String, ExplicitAuthFlowsType> f7879a = new HashMap();
    private String value;

    static {
        f7879a.put("ADMIN_NO_SRP_AUTH", ADMIN_NO_SRP_AUTH);
        f7879a.put("CUSTOM_AUTH_FLOW_ONLY", CUSTOM_AUTH_FLOW_ONLY);
        f7879a.put(CognitoServiceConstants.f7333d, USER_PASSWORD_AUTH);
        f7879a.put("ALLOW_ADMIN_USER_PASSWORD_AUTH", ALLOW_ADMIN_USER_PASSWORD_AUTH);
        f7879a.put("ALLOW_CUSTOM_AUTH", ALLOW_CUSTOM_AUTH);
        f7879a.put("ALLOW_USER_PASSWORD_AUTH", ALLOW_USER_PASSWORD_AUTH);
        f7879a.put("ALLOW_USER_SRP_AUTH", ALLOW_USER_SRP_AUTH);
        f7879a.put("ALLOW_REFRESH_TOKEN_AUTH", ALLOW_REFRESH_TOKEN_AUTH);
    }

    ExplicitAuthFlowsType(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }

    public static ExplicitAuthFlowsType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (f7879a.containsKey(str)) {
            return f7879a.get(str);
        } else {
            throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
        }
    }
}
