package com.amazonaws.services.p092s3.model;

/* renamed from: com.amazonaws.services.s3.model.MultiFactorAuthentication */
/* loaded from: classes2.dex */
public class MultiFactorAuthentication {

    /* renamed from: a */
    private String f8694a;

    /* renamed from: b */
    private String f8695b;

    public MultiFactorAuthentication(String str, String str2) {
        this.f8694a = str;
        this.f8695b = str2;
    }

    /* renamed from: a */
    public String m62735a() {
        return this.f8694a;
    }

    /* renamed from: a */
    public void m62734a(String str) {
        this.f8694a = str;
    }

    /* renamed from: b */
    public MultiFactorAuthentication m62732b(String str) {
        m62734a(str);
        return this;
    }

    /* renamed from: b */
    public String m62733b() {
        return this.f8695b;
    }

    /* renamed from: c */
    public void m62731c(String str) {
        this.f8695b = str;
    }

    /* renamed from: d */
    public MultiFactorAuthentication m62730d(String str) {
        m62731c(str);
        return this;
    }
}
