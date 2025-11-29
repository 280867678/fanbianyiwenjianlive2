package org1.greenrobot.eventbus;

/* renamed from: h.a.a.j */
/* loaded from: classes2.dex */
public final class PendingPostQueue {

    /* renamed from: a */
    public PendingPost f20975a;

    /* renamed from: b */
    public PendingPost f20976b;

    /* renamed from: a */
    public synchronized void m296a(PendingPost iVar) {
        try {
            if (iVar != null) {
                if (this.f20976b != null) {
                    this.f20976b.f20974c = iVar;
                    this.f20976b = iVar;
                } else if (this.f20975a == null) {
                    this.f20976b = iVar;
                    this.f20975a = iVar;
                } else {
                    throw new IllegalStateException("Head present, but no tail");
                }
                notifyAll();
            } else {
                throw new NullPointerException("null cannot be enqueued");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: a */
    public synchronized PendingPost m298a() {
        PendingPost iVar;
        iVar = this.f20975a;
        if (this.f20975a != null) {
            this.f20975a = this.f20975a.f20974c;
            if (this.f20975a == null) {
                this.f20976b = null;
            }
        }
        return iVar;
    }

    /* renamed from: a */
    public synchronized PendingPost m297a(int i) throws InterruptedException {
        if (this.f20975a == null) {
            wait(i);
        }
        return m298a();
    }
}
