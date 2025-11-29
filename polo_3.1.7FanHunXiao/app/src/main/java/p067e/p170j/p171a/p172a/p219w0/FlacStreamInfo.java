package p067e.p170j.p171a.p172a.p219w0;

/* renamed from: e.j.a.a.w0.m */
/* loaded from: classes.dex */
public final class FlacStreamInfo {

    /* renamed from: a */
    public final int f16438a;

    /* renamed from: b */
    public final int f16439b;

    /* renamed from: c */
    public final int f16440c;

    /* renamed from: d */
    public final long f16441d;

    public FlacStreamInfo(byte[] bArr, int i) {
        ParsableBitArray uVar = new ParsableBitArray(bArr);
        uVar.m6141b(i * 8);
        uVar.m6148a(16);
        uVar.m6148a(16);
        uVar.m6148a(24);
        uVar.m6148a(24);
        this.f16438a = uVar.m6148a(20);
        this.f16439b = uVar.m6148a(3) + 1;
        this.f16440c = uVar.m6148a(5) + 1;
        this.f16441d = ((uVar.m6148a(4) & 15) << 32) | (uVar.m6148a(32) & 4294967295L);
    }

    /* renamed from: a */
    public int m6196a() {
        return this.f16440c * this.f16438a;
    }

    /* renamed from: b */
    public long m6195b() {
        return (this.f16441d * 1000000) / this.f16438a;
    }
}
