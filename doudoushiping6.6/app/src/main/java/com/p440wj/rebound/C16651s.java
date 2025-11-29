package com.p440wj.rebound;

/* renamed from: com.wj.rebound.s */
/* loaded from: classes5.dex */
public class C16651s extends AbstractC16646n {

    /* renamed from: b */
    public static final double f52342b = 16.6667d;

    /* renamed from: c */
    private double f52343c = 16.6667d;

    /* renamed from: d */
    private boolean f52344d;

    /* renamed from: a */
    public double m22063a() {
        return this.f52343c;
    }

    /* renamed from: a */
    public void m22062a(double d) {
        this.f52343c = d;
    }

    @Override // com.p440wj.rebound.AbstractC16646n
    /* renamed from: b */
    public void mo22061b() {
        this.f52344d = true;
        while (!this.f52339a.m22155a() && this.f52344d) {
            this.f52339a.m22149b(this.f52343c);
        }
    }

    @Override // com.p440wj.rebound.AbstractC16646n
    /* renamed from: c */
    public void mo22060c() {
        this.f52344d = false;
    }
}
