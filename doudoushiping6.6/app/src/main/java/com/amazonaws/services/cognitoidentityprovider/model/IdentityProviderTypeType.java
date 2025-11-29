package com.amazonaws.services.cognitoidentityprovider.model;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public enum IdentityProviderTypeType {
    SAML("SAML"),
    Facebook("Facebook"),
    Google("Google"),
    LoginWithAmazon("LoginWithAmazon"),
    SignInWithApple("SignInWithApple"),
    OIDC("OIDC");
    

    /* renamed from: a */
    private static final Map<String, IdentityProviderTypeType> f7883a = new HashMap();
    private String value;

    static {
        f7883a.put("SAML", SAML);
        f7883a.put("Facebook", Facebook);
        f7883a.put("Google", Google);
        f7883a.put("LoginWithAmazon", LoginWithAmazon);
        f7883a.put("SignInWithApple", SignInWithApple);
        f7883a.put("OIDC", OIDC);
    }

    IdentityProviderTypeType(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }

    public static IdentityProviderTypeType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (f7883a.containsKey(str)) {
            return f7883a.get(str);
        } else {
            throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
        }
    }
}
