package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.security.mobile.module.http.model.C1107c;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public enum VerifySoftwareTokenResponseType {
    SUCCESS(C1107c.f780g),
    ERROR("ERROR");
    
    private static final Map<String, VerifySoftwareTokenResponseType> enumMap = new HashMap();
    private String value;

    static {
        enumMap.put(C1107c.f780g, SUCCESS);
        enumMap.put("ERROR", ERROR);
    }

    VerifySoftwareTokenResponseType(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }

    public static VerifySoftwareTokenResponseType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (enumMap.containsKey(str)) {
            return enumMap.get(str);
        } else {
            throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
        }
    }
}
