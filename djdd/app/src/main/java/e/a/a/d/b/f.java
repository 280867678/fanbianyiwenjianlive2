package e.a.a.d.b;

/* compiled from: DanmakuTimer.java */
/* loaded from: classes.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    public long f11220a;

    /* renamed from: b  reason: collision with root package name */
    private long f11221b;

    public f() {
    }

    public long a(long j2) {
        return b(this.f11220a + j2);
    }

    public long b(long j2) {
        this.f11221b = j2 - this.f11220a;
        this.f11220a = j2;
        return this.f11221b;
    }

    public f(long j2) {
        b(j2);
    }

    public long a() {
        return this.f11221b;
    }
}
