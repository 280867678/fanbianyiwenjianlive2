package e.j.a.a.w0;

/* compiled from: FlacStreamInfo.java */
/* loaded from: classes.dex */
public final class m {

    /* renamed from: a  reason: collision with root package name */
    public final int f10874a;

    /* renamed from: b  reason: collision with root package name */
    public final int f10875b;

    /* renamed from: c  reason: collision with root package name */
    public final int f10876c;

    /* renamed from: d  reason: collision with root package name */
    public final long f10877d;

    public m(byte[] bArr, int i2) {
        u uVar = new u(bArr);
        uVar.b(i2 * 8);
        uVar.a(16);
        uVar.a(16);
        uVar.a(24);
        uVar.a(24);
        this.f10874a = uVar.a(20);
        this.f10875b = uVar.a(3) + 1;
        this.f10876c = uVar.a(5) + 1;
        this.f10877d = ((uVar.a(4) & 15) << 32) | (uVar.a(32) & 4294967295L);
    }

    public int a() {
        return this.f10876c * this.f10874a;
    }

    public long b() {
        return (this.f10877d * 1000000) / this.f10874a;
    }
}
