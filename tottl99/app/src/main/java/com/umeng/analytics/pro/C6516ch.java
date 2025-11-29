package com.umeng.analytics.pro;

/* renamed from: com.umeng.analytics.pro.ch */
/* loaded from: classes.dex */
public final class C6516ch extends AbstractC6517ci {

    /* renamed from: a */
    private byte[] f24273a;

    /* renamed from: b */
    private int f24274b;

    /* renamed from: c */
    private int f24275c;

    public C6516ch() {
    }

    public C6516ch(byte[] bArr) {
        mo23746a(bArr);
    }

    public C6516ch(byte[] bArr, int i, int i2) {
        mo23747c(bArr, i, i2);
    }

    @Override // com.umeng.analytics.pro.AbstractC6517ci
    /* renamed from: a */
    public int mo23739a(byte[] bArr, int i, int i2) {
        int mo23751h = mo23751h();
        if (i2 > mo23751h) {
            i2 = mo23751h;
        }
        if (i2 > 0) {
            System.arraycopy(this.f24273a, this.f24274b, bArr, i, i2);
            mo23745a(i2);
        }
        return i2;
    }

    @Override // com.umeng.analytics.pro.AbstractC6517ci
    /* renamed from: a */
    public void mo23745a(int i) {
        this.f24274b += i;
    }

    /* renamed from: a */
    public void mo23746a(byte[] bArr) {
        mo23747c(bArr, 0, bArr.length);
    }

    @Override // com.umeng.analytics.pro.AbstractC6517ci
    /* renamed from: a */
    public boolean mo23740a() {
        return true;
    }

    @Override // com.umeng.analytics.pro.AbstractC6517ci
    /* renamed from: b */
    public void mo23741b() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6517ci
    /* renamed from: b */
    public void mo23742b(byte[] bArr, int i, int i2) {
        throw new UnsupportedOperationException("No writing allowed!");
    }

    @Override // com.umeng.analytics.pro.AbstractC6517ci
    /* renamed from: c */
    public void mo23743c() {
    }

    /* renamed from: c */
    public void mo23747c(byte[] bArr, int i, int i2) {
        this.f24273a = bArr;
        this.f24274b = i;
        this.f24275c = i + i2;
    }

    /* renamed from: e */
    public void mo23748e() {
        this.f24273a = null;
    }

    @Override // com.umeng.analytics.pro.AbstractC6517ci
    /* renamed from: f */
    public byte[] mo23749f() {
        return this.f24273a;
    }

    @Override // com.umeng.analytics.pro.AbstractC6517ci
    /* renamed from: g */
    public int mo23750g() {
        return this.f24274b;
    }

    @Override // com.umeng.analytics.pro.AbstractC6517ci
    /* renamed from: h */
    public int mo23751h() {
        return this.f24275c - this.f24274b;
    }
}
