package org.greenrobot.eventbus;

/* renamed from: org.greenrobot.eventbus.k */
/* loaded from: classes2.dex */
final class C8176k {

    /* renamed from: a */
    private C8175j f31682a;

    /* renamed from: b */
    private C8175j f31683b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void m150a(C8175j c8175j) {
        try {
            if (c8175j == null) {
                throw new NullPointerException("null cannot be enqueued");
            }
            C8175j c8175j2 = this.f31683b;
            if (c8175j2 != null) {
                c8175j2.f31681d = c8175j;
                this.f31683b = c8175j;
            } else if (this.f31682a != null) {
                throw new IllegalStateException("Head present, but no tail");
            } else {
                this.f31683b = c8175j;
                this.f31682a = c8175j;
            }
            notifyAll();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public synchronized C8175j m149b() {
        C8175j c8175j;
        c8175j = this.f31682a;
        if (c8175j != null) {
            C8175j c8175j2 = c8175j.f31681d;
            this.f31682a = c8175j2;
            if (c8175j2 == null) {
                this.f31683b = null;
            }
        }
        return c8175j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public synchronized C8175j m148c(int i) {
        if (this.f31682a == null) {
            wait(i);
        }
        return m149b();
    }
}
