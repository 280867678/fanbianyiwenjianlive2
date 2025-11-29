package tencent.p620t7;

/* compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* renamed from: tencent.t7.r */
/* loaded from: classes.dex */
public final class RunnableC5425r implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C5426s f20555a;

    public RunnableC5425r(C5426s sVar) {
        this.f20555a = sVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f20555a.f20557b) {
            AbstractC5407c cVar = this.f20555a.f20558c;
            if (cVar != null) {
                cVar.mo3365a();
            }
        }
    }
}
