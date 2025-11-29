package pl.droidsonroids.gif;

/* compiled from: ConditionVariable.java */
/* loaded from: classes.dex */
class c {

    /* renamed from: a  reason: collision with root package name */
    private volatile boolean f13168a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void a(boolean z) {
        if (z) {
            c();
        } else {
            b();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void b() {
        this.f13168a = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void c() {
        boolean z = this.f13168a;
        this.f13168a = true;
        if (!z) {
            notify();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void a() throws InterruptedException {
        while (!this.f13168a) {
            wait();
        }
    }
}
