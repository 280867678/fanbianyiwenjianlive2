package com.amazonaws.services.cognitoidentityprovider.model;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public enum RiskDecisionType {
    NoRisk("NoRisk"),
    AccountTakeover("AccountTakeover"),
    Block("Block");
    

    /* renamed from: a */
    private static final Map<String, RiskDecisionType> f7893a = new HashMap();
    private String value;

    static {
        f7893a.put("NoRisk", NoRisk);
        f7893a.put("AccountTakeover", AccountTakeover);
        f7893a.put("Block", Block);
    }

    RiskDecisionType(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }

    public static RiskDecisionType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (f7893a.containsKey(str)) {
            return f7893a.get(str);
        } else {
            throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
        }
    }
}
