package com.amazonaws.services.kms.model;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public enum CustomerMasterKeySpec {
    RSA_2048("RSA_2048"),
    RSA_3072("RSA_3072"),
    RSA_4096("RSA_4096"),
    ECC_NIST_P256("ECC_NIST_P256"),
    ECC_NIST_P384("ECC_NIST_P384"),
    ECC_NIST_P521("ECC_NIST_P521"),
    ECC_SECG_P256K1("ECC_SECG_P256K1"),
    SYMMETRIC_DEFAULT("SYMMETRIC_DEFAULT");
    

    /* renamed from: a */
    private static final Map<String, CustomerMasterKeySpec> f8133a = new HashMap();
    private String value;

    static {
        f8133a.put("RSA_2048", RSA_2048);
        f8133a.put("RSA_3072", RSA_3072);
        f8133a.put("RSA_4096", RSA_4096);
        f8133a.put("ECC_NIST_P256", ECC_NIST_P256);
        f8133a.put("ECC_NIST_P384", ECC_NIST_P384);
        f8133a.put("ECC_NIST_P521", ECC_NIST_P521);
        f8133a.put("ECC_SECG_P256K1", ECC_SECG_P256K1);
        f8133a.put("SYMMETRIC_DEFAULT", SYMMETRIC_DEFAULT);
    }

    CustomerMasterKeySpec(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }

    public static CustomerMasterKeySpec fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (f8133a.containsKey(str)) {
            return f8133a.get(str);
        } else {
            throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
        }
    }
}
