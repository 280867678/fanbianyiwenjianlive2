package com.google.zxing;

/* renamed from: com.google.zxing.d */
/* loaded from: classes2.dex */
public final class InvertedLuminanceSource extends LuminanceSource {

    /* renamed from: a */
    private final LuminanceSource f25961a;

    public InvertedLuminanceSource(LuminanceSource eVar) {
        super(eVar.m15276g(), eVar.m15275h());
        this.f25961a = eVar;
    }

    @Override // com.google.zxing.LuminanceSource
    /* renamed from: a */
    public byte[] mo15265a(int i, byte[] bArr) {
        byte[] a = this.f25961a.mo15265a(i, bArr);
        int g = m15276g();
        for (int i2 = 0; i2 < g; i2++) {
            a[i2] = (byte) (255 - (a[i2] & 255));
        }
        return a;
    }

    @Override // com.google.zxing.LuminanceSource
    /* renamed from: a */
    public byte[] mo15267a() {
        byte[] a = this.f25961a.mo15267a();
        int g = m15276g() * m15275h();
        byte[] bArr = new byte[g];
        for (int i = 0; i < g; i++) {
            bArr[i] = (byte) (255 - (a[i] & 255));
        }
        return bArr;
    }

    @Override // com.google.zxing.LuminanceSource
    /* renamed from: b */
    public boolean mo15264b() {
        return this.f25961a.mo15264b();
    }

    @Override // com.google.zxing.LuminanceSource
    /* renamed from: a */
    public LuminanceSource mo15266a(int i, int i2, int i3, int i4) {
        return new InvertedLuminanceSource(this.f25961a.mo15266a(i, i2, i3, i4));
    }

    @Override // com.google.zxing.LuminanceSource
    /* renamed from: c */
    public boolean mo15280c() {
        return this.f25961a.mo15280c();
    }

    @Override // com.google.zxing.LuminanceSource
    /* renamed from: d */
    public LuminanceSource mo15279d() {
        return this.f25961a;
    }

    @Override // com.google.zxing.LuminanceSource
    /* renamed from: e */
    public LuminanceSource mo15278e() {
        return new InvertedLuminanceSource(this.f25961a.mo15278e());
    }

    @Override // com.google.zxing.LuminanceSource
    /* renamed from: f */
    public LuminanceSource mo15277f() {
        return new InvertedLuminanceSource(this.f25961a.mo15277f());
    }
}
