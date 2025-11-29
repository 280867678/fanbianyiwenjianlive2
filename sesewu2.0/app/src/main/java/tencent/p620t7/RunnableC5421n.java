package tencent.p620t7;

/* compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* renamed from: tencent.t7.n */
/* loaded from: classes.dex */
public final class RunnableC5421n implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ AbstractC5415h f20545a;

    /* renamed from: b */
    public final /* synthetic */ C5422o f20546b;

    public RunnableC5421n(C5422o oVar, AbstractC5415h hVar) {
        this.f20546b = oVar;
        this.f20545a = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f20545a.mo3372i()) {
            this.f20546b.f20549c.m3383o();
            return;
        }
        try {
            this.f20546b.f20549c.m3384n(this.f20546b.f20548b.mo3388a(this.f20545a));
        } catch (C5413f e) {
            if (e.getCause() instanceof Exception) {
                this.f20546b.f20549c.m3385m((Exception) e.getCause());
            } else {
                this.f20546b.f20549c.m3385m(e);
            }
        } catch (Exception e2) {
            this.f20546b.f20549c.m3385m(e2);
        }
    }
}
