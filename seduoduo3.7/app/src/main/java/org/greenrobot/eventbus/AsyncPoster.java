package org.greenrobot.eventbus;

/* loaded from: classes3.dex */
public class AsyncPoster implements Runnable, Poster {

    /* renamed from: a */
    public final PendingPostQueue f44226a = new PendingPostQueue();

    /* renamed from: b */
    public final EventBus f44227b;

    public AsyncPoster(EventBus eventBus) {
        this.f44227b = eventBus;
    }

    @Override // org.greenrobot.eventbus.Poster
    /* renamed from: a */
    public void mo388a(Subscription subscription, Object obj) {
        this.f44226a.m389a(PendingPost.m392a(subscription, obj));
        this.f44227b.m408b().execute(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        PendingPost a = this.f44226a.m391a();
        if (a != null) {
            this.f44227b.m412a(a);
            return;
        }
        throw new IllegalStateException("No pending post available");
    }
}
