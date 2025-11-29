package org.greenrobot.eventbus;

/* renamed from: org.greenrobot.eventbus.k */
/* loaded from: classes2.dex */
final class C7773k {

    /* renamed from: a */
    private C7772j f27935a;

    /* renamed from: b */
    private C7772j f27936b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void mo26438a(C7772j c7772j) {
        try {
            if (c7772j == null) {
                throw new NullPointerException("null cannot be enqueued");
            }
            C7772j c7772j2 = this.f27936b;
            if (c7772j2 != null) {
                c7772j2.f27934d = c7772j;
                this.f27936b = c7772j;
            } else if (this.f27935a != null) {
                throw new IllegalStateException("Head present, but no tail");
            } else {
                this.f27936b = c7772j;
                this.f27935a = c7772j;
            }
            notifyAll();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public synchronized C7772j mo26439b() {
        C7772j c7772j;
        c7772j = this.f27935a;
        if (c7772j != null) {
            C7772j c7772j2 = c7772j.f27934d;
            this.f27935a = c7772j2;
            if (c7772j2 == null) {
                this.f27936b = null;
            }
        }
        return c7772j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public synchronized C7772j mo26440c(int i) {
        if (this.f27935a == null) {
            wait(i);
        }
        return mo26439b();
    }
}
