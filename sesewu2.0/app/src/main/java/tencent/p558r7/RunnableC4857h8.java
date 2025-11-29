package tencent.p558r7;

import android.os.RemoteException;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.h8 */
/* loaded from: classes.dex */
public final class RunnableC4857h8 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C4988s7 f18895a;

    /* renamed from: b */
    public final /* synthetic */ C4773a9 f18896b;

    public RunnableC4857h8(C4773a9 a9Var, C4988s7 s7Var) {
        this.f18896b = a9Var;
        this.f18895a = s7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4773a9 a9Var = this.f18896b;
        AbstractC4960q3 q3Var = a9Var.f18670d;
        if (q3Var == null) {
            a9Var.f18755a.mo4174d().f19578f.m3909a("Failed to send current screen to service");
            return;
        }
        try {
            C4988s7 s7Var = this.f18895a;
            if (s7Var == null) {
                q3Var.mo3968h(0L, null, null, a9Var.f18755a.f18949a.getPackageName());
            } else {
                q3Var.mo3968h(s7Var.f19392c, s7Var.f19390a, s7Var.f19391b, a9Var.f18755a.f18949a.getPackageName());
            }
            this.f18896b.m4346s();
        } catch (RemoteException e) {
            this.f18896b.f18755a.mo4174d().f19578f.m3908b("Failed to send current screen to the service", e);
        }
    }
}
