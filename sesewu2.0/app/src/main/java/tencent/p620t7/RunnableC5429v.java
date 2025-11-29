package tencent.p620t7;

/* compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* renamed from: tencent.t7.v */
/* loaded from: classes.dex */
public final class RunnableC5429v implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ AbstractC5415h f20564a;

    /* renamed from: b */
    public final /* synthetic */ C5430w f20565b;

    public RunnableC5429v(C5430w wVar, AbstractC5415h hVar) {
        this.f20565b = wVar;
        this.f20564a = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f20565b.f20567b) {
            AbstractC5411e<? super TResult> eVar = this.f20565b.f20568c;
            if (eVar != 0) {
                eVar.mo3363d(this.f20564a.mo3373h());
            }
        }
    }
}
