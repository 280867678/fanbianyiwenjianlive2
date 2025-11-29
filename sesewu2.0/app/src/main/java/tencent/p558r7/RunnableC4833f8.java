package tencent.p558r7;

import android.os.RemoteException;
import java.util.Objects;
import tencent.p465o7.AbstractC3698c1;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.f8 */
/* loaded from: classes.dex */
public final class RunnableC4833f8 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C4991sa f18844a;

    /* renamed from: b */
    public final /* synthetic */ AbstractC3698c1 f18845b;

    /* renamed from: c */
    public final /* synthetic */ C4773a9 f18846c;

    public RunnableC4833f8(C4773a9 a9Var, C4991sa saVar, AbstractC3698c1 c1Var) {
        this.f18846c = a9Var;
        this.f18844a = saVar;
        this.f18845b = c1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4866i5 i5Var;
        String str = null;
        try {
            try {
                if (!this.f18846c.f18755a.m4158t().m4050p().m4186e(EnumC4848h.ANALYTICS_STORAGE)) {
                    this.f18846c.f18755a.mo4174d().f19583k.m3909a("Analytics storage consent denied; will not get app instance id");
                    this.f18846c.f18755a.m4156v().f19062g.set(null);
                    this.f18846c.f18755a.m4158t().f19215g.m4054b(null);
                    i5Var = this.f18846c.f18755a;
                } else {
                    C4773a9 a9Var = this.f18846c;
                    AbstractC4960q3 q3Var = a9Var.f18670d;
                    if (q3Var == null) {
                        a9Var.f18755a.mo4174d().f19578f.m3909a("Failed to get app instance id");
                        i5Var = this.f18846c.f18755a;
                    } else {
                        Objects.requireNonNull(this.f18844a, "null reference");
                        str = q3Var.mo3962q(this.f18844a);
                        if (str != null) {
                            this.f18846c.f18755a.m4156v().f19062g.set(str);
                            this.f18846c.f18755a.m4158t().f19215g.m4054b(str);
                        }
                        this.f18846c.m4346s();
                        i5Var = this.f18846c.f18755a;
                    }
                }
            } catch (RemoteException e) {
                this.f18846c.f18755a.mo4174d().f19578f.m3908b("Failed to get app instance id", e);
                i5Var = this.f18846c.f18755a;
            }
            i5Var.m4178A().m4030I(this.f18845b, str);
        } catch (Throwable th) {
            this.f18846c.f18755a.m4178A().m4030I(this.f18845b, null);
            throw th;
        }
    }
}
