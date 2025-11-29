package p063c.p118i.p119a.p120a.p165p2;

/* renamed from: c.i.a.a.p2.k */
/* loaded from: classes.dex */
public class C2462k {

    /* renamed from: a */
    private final AbstractC2452h f10450a;

    /* renamed from: b */
    private boolean f10451b;

    public C2462k() {
        this(AbstractC2452h.f10432a);
    }

    public C2462k(AbstractC2452h abstractC2452h) {
        this.f10450a = abstractC2452h;
    }

    /* renamed from: a */
    public synchronized void m17508a() {
        while (!this.f10451b) {
            wait();
        }
    }

    /* renamed from: b */
    public synchronized boolean m17507b() {
        boolean z;
        z = this.f10451b;
        this.f10451b = false;
        return z;
    }

    /* renamed from: c */
    public synchronized boolean m17506c() {
        return this.f10451b;
    }

    /* renamed from: d */
    public synchronized boolean m17505d() {
        if (this.f10451b) {
            return false;
        }
        this.f10451b = true;
        notifyAll();
        return true;
    }
}
