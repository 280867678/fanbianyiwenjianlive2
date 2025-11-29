package tencent.p558r7;

import android.os.Bundle;
import android.os.RemoteException;
import java.util.Objects;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.i8 */
/* loaded from: classes.dex */
public final class RunnableC4869i8 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C4991sa f18977a;

    /* renamed from: b */
    public final /* synthetic */ Bundle f18978b;

    /* renamed from: c */
    public final /* synthetic */ C4773a9 f18979c;

    public RunnableC4869i8(C4773a9 a9Var, C4991sa saVar, Bundle bundle) {
        this.f18979c = a9Var;
        this.f18977a = saVar;
        this.f18978b = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4773a9 a9Var = this.f18979c;
        AbstractC4960q3 q3Var = a9Var.f18670d;
        if (q3Var == null) {
            a9Var.f18755a.mo4174d().f19578f.m3909a("Failed to send default event parameters to service");
            return;
        }
        try {
            Objects.requireNonNull(this.f18977a, "null reference");
            q3Var.mo3967j(this.f18978b, this.f18977a);
        } catch (RemoteException e) {
            this.f18979c.f18755a.mo4174d().f19578f.m3908b("Failed to send default event parameters to service", e);
        }
    }
}
