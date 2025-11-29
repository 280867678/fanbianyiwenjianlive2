package tencent.p558r7;

import android.os.RemoteException;
import java.util.Objects;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.m8 */
/* loaded from: classes.dex */
public final class RunnableC4917m8 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C4991sa f19106a;

    /* renamed from: b */
    public final /* synthetic */ C4773a9 f19107b;

    public RunnableC4917m8(C4773a9 a9Var, C4991sa saVar) {
        this.f19107b = a9Var;
        this.f19106a = saVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4773a9 a9Var = this.f19107b;
        AbstractC4960q3 q3Var = a9Var.f18670d;
        if (q3Var == null) {
            a9Var.f18755a.mo4174d().f19578f.m3909a("Failed to send measurementEnabled to service");
            return;
        }
        try {
            Objects.requireNonNull(this.f19106a, "null reference");
            q3Var.mo3957x(this.f19106a);
            this.f19107b.m4346s();
        } catch (RemoteException e) {
            this.f19107b.f18755a.mo4174d().f19578f.m3908b("Failed to send measurementEnabled to the service", e);
        }
    }
}
