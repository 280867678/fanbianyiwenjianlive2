package p063c.p118i.p119a.p120a.p165p2;

/* renamed from: c.i.a.a.p2.k */
/* loaded from: classes.dex */
public class C2444k {

    /* renamed from: a */
    private final AbstractC2434h f10444a;

    /* renamed from: b */
    private boolean f10445b;

    public C2444k() {
        this(AbstractC2434h.f10426a);
    }

    public C2444k(AbstractC2434h abstractC2434h) {
        this.f10444a = abstractC2434h;
    }

    /* renamed from: a */
    public synchronized void mo8931a() {
        while (!this.f10445b) {
            wait();
        }
    }

    /* renamed from: b */
    public synchronized boolean mo8932b() {
        boolean z;
        z = this.f10445b;
        this.f10445b = false;
        return z;
    }

    /* renamed from: c */
    public synchronized boolean mo8933c() {
        return this.f10445b;
    }

    /* renamed from: d */
    public synchronized boolean mo8934d() {
        if (this.f10445b) {
            return false;
        }
        this.f10445b = true;
        notifyAll();
        return true;
    }
}
