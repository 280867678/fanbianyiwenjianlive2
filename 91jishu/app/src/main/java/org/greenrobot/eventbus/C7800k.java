package org.greenrobot.eventbus;

/* renamed from: org.greenrobot.eventbus.k */
/* loaded from: classes2.dex */
final class C7800k {

    /* renamed from: a */
    private C7799j f30784a;

    /* renamed from: b */
    private C7799j f30785b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void m150a(C7799j c7799j) {
        try {
            if (c7799j == null) {
                throw new NullPointerException("null cannot be enqueued");
            }
            C7799j c7799j2 = this.f30785b;
            if (c7799j2 != null) {
                c7799j2.f30783d = c7799j;
                this.f30785b = c7799j;
            } else if (this.f30784a != null) {
                throw new IllegalStateException("Head present, but no tail");
            } else {
                this.f30785b = c7799j;
                this.f30784a = c7799j;
            }
            notifyAll();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public synchronized C7799j m149b() {
        C7799j c7799j;
        c7799j = this.f30784a;
        if (c7799j != null) {
            C7799j c7799j2 = c7799j.f30783d;
            this.f30784a = c7799j2;
            if (c7799j2 == null) {
                this.f30785b = null;
            }
        }
        return c7799j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public synchronized C7799j m148c(int i) {
        if (this.f30784a == null) {
            wait(i);
        }
        return m149b();
    }
}
