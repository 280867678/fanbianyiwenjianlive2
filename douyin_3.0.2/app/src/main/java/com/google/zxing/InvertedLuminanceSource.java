package com.google.zxing;

/* renamed from: com.google.zxing.d */
/* loaded from: classes.dex */
public final class InvertedLuminanceSource extends LuminanceSource {

    /* renamed from: a */
    private final LuminanceSource f23935a;

    public InvertedLuminanceSource(LuminanceSource eVar) {
        super(eVar.m12691g(), eVar.m12690h());
        this.f23935a = eVar;
    }

    @Override // com.google.zxing.LuminanceSource
    /* renamed from: a */
    public byte[] mo12680a(int i, byte[] bArr) {
        byte[] a = this.f23935a.mo12680a(i, bArr);
        int g = m12691g();
        for (int i2 = 0; i2 < g; i2++) {
            a[i2] = (byte) (255 - (a[i2] & 255));
        }
        return a;
    }

    @Override // com.google.zxing.LuminanceSource
    /* renamed from: a */
    public byte[] mo12682a() {
        byte[] a = this.f23935a.mo12682a();
        int g = m12691g() * m12690h();
        byte[] bArr = new byte[g];
        for (int i = 0; i < g; i++) {
            bArr[i] = (byte) (255 - (a[i] & 255));
        }
        return bArr;
    }

    @Override // com.google.zxing.LuminanceSource
    /* renamed from: b */
    public boolean mo12679b() {
        return this.f23935a.mo12679b();
    }

    @Override // com.google.zxing.LuminanceSource
    /* renamed from: a */
    public LuminanceSource mo12681a(int i, int i2, int i3, int i4) {
        return new InvertedLuminanceSource(this.f23935a.mo12681a(i, i2, i3, i4));
    }

    @Override // com.google.zxing.LuminanceSource
    /* renamed from: c */
    public boolean mo12695c() {
        return this.f23935a.mo12695c();
    }

    @Override // com.google.zxing.LuminanceSource
    /* renamed from: d */
    public LuminanceSource mo12694d() {
        return this.f23935a;
    }

    @Override // com.google.zxing.LuminanceSource
    /* renamed from: e */
    public LuminanceSource mo12693e() {
        return new InvertedLuminanceSource(this.f23935a.mo12693e());
    }

    @Override // com.google.zxing.LuminanceSource
    /* renamed from: f */
    public LuminanceSource mo12692f() {
        return new InvertedLuminanceSource(this.f23935a.mo12692f());
    }
}
