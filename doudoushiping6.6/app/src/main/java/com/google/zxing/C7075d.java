package com.google.zxing;

/* renamed from: com.google.zxing.d */
/* loaded from: classes4.dex */
public final class C7075d extends AbstractC7100e {

    /* renamed from: a */
    private final AbstractC7100e f23289a;

    public C7075d(AbstractC7100e eVar) {
        super(eVar.m46565g(), eVar.m46564h());
        this.f23289a = eVar;
    }

    @Override // com.google.zxing.AbstractC7100e
    /* renamed from: a */
    public byte[] mo22356a(int i, byte[] bArr) {
        byte[] a = this.f23289a.mo22356a(i, bArr);
        int g = m46565g();
        for (int i2 = 0; i2 < g; i2++) {
            a[i2] = (byte) (255 - (a[i2] & 255));
        }
        return a;
    }

    @Override // com.google.zxing.AbstractC7100e
    /* renamed from: a */
    public byte[] mo22357a() {
        byte[] a = this.f23289a.mo22357a();
        int g = m46565g() * m46564h();
        byte[] bArr = new byte[g];
        for (int i = 0; i < g; i++) {
            bArr[i] = (byte) (255 - (a[i] & 255));
        }
        return bArr;
    }

    @Override // com.google.zxing.AbstractC7100e
    /* renamed from: b */
    public boolean mo22355b() {
        return this.f23289a.mo22355b();
    }

    @Override // com.google.zxing.AbstractC7100e
    /* renamed from: a */
    public AbstractC7100e mo46556a(int i, int i2, int i3, int i4) {
        return new C7075d(this.f23289a.mo46556a(i, i2, i3, i4));
    }

    @Override // com.google.zxing.AbstractC7100e
    /* renamed from: c */
    public boolean mo46569c() {
        return this.f23289a.mo46569c();
    }

    @Override // com.google.zxing.AbstractC7100e
    /* renamed from: d */
    public AbstractC7100e mo46568d() {
        return this.f23289a;
    }

    @Override // com.google.zxing.AbstractC7100e
    /* renamed from: e */
    public AbstractC7100e mo46567e() {
        return new C7075d(this.f23289a.mo46567e());
    }

    @Override // com.google.zxing.AbstractC7100e
    /* renamed from: f */
    public AbstractC7100e mo46566f() {
        return new C7075d(this.f23289a.mo46566f());
    }
}
