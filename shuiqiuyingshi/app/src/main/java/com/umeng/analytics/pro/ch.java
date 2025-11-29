package com.umeng.analytics.pro;

/* compiled from: TMemoryInputTransport.java */
/* loaded from: classes6.dex */
public final class ch extends ci {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f5034a;

    /* renamed from: b  reason: collision with root package name */
    private int f5035b;
    private int c;

    @Override // com.umeng.analytics.pro.ci
    public boolean a() {
        return true;
    }

    @Override // com.umeng.analytics.pro.ci
    public void b() throws cj {
    }

    @Override // com.umeng.analytics.pro.ci
    public void c() {
    }

    public ch() {
    }

    public ch(byte[] bArr) {
        a(bArr);
    }

    public ch(byte[] bArr, int i, int i2) {
        c(bArr, i, i2);
    }

    public void a(byte[] bArr) {
        c(bArr, 0, bArr.length);
    }

    public void c(byte[] bArr, int i, int i2) {
        this.f5034a = bArr;
        this.f5035b = i;
        this.c = i + i2;
    }

    public void e() {
        this.f5034a = null;
    }

    @Override // com.umeng.analytics.pro.ci
    public int a(byte[] bArr, int i, int i2) throws cj {
        int h = h();
        if (i2 > h) {
            i2 = h;
        }
        if (i2 > 0) {
            System.arraycopy(this.f5034a, this.f5035b, bArr, i, i2);
            a(i2);
        }
        return i2;
    }

    @Override // com.umeng.analytics.pro.ci
    public void b(byte[] bArr, int i, int i2) throws cj {
        throw new UnsupportedOperationException("No writing allowed!");
    }

    @Override // com.umeng.analytics.pro.ci
    public byte[] f() {
        return this.f5034a;
    }

    @Override // com.umeng.analytics.pro.ci
    public int g() {
        return this.f5035b;
    }

    @Override // com.umeng.analytics.pro.ci
    public int h() {
        return this.c - this.f5035b;
    }

    @Override // com.umeng.analytics.pro.ci
    public void a(int i) {
        this.f5035b += i;
    }
}
