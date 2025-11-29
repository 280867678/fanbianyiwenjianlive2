package org1.greenrobot.eventbus;

/* renamed from: h.a.a.a */
/* loaded from: classes2.dex */
public class AsyncPoster implements Runnable, Poster {

    /* renamed from: b */
    public final PendingPostQueue f20920b = new PendingPostQueue();

    /* renamed from: c */
    public final EventBus f20921c;

    public AsyncPoster(EventBus cVar) {
        this.f20921c = cVar;
    }

    @Override // p522h.p523a.p524a.Poster
    /* renamed from: a */
    public void mo295a(Subscription pVar, Object obj) {
        this.f20920b.m296a(PendingPost.m299a(pVar, obj));
        this.f20921c.m326a().execute(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        PendingPost a = this.f20920b.m298a();
        if (a != null) {
            this.f20921c.m325a(a);
            return;
        }
        throw new IllegalStateException("No pending post available");
    }
}
