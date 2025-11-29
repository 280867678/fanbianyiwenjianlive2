package com.umeng.analytics.pro;

/* renamed from: com.umeng.analytics.pro.ch */
/* loaded from: classes2.dex */
public final class C6885ch extends AbstractC6886ci {

    /* renamed from: a */
    private byte[] f27192a;

    /* renamed from: b */
    private int f27193b;

    /* renamed from: c */
    private int f27194c;

    public C6885ch() {
    }

    public C6885ch(byte[] bArr) {
        m3845a(bArr);
    }

    public C6885ch(byte[] bArr, int i, int i2) {
        m3844c(bArr, i, i2);
    }

    @Override // com.umeng.analytics.pro.AbstractC6886ci
    /* renamed from: a */
    public int mo3840a(byte[] bArr, int i, int i2) {
        int mo3831h = mo3831h();
        if (i2 > mo3831h) {
            i2 = mo3831h;
        }
        if (i2 > 0) {
            System.arraycopy(this.f27192a, this.f27193b, bArr, i, i2);
            mo3841a(i2);
        }
        return i2;
    }

    @Override // com.umeng.analytics.pro.AbstractC6886ci
    /* renamed from: a */
    public void mo3841a(int i) {
        this.f27193b += i;
    }

    /* renamed from: a */
    public void m3845a(byte[] bArr) {
        m3844c(bArr, 0, bArr.length);
    }

    @Override // com.umeng.analytics.pro.AbstractC6886ci
    /* renamed from: a */
    public boolean mo3842a() {
        return true;
    }

    @Override // com.umeng.analytics.pro.AbstractC6886ci
    /* renamed from: b */
    public void mo3839b() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6886ci
    /* renamed from: b */
    public void mo3837b(byte[] bArr, int i, int i2) {
        throw new UnsupportedOperationException("No writing allowed!");
    }

    @Override // com.umeng.analytics.pro.AbstractC6886ci
    /* renamed from: c */
    public void mo3836c() {
    }

    /* renamed from: c */
    public void m3844c(byte[] bArr, int i, int i2) {
        this.f27192a = bArr;
        this.f27193b = i;
        this.f27194c = i + i2;
    }

    /* renamed from: e */
    public void m3843e() {
        this.f27192a = null;
    }

    @Override // com.umeng.analytics.pro.AbstractC6886ci
    /* renamed from: f */
    public byte[] mo3833f() {
        return this.f27192a;
    }

    @Override // com.umeng.analytics.pro.AbstractC6886ci
    /* renamed from: g */
    public int mo3832g() {
        return this.f27193b;
    }

    @Override // com.umeng.analytics.pro.AbstractC6886ci
    /* renamed from: h */
    public int mo3831h() {
        return this.f27194c - this.f27193b;
    }
}
