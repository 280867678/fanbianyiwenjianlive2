package tencent.p620t7;

import java.util.Objects;

/* compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* renamed from: tencent.t7.t */
/* loaded from: classes.dex */
public final class RunnableC5427t implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ AbstractC5415h f20559a;

    /* renamed from: b */
    public final /* synthetic */ C5428u f20560b;

    public RunnableC5427t(C5428u uVar, AbstractC5415h hVar) {
        this.f20560b = uVar;
        this.f20559a = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f20560b.f20562b) {
            AbstractC5409d dVar = this.f20560b.f20563c;
            if (dVar != null) {
                Exception g = this.f20559a.mo3374g();
                Objects.requireNonNull(g, "null reference");
                dVar.mo3364c(g);
            }
        }
    }
}
