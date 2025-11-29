package com.heytap.p283a.p284a;

import com.heytap.msp.push.p289b.AbstractC3152a;

/* renamed from: com.heytap.a.a.a */
/* loaded from: classes.dex */
public class C3132a extends AbstractC3152a {

    /* renamed from: a */
    private String f15155a;

    /* renamed from: b */
    private String f15156b;

    /* renamed from: c */
    private String f15157c;

    /* renamed from: d */
    private String f15158d;

    /* renamed from: e */
    private int f15159e;

    /* renamed from: f */
    private String f15160f;

    /* renamed from: g */
    private int f15161g = -2;

    /* renamed from: h */
    private String f15162h;

    /* renamed from: a */
    public int m9626a() {
        return this.f15159e;
    }

    /* renamed from: a */
    public void m9625a(int i) {
        this.f15159e = i;
    }

    /* renamed from: a */
    public void m9624a(String str) {
        this.f15155a = str;
    }

    /* renamed from: b */
    public String m9623b() {
        return this.f15160f;
    }

    /* renamed from: b */
    public void m9622b(int i) {
        this.f15161g = i;
    }

    /* renamed from: b */
    public void m9621b(String str) {
        this.f15156b = str;
    }

    /* renamed from: c */
    public int m9620c() {
        return this.f15161g;
    }

    /* renamed from: c */
    public void m9619c(String str) {
        this.f15160f = str;
    }

    @Override // com.heytap.msp.push.p289b.AbstractC3152a
    /* renamed from: d */
    public int mo9574d() {
        return 4105;
    }

    /* renamed from: d */
    public void m9618d(String str) {
        this.f15162h = str;
    }

    public String toString() {
        return "CallBackResult{, mRegisterID='" + this.f15157c + "', mSdkVersion='" + this.f15158d + "', mCommand=" + this.f15159e + "', mContent='" + this.f15160f + "', mAppPackage=" + this.f15162h + "', mResponseCode=" + this.f15161g + '}';
    }
}
