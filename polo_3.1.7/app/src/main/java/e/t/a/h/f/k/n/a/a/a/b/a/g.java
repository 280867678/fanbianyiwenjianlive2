package e.t.a.h.f.k.n.a.a.a.b.a;

/* compiled from: Duration.java */
/* loaded from: classes2.dex */
public class g implements Cloneable {

    /* renamed from: b  reason: collision with root package name */
    public long f13362b;

    /* renamed from: c  reason: collision with root package name */
    public float f13363c = 1.0f;

    /* renamed from: d  reason: collision with root package name */
    public long f13364d;

    public g(long j) {
        this.f13362b = j;
        this.f13364d = j;
    }

    public void a(long j) {
        this.f13362b = j;
        this.f13364d = ((float) this.f13362b) * this.f13363c;
    }

    public void a(float f2) {
        if (this.f13363c != f2) {
            this.f13363c = f2;
            this.f13364d = ((float) this.f13362b) * f2;
        }
    }
}
