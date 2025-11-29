package tencent.p558r7;

import android.os.RemoteException;
import java.util.Objects;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.d8 */
/* loaded from: classes.dex */
public final class RunnableC4809d8 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C4991sa f18790a;

    /* renamed from: b */
    public final /* synthetic */ C4773a9 f18791b;

    public RunnableC4809d8(C4773a9 a9Var, C4991sa saVar) {
        this.f18791b = a9Var;
        this.f18790a = saVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4773a9 a9Var = this.f18791b;
        AbstractC4960q3 q3Var = a9Var.f18670d;
        if (q3Var == null) {
            a9Var.f18755a.mo4174d().f19578f.m3909a("Failed to reset data on the service: not connected to service");
            return;
        }
        try {
            Objects.requireNonNull(this.f18790a, "null reference");
            q3Var.mo3963n(this.f18790a);
        } catch (RemoteException e) {
            this.f18791b.f18755a.mo4174d().f19578f.m3908b("Failed to reset data on the service: remote exception", e);
        }
        this.f18791b.m4346s();
    }
}
