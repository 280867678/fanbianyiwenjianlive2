package tencent.p735wt;

/* renamed from: tencent.wt.a */
/* loaded from: classes.dex */
public class AsyncPoster implements Runnable, Poster {

    /* renamed from: a */
    public final PendingPostQueue f23947a = new PendingPostQueue();

    /* renamed from: b */
    public final C6308c f23948b;

    public AsyncPoster(C6308c cVar) {
        this.f23948b = cVar;
    }

    @Override // tencent.p735wt.Poster
    /* renamed from: a */
    public void mo1708a(Subscription qVar, Object obj) {
        this.f23947a.m1710a(PendingPost.m1711a(qVar, obj));
        this.f23948b.f23964j.execute(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        PendingPost b = this.f23947a.m1709b();
        if (b != null) {
            this.f23948b.m1724c(b);
            return;
        }
        throw new IllegalStateException("No pending post available");
    }
}
