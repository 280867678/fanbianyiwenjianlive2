package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.p066b.p067a.p068a.p074e.p076b.C2712c;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public enum VerifySoftwareTokenResponseType {
    SUCCESS(C2712c.f5312g),
    ERROR("ERROR");
    

    /* renamed from: a */
    private static final Map<String, VerifySoftwareTokenResponseType> f7912a = new HashMap();
    private String value;

    static {
        f7912a.put(C2712c.f5312g, SUCCESS);
        f7912a.put("ERROR", ERROR);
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
        } else if (f7912a.containsKey(str)) {
            return f7912a.get(str);
        } else {
            throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
        }
    }
}
