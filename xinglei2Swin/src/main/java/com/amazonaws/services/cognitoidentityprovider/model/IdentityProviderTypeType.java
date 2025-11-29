package com.amazonaws.services.cognitoidentityprovider.model;

import java.util.HashMap;
import java.util.Map;

public enum IdentityProviderTypeType {
    SAML(r2),
    Facebook(r4),
    Google(r6),
    LoginWithAmazon(r8),
    SignInWithApple(r10),
    OIDC(r12);
    
    private static final Map<String, IdentityProviderTypeType> enumMap = null;
    private String value;

    static {
        enumMap = new HashMap();
        enumMap.put(r2, SAML);
        enumMap.put(r4, Facebook);
        enumMap.put(r6, Google);
        enumMap.put(r8, LoginWithAmazon);
        enumMap.put(r10, SignInWithApple);
        enumMap.put(r12, OIDC);
    }

    private IdentityProviderTypeType(String str) {
        this.value = str;
    }

    public String toString() {
        return this.value;
    }

    public static IdentityProviderTypeType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (enumMap.containsKey(str)) {
            return (IdentityProviderTypeType) enumMap.get(str);
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Cannot create enum from ");
            stringBuilder.append(str);
            stringBuilder.append(" value!");
            throw new IllegalArgumentException(stringBuilder.toString());
        }
    }
}
