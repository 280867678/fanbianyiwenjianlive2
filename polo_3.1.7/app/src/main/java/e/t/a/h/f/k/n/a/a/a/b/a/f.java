package e.t.a.h.f.k.n.a.a.a.b.a;

/* compiled from: DanmakuTimer.java */
/* loaded from: classes2.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    public long f13360a;

    /* renamed from: b  reason: collision with root package name */
    public long f13361b;

    public long a(long j) {
        return b(this.f13360a + j);
    }

    public long b(long j) {
        this.f13361b = j - this.f13360a;
        this.f13360a = j;
        return this.f13361b;
    }

    public long a() {
        return this.f13361b;
    }
}
