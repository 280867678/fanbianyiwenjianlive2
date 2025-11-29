package p067e.p170j.p171a.p172a.p175j0;

/* renamed from: e.j.a.a.j0.a */
/* loaded from: classes.dex */
public abstract class Buffer {

    /* renamed from: b */
    public int f13645b;

    /* renamed from: b */
    public void mo6962b() {
        this.f13645b = 0;
    }

    /* renamed from: c */
    public final boolean m8523c() {
        return m8520d(Integer.MIN_VALUE);
    }

    /* renamed from: d */
    public final boolean m8521d() {
        return m8520d(4);
    }

    /* renamed from: e */
    public final boolean m8519e() {
        return m8520d(1);
    }

    /* renamed from: b */
    public final void m8524b(int i) {
        this.f13645b = i | this.f13645b;
    }

    /* renamed from: c */
    public final void m8522c(int i) {
        this.f13645b = (i ^ (-1)) & this.f13645b;
    }

    /* renamed from: d */
    public final boolean m8520d(int i) {
        return (this.f13645b & i) == i;
    }

    /* renamed from: e */
    public final void m8518e(int i) {
        this.f13645b = i;
    }
}
