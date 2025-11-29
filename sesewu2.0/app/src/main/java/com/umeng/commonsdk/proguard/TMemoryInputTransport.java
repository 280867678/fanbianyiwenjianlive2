package com.umeng.commonsdk.proguard;

/* renamed from: com.umeng.commonsdk.proguard.au */
/* loaded from: classes.dex */
public final class TMemoryInputTransport extends TTransport {

    /* renamed from: a */
    private byte[] f4289a;

    /* renamed from: b */
    private int f4290b;

    /* renamed from: c */
    private int f4291c;

    public TMemoryInputTransport() {
    }

    /* renamed from: a */
    public void m10696a(byte[] bArr) {
        m10695c(bArr, 0, bArr.length);
    }

    @Override // com.umeng.commonsdk.proguard.TTransport
    /* renamed from: a */
    public boolean mo10693a() {
        return true;
    }

    @Override // com.umeng.commonsdk.proguard.TTransport
    /* renamed from: b */
    public void mo10690b() {
    }

    @Override // com.umeng.commonsdk.proguard.TTransport
    /* renamed from: b */
    public void mo10688b(byte[] bArr, int i, int i2) {
        throw new UnsupportedOperationException("No writing allowed!");
    }

    @Override // com.umeng.commonsdk.proguard.TTransport
    /* renamed from: c */
    public void mo10687c() {
    }

    /* renamed from: c */
    public void m10695c(byte[] bArr, int i, int i2) {
        this.f4289a = bArr;
        this.f4290b = i;
        this.f4291c = i + i2;
    }

    /* renamed from: e */
    public void m10694e() {
        this.f4289a = null;
    }

    @Override // com.umeng.commonsdk.proguard.TTransport
    /* renamed from: f */
    public byte[] mo10684f() {
        return this.f4289a;
    }

    @Override // com.umeng.commonsdk.proguard.TTransport
    /* renamed from: g */
    public int mo10683g() {
        return this.f4290b;
    }

    @Override // com.umeng.commonsdk.proguard.TTransport
    /* renamed from: h */
    public int mo10682h() {
        return this.f4291c - this.f4290b;
    }

    public TMemoryInputTransport(byte[] bArr) {
        m10696a(bArr);
    }

    @Override // com.umeng.commonsdk.proguard.TTransport
    /* renamed from: a */
    public int mo10691a(byte[] bArr, int i, int i2) {
        int h = mo10682h();
        if (i2 > h) {
            i2 = h;
        }
        if (i2 > 0) {
            System.arraycopy(this.f4289a, this.f4290b, bArr, i, i2);
            mo10692a(i2);
        }
        return i2;
    }

    public TMemoryInputTransport(byte[] bArr, int i, int i2) {
        m10695c(bArr, i, i2);
    }

    @Override // com.umeng.commonsdk.proguard.TTransport
    /* renamed from: a */
    public void mo10692a(int i) {
        this.f4290b += i;
    }
}
