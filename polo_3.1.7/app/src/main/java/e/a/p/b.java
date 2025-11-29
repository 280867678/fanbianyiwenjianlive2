package e.a.p;

/* compiled from: ByteThroughputProvider.java */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a  reason: collision with root package name */
    public long f7647a;

    /* renamed from: b  reason: collision with root package name */
    public int f7648b;

    /* renamed from: c  reason: collision with root package name */
    public final k f7649c;

    public b(k kVar) {
        this.f7649c = kVar;
    }

    public int a() {
        return this.f7648b;
    }

    public long b() {
        return this.f7647a;
    }

    public String c() {
        return super.toString();
    }

    public void d() {
        this.f7648b = 0;
        this.f7647a = 0L;
    }

    public String toString() {
        return String.format("providerId=%s, throughputType=%s, byteCount=%d, duration=%d", c(), this.f7649c, Integer.valueOf(this.f7648b), Long.valueOf(this.f7647a));
    }

    public void a(int i2, long j) {
        this.f7648b += i2;
        this.f7647a += System.nanoTime() - j;
    }
}
