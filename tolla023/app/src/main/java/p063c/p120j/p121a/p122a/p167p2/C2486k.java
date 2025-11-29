package p063c.p120j.p121a.p122a.p167p2;

/* renamed from: c.j.a.a.p2.k */
/* loaded from: classes.dex */
public class C2486k {

    /* renamed from: a */
    private final AbstractC2476h f10478a;

    /* renamed from: b */
    private boolean f10479b;

    public C2486k() {
        this(AbstractC2476h.f10460a);
    }

    public C2486k(AbstractC2476h abstractC2476h) {
        this.f10478a = abstractC2476h;
    }

    /* renamed from: a */
    public synchronized void m18515a() {
        while (!this.f10479b) {
            wait();
        }
    }

    /* renamed from: b */
    public synchronized boolean m18514b() {
        boolean z;
        z = this.f10479b;
        this.f10479b = false;
        return z;
    }

    /* renamed from: c */
    public synchronized boolean m18513c() {
        return this.f10479b;
    }

    /* renamed from: d */
    public synchronized boolean m18512d() {
        if (this.f10479b) {
            return false;
        }
        this.f10479b = true;
        notifyAll();
        return true;
    }
}
