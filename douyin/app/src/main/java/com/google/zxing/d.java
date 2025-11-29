package com.google.zxing;

/* compiled from: InvertedLuminanceSource.java */
/* loaded from: classes.dex */
public final class d extends e {

    /* renamed from: c  reason: collision with root package name */
    private final e f7386c;

    public d(e eVar) {
        super(eVar.c(), eVar.a());
        this.f7386c = eVar;
    }

    @Override // com.google.zxing.e
    public byte[] a(int i, byte[] bArr) {
        byte[] a2 = this.f7386c.a(i, bArr);
        int c2 = c();
        for (int i2 = 0; i2 < c2; i2++) {
            a2[i2] = (byte) (255 - (a2[i2] & 255));
        }
        return a2;
    }

    @Override // com.google.zxing.e
    public byte[] b() {
        byte[] b2 = this.f7386c.b();
        int c2 = c() * a();
        byte[] bArr = new byte[c2];
        for (int i = 0; i < c2; i++) {
            bArr[i] = (byte) (255 - (b2[i] & 255));
        }
        return bArr;
    }

    @Override // com.google.zxing.e
    public e d() {
        return this.f7386c;
    }

    @Override // com.google.zxing.e
    public boolean e() {
        return this.f7386c.e();
    }

    @Override // com.google.zxing.e
    public boolean f() {
        return this.f7386c.f();
    }

    @Override // com.google.zxing.e
    public e g() {
        return new d(this.f7386c.g());
    }

    @Override // com.google.zxing.e
    public e h() {
        return new d(this.f7386c.h());
    }

    @Override // com.google.zxing.e
    public e a(int i, int i2, int i3, int i4) {
        return new d(this.f7386c.a(i, i2, i3, i4));
    }
}
