package tencent.p558r7;

import android.os.RemoteException;
import java.util.Objects;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.n8 */
/* loaded from: classes.dex */
public final class RunnableC4929n8 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C4991sa f19244a;

    /* renamed from: b */
    public final /* synthetic */ C4773a9 f19245b;

    public RunnableC4929n8(C4773a9 a9Var, C4991sa saVar) {
        this.f19245b = a9Var;
        this.f19244a = saVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4773a9 a9Var = this.f19245b;
        AbstractC4960q3 q3Var = a9Var.f18670d;
        if (q3Var == null) {
            a9Var.f18755a.mo4174d().f19578f.m3909a("Failed to send consent settings to service");
            return;
        }
        try {
            Objects.requireNonNull(this.f19244a, "null reference");
            q3Var.mo3969c(this.f19244a);
            this.f19245b.m4346s();
        } catch (RemoteException e) {
            this.f19245b.f18755a.mo4174d().f19578f.m3908b("Failed to send consent settings to the service", e);
        }
    }
}
