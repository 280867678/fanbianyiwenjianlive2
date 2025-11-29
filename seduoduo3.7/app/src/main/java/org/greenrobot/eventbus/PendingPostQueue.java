package org.greenrobot.eventbus;

/* loaded from: classes3.dex */
public final class PendingPostQueue {

    /* renamed from: a */
    public PendingPost f44286a;

    /* renamed from: b */
    public PendingPost f44287b;

    /* renamed from: a */
    public synchronized void m389a(PendingPost pendingPost) {
        try {
            if (pendingPost != null) {
                if (this.f44287b != null) {
                    this.f44287b.f44285d = pendingPost;
                    this.f44287b = pendingPost;
                } else if (this.f44286a == null) {
                    this.f44287b = pendingPost;
                    this.f44286a = pendingPost;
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
    public synchronized PendingPost m391a() {
        PendingPost pendingPost;
        pendingPost = this.f44286a;
        if (this.f44286a != null) {
            this.f44286a = this.f44286a.f44285d;
            if (this.f44286a == null) {
                this.f44287b = null;
            }
        }
        return pendingPost;
    }

    /* renamed from: a */
    public synchronized PendingPost m390a(int i) throws InterruptedException {
        if (this.f44286a == null) {
            wait(i);
        }
        return m391a();
    }
}
