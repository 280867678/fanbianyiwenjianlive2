package p067e.p170j.p171a.p172a.p219w0;

/* renamed from: e.j.a.a.w0.j */
/* loaded from: classes.dex */
public final class ConditionVariable {

    /* renamed from: a */
    public boolean f16433a;

    /* renamed from: a */
    public synchronized void m6216a() throws InterruptedException {
        while (!this.f16433a) {
            wait();
        }
    }

    /* renamed from: b */
    public synchronized boolean m6215b() {
        boolean z;
        z = this.f16433a;
        this.f16433a = false;
        return z;
    }

    /* renamed from: c */
    public synchronized boolean m6214c() {
        if (this.f16433a) {
            return false;
        }
        this.f16433a = true;
        notifyAll();
        return true;
    }
}
