package com.amazonaws.services.cognitoidentityprovider.model;

import java.util.HashMap;
import java.util.Map;

public enum ChallengeResponse {
    Success(r2),
    Failure(r4);
    
    private static final Map<String, ChallengeResponse> enumMap = null;
    private String value;

    static {
        enumMap = new HashMap();
        enumMap.put(r2, Success);
        enumMap.put(r4, Failure);
    }

    private ChallengeResponse(String str) {
        this.value = str;
    }

    public String toString() {
        return this.value;
    }

    public static ChallengeResponse fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (enumMap.containsKey(str)) {
            return (ChallengeResponse) enumMap.get(str);
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Cannot create enum from ");
            stringBuilder.append(str);
            stringBuilder.append(" value!");
            throw new IllegalArgumentException(stringBuilder.toString());
        }
    }
}
