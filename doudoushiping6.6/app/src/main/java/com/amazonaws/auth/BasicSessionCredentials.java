package com.amazonaws.auth;

/* loaded from: classes2.dex */
public class BasicSessionCredentials implements AWSSessionCredentials {

    /* renamed from: a */
    private final String f6009a;

    /* renamed from: b */
    private final String f6010b;

    /* renamed from: c */
    private final String f6011c;

    public BasicSessionCredentials(String str, String str2, String str3) {
        this.f6009a = str;
        this.f6010b = str2;
        this.f6011c = str3;
    }

    @Override // com.amazonaws.auth.AWSCredentials
    /* renamed from: a */
    public String mo66164a() {
        return this.f6009a;
    }

    @Override // com.amazonaws.auth.AWSCredentials
    /* renamed from: b */
    public String mo66163b() {
        return this.f6010b;
    }

    @Override // com.amazonaws.auth.AWSSessionCredentials
    /* renamed from: d */
    public String mo66161d() {
        return this.f6011c;
    }
}
