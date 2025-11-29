package tencent.p558r7;

import android.text.TextUtils;
import java.util.Map;
import java.util.Objects;
import tencent.p465o7.C3681b;
import tencent.p465o7.C3696c;
import tencent.p465o7.C3923r1;
import tencent.p465o7.C3997w0;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.r7.t5 */
/* loaded from: classes.dex */
public final class RunnableC4998t5 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C5016v f19434a;

    /* renamed from: b */
    public final /* synthetic */ C4991sa f19435b;

    /* renamed from: c */
    public final /* synthetic */ BinderC4783b6 f19436c;

    public RunnableC4998t5(BinderC4783b6 b6Var, C5016v vVar, C4991sa saVar) {
        this.f19436c = b6Var;
        this.f19434a = vVar;
        this.f19435b = saVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4992t tVar;
        BinderC4783b6 b6Var = this.f19436c;
        C5016v vVar = this.f19434a;
        Objects.requireNonNull(b6Var);
        if (!(!"_cmp".equals(vVar.f19472a) || (tVar = vVar.f19473b) == null || tVar.f19427a.size() == 0)) {
            String string = vVar.f19473b.f19427a.getString("_cis");
            if ("referrer broadcast".equals(string) || "referrer API".equals(string)) {
                b6Var.f18720a.mo4174d().f19584l.m3908b("Event has been filtered ", vVar.toString());
                vVar = new C5016v("_cmpx", vVar.f19473b, vVar.f19474c, vVar.f19475d);
            }
        }
        BinderC4783b6 b6Var2 = this.f19436c;
        C4991sa saVar = this.f19435b;
        C4769a5 a5Var = b6Var2.f18720a.f18904a;
        C4859ha.m4221I(a5Var);
        if (!a5Var.m4366v(saVar.f19403a)) {
            b6Var2.f18720a.m4211b();
            b6Var2.f18720a.m4208i(vVar, saVar);
            return;
        }
        b6Var2.f18720a.mo4174d().f19586n.m3908b("EES config found for", saVar.f19403a);
        C4769a5 a5Var2 = b6Var2.f18720a.f18904a;
        C4859ha.m4221I(a5Var2);
        String str = saVar.f19403a;
        C3997w0 w0Var = TextUtils.isEmpty(str) ? null : (C3997w0) a5Var2.f18650j.m3253b(str);
        if (w0Var != null) {
            try {
                C4883ja jaVar = b6Var2.f18720a.f18910g;
                C4859ha.m4221I(jaVar);
                Map G = jaVar.m4142G(vVar.f19473b.m3940w(), true);
                String a = C4831f6.m4258a(vVar.f19472a);
                if (a == null) {
                    a = vVar.f19472a;
                }
                if (w0Var.m5606b(new C3681b(a, vVar.f19475d, G))) {
                    C3696c cVar = w0Var.f16120c;
                    if (!cVar.f15572b.equals(cVar.f15571a)) {
                        b6Var2.f18720a.mo4174d().f19586n.m3908b("EES edited event", vVar.f19472a);
                        C4883ja jaVar2 = b6Var2.f18720a.f18910g;
                        C4859ha.m4221I(jaVar2);
                        C5016v z = jaVar2.m4120z(w0Var.f16120c.f15572b);
                        b6Var2.f18720a.m4211b();
                        b6Var2.f18720a.m4208i(z, saVar);
                    } else {
                        b6Var2.f18720a.m4211b();
                        b6Var2.f18720a.m4208i(vVar, saVar);
                    }
                    if (!w0Var.f16120c.f15573c.isEmpty()) {
                        for (C3681b bVar : w0Var.f16120c.f15573c) {
                            b6Var2.f18720a.mo4174d().f19586n.m3908b("EES logging created event", bVar.f15516a);
                            C4883ja jaVar3 = b6Var2.f18720a.f18910g;
                            C4859ha.m4221I(jaVar3);
                            C5016v z2 = jaVar3.m4120z(bVar);
                            b6Var2.f18720a.m4211b();
                            b6Var2.f18720a.m4208i(z2, saVar);
                        }
                        return;
                    }
                    return;
                }
            } catch (C3923r1 unused) {
                b6Var2.f18720a.mo4174d().f19578f.m3907c("EES error. appId, eventName", saVar.f19404b, vVar.f19472a);
            }
            b6Var2.f18720a.mo4174d().f19586n.m3908b("EES was not applied to event", vVar.f19472a);
            b6Var2.f18720a.m4211b();
            b6Var2.f18720a.m4208i(vVar, saVar);
            return;
        }
        b6Var2.f18720a.mo4174d().f19586n.m3908b("EES not loaded for", saVar.f19403a);
        b6Var2.f18720a.m4211b();
        b6Var2.f18720a.m4208i(vVar, saVar);
    }
}
