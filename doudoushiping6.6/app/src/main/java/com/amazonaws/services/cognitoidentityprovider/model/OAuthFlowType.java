package com.amazonaws.services.cognitoidentityprovider.model;

import com.umeng.socialize.p421e.p425d.C16323b;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public enum OAuthFlowType {
    Code(C16323b.f50960t),
    Implicit("implicit"),
    Client_credentials("client_credentials");
    

    /* renamed from: a */
    private static final Map<String, OAuthFlowType> f7887a = new HashMap();
    private String value;

    static {
        f7887a.put(C16323b.f50960t, Code);
        f7887a.put("implicit", Implicit);
        f7887a.put("client_credentials", Client_credentials);
    }

    OAuthFlowType(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }

    public static OAuthFlowType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (f7887a.containsKey(str)) {
            return f7887a.get(str);
        } else {
            throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
        }
    }
}
