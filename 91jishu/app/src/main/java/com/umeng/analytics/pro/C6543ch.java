package com.umeng.analytics.pro;

/* renamed from: com.umeng.analytics.pro.ch */
/* loaded from: classes.dex */
public final class C6543ch extends AbstractC6544ci {

    /* renamed from: a */
    private byte[] f26434a;

    /* renamed from: b */
    private int f26435b;

    /* renamed from: c */
    private int f26436c;

    public C6543ch() {
    }

    public C6543ch(byte[] bArr) {
        m3716a(bArr);
    }

    public C6543ch(byte[] bArr, int i, int i2) {
        m3715c(bArr, i, i2);
    }

    @Override // com.umeng.analytics.pro.AbstractC6544ci
    /* renamed from: a */
    public int mo3711a(byte[] bArr, int i, int i2) {
        int mo3702h = mo3702h();
        if (i2 > mo3702h) {
            i2 = mo3702h;
        }
        if (i2 > 0) {
            System.arraycopy(this.f26434a, this.f26435b, bArr, i, i2);
            mo3712a(i2);
        }
        return i2;
    }

    @Override // com.umeng.analytics.pro.AbstractC6544ci
    /* renamed from: a */
    public void mo3712a(int i) {
        this.f26435b += i;
    }

    /* renamed from: a */
    public void m3716a(byte[] bArr) {
        m3715c(bArr, 0, bArr.length);
    }

    @Override // com.umeng.analytics.pro.AbstractC6544ci
    /* renamed from: a */
    public boolean mo3713a() {
        return true;
    }

    @Override // com.umeng.analytics.pro.AbstractC6544ci
    /* renamed from: b */
    public void mo3710b() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6544ci
    /* renamed from: b */
    public void mo3708b(byte[] bArr, int i, int i2) {
        throw new UnsupportedOperationException("No writing allowed!");
    }

    @Override // com.umeng.analytics.pro.AbstractC6544ci
    /* renamed from: c */
    public void mo3707c() {
    }

    /* renamed from: c */
    public void m3715c(byte[] bArr, int i, int i2) {
        this.f26434a = bArr;
        this.f26435b = i;
        this.f26436c = i + i2;
    }

    /* renamed from: e */
    public void m3714e() {
        this.f26434a = null;
    }

    @Override // com.umeng.analytics.pro.AbstractC6544ci
    /* renamed from: f */
    public byte[] mo3704f() {
        return this.f26434a;
    }

    @Override // com.umeng.analytics.pro.AbstractC6544ci
    /* renamed from: g */
    public int mo3703g() {
        return this.f26435b;
    }

    @Override // com.umeng.analytics.pro.AbstractC6544ci
    /* renamed from: h */
    public int mo3702h() {
        return this.f26436c - this.f26435b;
    }
}
