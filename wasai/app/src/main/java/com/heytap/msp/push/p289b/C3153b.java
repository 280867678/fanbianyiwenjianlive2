package com.heytap.msp.push.p289b;

/* renamed from: com.heytap.msp.push.b.b */
/* loaded from: classes.dex */
public class C3153b extends AbstractC3152a {

    /* renamed from: a */
    private String f15193a;

    /* renamed from: b */
    private String f15194b;

    /* renamed from: c */
    private String f15195c = "";

    /* renamed from: d */
    private String f15196d;

    /* renamed from: e */
    private String f15197e;

    /* renamed from: f */
    private String f15198f;

    /* renamed from: g */
    private int f15199g;

    /* renamed from: a */
    public String m9581a() {
        return this.f15195c;
    }

    /* renamed from: a */
    public void m9580a(int i) {
        this.f15199g = i;
    }

    /* renamed from: a */
    public void m9579a(String str) {
        this.f15195c = str;
    }

    /* renamed from: b */
    public String m9578b() {
        return this.f15194b;
    }

    /* renamed from: b */
    public void m9577b(String str) {
        this.f15194b = str;
    }

    /* renamed from: c */
    public String m9576c() {
        return this.f15193a;
    }

    /* renamed from: c */
    public void m9575c(String str) {
        this.f15193a = str;
    }

    @Override // com.heytap.msp.push.p289b.AbstractC3152a
    /* renamed from: d */
    public int mo9574d() {
        return 4103;
    }

    /* renamed from: d */
    public void m9573d(String str) {
        this.f15197e = str;
    }

    /* renamed from: e */
    public void m9572e(String str) {
        this.f15198f = str;
    }

    /* renamed from: f */
    public void m9571f(String str) {
        this.f15196d = str;
    }

    public String toString() {
        return "DataMessage{mMessageID='" + this.f15193a + "'mAppPackage='" + this.f15194b + "', mTaskID='" + this.f15195c + "'mTitle='" + this.f15196d + "'mNotifyID='" + this.f15199g + "', mContent='" + this.f15197e + "', mDescription='" + this.f15198f + "'}";
    }
}
