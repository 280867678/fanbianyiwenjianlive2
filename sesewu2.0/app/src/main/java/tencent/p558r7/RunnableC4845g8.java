package tencent.p558r7;

import android.os.RemoteException;
import java.util.Objects;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.g8 */
/* loaded from: classes.dex */
public final class RunnableC4845g8 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C4991sa f18870a;

    /* renamed from: b */
    public final /* synthetic */ C4773a9 f18871b;

    public RunnableC4845g8(C4773a9 a9Var, C4991sa saVar) {
        this.f18871b = a9Var;
        this.f18870a = saVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4773a9 a9Var = this.f18871b;
        AbstractC4960q3 q3Var = a9Var.f18670d;
        if (q3Var == null) {
            a9Var.f18755a.mo4174d().f19578f.m3909a("Discarding data. Failed to send app launch");
            return;
        }
        try {
            Objects.requireNonNull(this.f18870a, "null reference");
            q3Var.mo3959u(this.f18870a);
            this.f18871b.f18755a.m4160r().m3933n();
            this.f18871b.m4353l(q3Var, null, this.f18870a);
            this.f18871b.m4346s();
        } catch (RemoteException e) {
            this.f18871b.f18755a.mo4174d().f19578f.m3908b("Failed to send app launch to the service", e);
        }
    }
}
