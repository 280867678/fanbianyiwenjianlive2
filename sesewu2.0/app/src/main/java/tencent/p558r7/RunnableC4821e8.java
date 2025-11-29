package tencent.p558r7;

import android.os.RemoteException;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.e8 */
/* loaded from: classes.dex */
public final class RunnableC4821e8 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ AtomicReference f18814a;

    /* renamed from: b */
    public final /* synthetic */ C4991sa f18815b;

    /* renamed from: c */
    public final /* synthetic */ C4773a9 f18816c;

    public RunnableC4821e8(C4773a9 a9Var, AtomicReference atomicReference, C4991sa saVar) {
        this.f18816c = a9Var;
        this.f18814a = atomicReference;
        this.f18815b = saVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        synchronized (this.f18814a) {
            try {
            } catch (RemoteException e) {
                this.f18816c.f18755a.mo4174d().f19578f.m3908b("Failed to get app instance id", e);
                atomicReference = this.f18814a;
            }
            if (!this.f18816c.f18755a.m4158t().m4050p().m4186e(EnumC4848h.ANALYTICS_STORAGE)) {
                this.f18816c.f18755a.mo4174d().f19583k.m3909a("Analytics storage consent denied; will not get app instance id");
                this.f18816c.f18755a.m4156v().f19062g.set(null);
                this.f18816c.f18755a.m4158t().f19215g.m4054b(null);
                this.f18814a.set(null);
                this.f18814a.notify();
                return;
            }
            C4773a9 a9Var = this.f18816c;
            AbstractC4960q3 q3Var = a9Var.f18670d;
            if (q3Var == null) {
                a9Var.f18755a.mo4174d().f19578f.m3909a("Failed to get app instance id");
                this.f18814a.notify();
                return;
            }
            Objects.requireNonNull(this.f18815b, "null reference");
            this.f18814a.set(q3Var.mo3962q(this.f18815b));
            String str = (String) this.f18814a.get();
            if (str != null) {
                this.f18816c.f18755a.m4156v().f19062g.set(str);
                this.f18816c.f18755a.m4158t().f19215g.m4054b(str);
            }
            this.f18816c.m4346s();
            atomicReference = this.f18814a;
            atomicReference.notify();
        }
    }
}
