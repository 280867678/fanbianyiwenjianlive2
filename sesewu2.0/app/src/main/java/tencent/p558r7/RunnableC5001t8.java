package tencent.p558r7;

import java.util.Objects;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.t8 */
/* loaded from: classes.dex */
public final class RunnableC5001t8 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ AbstractC4960q3 f19444a;

    /* renamed from: b */
    public final /* synthetic */ ServiceConnectionC5073z8 f19445b;

    public RunnableC5001t8(ServiceConnectionC5073z8 z8Var, AbstractC4960q3 q3Var) {
        this.f19445b = z8Var;
        this.f19444a = q3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f19445b) {
            this.f19445b.f19600a = false;
            if (!this.f19445b.f19602c.m4351n()) {
                this.f19445b.f19602c.f18755a.mo4174d().f19586n.m3909a("Connected to service");
                C4773a9 a9Var = this.f19445b.f19602c;
                AbstractC4960q3 q3Var = this.f19444a;
                a9Var.mo4266h();
                Objects.requireNonNull(q3Var, "null reference");
                a9Var.f18670d = q3Var;
                a9Var.m4346s();
                a9Var.m4347r();
            }
        }
    }
}
