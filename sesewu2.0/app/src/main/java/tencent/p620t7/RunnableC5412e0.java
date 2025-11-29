package tencent.p620t7;

import java.util.concurrent.Callable;

/* compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* renamed from: tencent.t7.e0 */
/* loaded from: classes.dex */
public final class RunnableC5412e0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C5410d0 f20531a;

    /* renamed from: b */
    public final /* synthetic */ Callable f20532b;

    public RunnableC5412e0(C5410d0 d0Var, Callable callable) {
        this.f20531a = d0Var;
        this.f20532b = callable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f20531a.m3384n(this.f20532b.call());
        } catch (Exception e) {
            this.f20531a.m3385m(e);
        } catch (Throwable th) {
            this.f20531a.m3385m(new RuntimeException(th));
        }
    }
}
