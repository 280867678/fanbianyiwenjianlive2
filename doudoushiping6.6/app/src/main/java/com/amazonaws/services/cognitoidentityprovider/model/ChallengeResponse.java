package com.amazonaws.services.cognitoidentityprovider.model;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public enum ChallengeResponse {
    Success("Success"),
    Failure("Failure");
    

    /* renamed from: a */
    private static final Map<String, ChallengeResponse> f7859a = new HashMap();
    private String value;

    static {
        f7859a.put("Success", Success);
        f7859a.put("Failure", Failure);
    }

    ChallengeResponse(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }

    public static ChallengeResponse fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (f7859a.containsKey(str)) {
            return f7859a.get(str);
        } else {
            throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
        }
    }
}
