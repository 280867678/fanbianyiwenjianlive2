package com.umeng.commonsdk.proguard;

/* renamed from: com.umeng.commonsdk.proguard.au */
/* loaded from: classes2.dex */
public final class TMemoryInputTransport extends TTransport {

    /* renamed from: a */
    public byte[] f34550a;

    /* renamed from: b */
    public int f34551b;

    /* renamed from: c */
    public int f34552c;

    @Override // com.umeng.commonsdk.proguard.TTransport
    /* renamed from: a */
    public int mo6887a(byte[] bArr, int i, int i2) throws TTransportException {
        int c = mo6884c();
        if (i2 > c) {
            i2 = c;
        }
        if (i2 > 0) {
            System.arraycopy(this.f34550a, this.f34551b, bArr, i, i2);
            mo6889a(i2);
        }
        return i2;
    }

    /* renamed from: b */
    public void m6893b(byte[] bArr) {
        m6891d(bArr, 0, bArr.length);
    }

    @Override // com.umeng.commonsdk.proguard.TTransport
    /* renamed from: c */
    public int mo6884c() {
        return this.f34552c - this.f34551b;
    }

    /* renamed from: d */
    public void m6891d(byte[] bArr, int i, int i2) {
        this.f34550a = bArr;
        this.f34551b = i;
        this.f34552c = i + i2;
    }

    @Override // com.umeng.commonsdk.proguard.TTransport
    /* renamed from: b */
    public void mo6885b(byte[] bArr, int i, int i2) throws TTransportException {
        throw new UnsupportedOperationException("No writing allowed!");
    }

    @Override // com.umeng.commonsdk.proguard.TTransport
    /* renamed from: b */
    public int mo6886b() {
        return this.f34551b;
    }

    @Override // com.umeng.commonsdk.proguard.TTransport
    /* renamed from: a */
    public byte[] mo6890a() {
        return this.f34550a;
    }

    /* renamed from: d */
    public void m6892d() {
        this.f34550a = null;
    }

    @Override // com.umeng.commonsdk.proguard.TTransport
    /* renamed from: a */
    public void mo6889a(int i) {
        this.f34551b += i;
    }
}
