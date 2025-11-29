package com.amazonaws.auth;

/* loaded from: classes2.dex */
public class BasicAWSCredentials implements AWSCredentials {

    /* renamed from: a */
    private final String f6007a;

    /* renamed from: b */
    private final String f6008b;

    public BasicAWSCredentials(String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("Access key cannot be null.");
        } else if (str2 != null) {
            this.f6007a = str;
            this.f6008b = str2;
        } else {
            throw new IllegalArgumentException("Secret key cannot be null.");
        }
    }

    @Override // com.amazonaws.auth.AWSCredentials
    /* renamed from: a */
    public String mo66164a() {
        return this.f6007a;
    }

    @Override // com.amazonaws.auth.AWSCredentials
    /* renamed from: b */
    public String mo66163b() {
        return this.f6008b;
    }
}
