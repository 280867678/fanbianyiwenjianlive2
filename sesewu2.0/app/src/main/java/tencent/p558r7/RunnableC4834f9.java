package tencent.p558r7;

import java.util.ArrayList;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.r7.f9 */
/* loaded from: classes.dex */
public final class RunnableC4834f9 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C4859ha f18847a;

    /* renamed from: b */
    public final /* synthetic */ Runnable f18848b;

    public RunnableC4834f9(C4859ha haVar, Runnable runnable) {
        this.f18847a = haVar;
        this.f18848b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f18847a.m4211b();
        C4859ha haVar = this.f18847a;
        Runnable runnable = this.f18848b;
        haVar.mo4177a().mo4266h();
        if (haVar.f18919p == null) {
            haVar.f18919p = new ArrayList();
        }
        haVar.f18919p.add(runnable);
        this.f18847a.m4196u();
    }
}
