package com.amazonaws.services.kms.model;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public enum GrantOperation {
    Decrypt("Decrypt"),
    Encrypt("Encrypt"),
    GenerateDataKey("GenerateDataKey"),
    GenerateDataKeyWithoutPlaintext("GenerateDataKeyWithoutPlaintext"),
    ReEncryptFrom("ReEncryptFrom"),
    ReEncryptTo("ReEncryptTo"),
    Sign("Sign"),
    Verify("Verify"),
    GetPublicKey("GetPublicKey"),
    CreateGrant("CreateGrant"),
    RetireGrant("RetireGrant"),
    DescribeKey("DescribeKey"),
    GenerateDataKeyPair("GenerateDataKeyPair"),
    GenerateDataKeyPairWithoutPlaintext("GenerateDataKeyPairWithoutPlaintext");
    

    /* renamed from: a */
    private static final Map<String, GrantOperation> f8143a = new HashMap();
    private String value;

    static {
        f8143a.put("Decrypt", Decrypt);
        f8143a.put("Encrypt", Encrypt);
        f8143a.put("GenerateDataKey", GenerateDataKey);
        f8143a.put("GenerateDataKeyWithoutPlaintext", GenerateDataKeyWithoutPlaintext);
        f8143a.put("ReEncryptFrom", ReEncryptFrom);
        f8143a.put("ReEncryptTo", ReEncryptTo);
        f8143a.put("Sign", Sign);
        f8143a.put("Verify", Verify);
        f8143a.put("GetPublicKey", GetPublicKey);
        f8143a.put("CreateGrant", CreateGrant);
        f8143a.put("RetireGrant", RetireGrant);
        f8143a.put("DescribeKey", DescribeKey);
        f8143a.put("GenerateDataKeyPair", GenerateDataKeyPair);
        f8143a.put("GenerateDataKeyPairWithoutPlaintext", GenerateDataKeyPairWithoutPlaintext);
    }

    GrantOperation(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }

    public static GrantOperation fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (f8143a.containsKey(str)) {
            return f8143a.get(str);
        } else {
            throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
        }
    }
}
