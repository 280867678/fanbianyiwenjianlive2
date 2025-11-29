package com.umeng.commonsdk.proguard;

/* renamed from: com.umeng.commonsdk.proguard.u */
/* loaded from: classes3.dex */
public final class C16082u extends AbstractC16029af {

    /* renamed from: a */
    private byte[] f50011a;

    /* renamed from: b */
    private int f50012b;

    /* renamed from: c */
    private int f50013c;

    @Override // com.umeng.commonsdk.proguard.AbstractC16029af
    /* renamed from: a */
    public boolean mo24209a() {
        return true;
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16029af
    /* renamed from: b */
    public void mo24205b() throws C16055az {
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16029af
    /* renamed from: c */
    public void mo24203c() {
    }

    public C16082u() {
    }

    public C16082u(byte[] bArr) {
        m24207a(bArr);
    }

    public C16082u(byte[] bArr, int i, int i2) {
        m24202c(bArr, i, i2);
    }

    /* renamed from: a */
    public void m24207a(byte[] bArr) {
        m24202c(bArr, 0, bArr.length);
    }

    /* renamed from: c */
    public void m24202c(byte[] bArr, int i, int i2) {
        this.f50011a = bArr;
        this.f50012b = i;
        this.f50013c = i + i2;
    }

    /* renamed from: e */
    public void m24201e() {
        this.f50011a = null;
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16029af
    /* renamed from: a */
    public int mo24206a(byte[] bArr, int i, int i2) throws C16055az {
        int h = mo24198h();
        if (i2 > h) {
            i2 = h;
        }
        if (i2 > 0) {
            System.arraycopy(this.f50011a, this.f50012b, bArr, i, i2);
            mo24208a(i2);
        }
        return i2;
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16029af
    /* renamed from: b */
    public void mo24204b(byte[] bArr, int i, int i2) throws C16055az {
        throw new UnsupportedOperationException("No writing allowed!");
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16029af
    /* renamed from: f */
    public byte[] mo24200f() {
        return this.f50011a;
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16029af
    /* renamed from: g */
    public int mo24199g() {
        return this.f50012b;
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16029af
    /* renamed from: h */
    public int mo24198h() {
        return this.f50013c - this.f50012b;
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16029af
    /* renamed from: a */
    public void mo24208a(int i) {
        this.f50012b += i;
    }
}
