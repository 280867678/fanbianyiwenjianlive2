package e.j.a.a.w0;

/* compiled from: ConditionVariable.java */
/* loaded from: classes.dex */
public final class j {

    /* renamed from: a  reason: collision with root package name */
    public boolean f10869a;

    public synchronized void a() throws InterruptedException {
        while (!this.f10869a) {
            wait();
        }
    }

    public synchronized boolean b() {
        boolean z;
        z = this.f10869a;
        this.f10869a = false;
        return z;
    }

    public synchronized boolean c() {
        if (this.f10869a) {
            return false;
        }
        this.f10869a = true;
        notifyAll();
        return true;
    }
}
