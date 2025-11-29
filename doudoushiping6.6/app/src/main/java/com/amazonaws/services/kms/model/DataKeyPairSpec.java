package com.amazonaws.services.kms.model;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public enum DataKeyPairSpec {
    RSA_2048("RSA_2048"),
    RSA_3072("RSA_3072"),
    RSA_4096("RSA_4096"),
    ECC_NIST_P256("ECC_NIST_P256"),
    ECC_NIST_P384("ECC_NIST_P384"),
    ECC_NIST_P521("ECC_NIST_P521"),
    ECC_SECG_P256K1("ECC_SECG_P256K1");
    

    /* renamed from: a */
    private static final Map<String, DataKeyPairSpec> f8135a = new HashMap();
    private String value;

    static {
        f8135a.put("RSA_2048", RSA_2048);
        f8135a.put("RSA_3072", RSA_3072);
        f8135a.put("RSA_4096", RSA_4096);
        f8135a.put("ECC_NIST_P256", ECC_NIST_P256);
        f8135a.put("ECC_NIST_P384", ECC_NIST_P384);
        f8135a.put("ECC_NIST_P521", ECC_NIST_P521);
        f8135a.put("ECC_SECG_P256K1", ECC_SECG_P256K1);
    }

    DataKeyPairSpec(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }

    public static DataKeyPairSpec fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (f8135a.containsKey(str)) {
            return f8135a.get(str);
        } else {
            throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
        }
    }
}
