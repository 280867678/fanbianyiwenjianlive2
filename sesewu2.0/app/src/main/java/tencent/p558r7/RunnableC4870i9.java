package tencent.p558r7;

import java.util.Objects;
import tencent.p279i7.C2384c;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.i9 */
/* loaded from: classes.dex */
public final class RunnableC4870i9 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ long f18980a;

    /* renamed from: b */
    public final /* synthetic */ C4966q9 f18981b;

    public RunnableC4870i9(C4966q9 q9Var, long j) {
        this.f18981b = q9Var;
        this.f18980a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4966q9 q9Var = this.f18981b;
        long j = this.f18980a;
        q9Var.mo4266h();
        q9Var.m3954l();
        q9Var.f18755a.mo4174d().f19586n.m3908b("Activity resumed, time", Long.valueOf(j));
        if (q9Var.f18755a.f18955g.m4239x() || q9Var.f18755a.m4158t().f19225q.m4179b()) {
            C4942o9 o9Var = q9Var.f19324e;
            o9Var.f19274d.mo4266h();
            o9Var.f19273c.m4043a();
            o9Var.f19271a = j;
            o9Var.f19272b = j;
        }
        C4918m9 m9Var = q9Var.f19325f;
        m9Var.f19109b.mo4266h();
        RunnableC4906l9 l9Var = m9Var.f19108a;
        if (l9Var != null) {
            m9Var.f19109b.f19322c.removeCallbacks(l9Var);
        }
        m9Var.f19109b.f18755a.m4158t().f19225q.m4180a(false);
        C4954p9 p9Var = q9Var.f19323d;
        p9Var.f19300a.mo4266h();
        if (p9Var.f19300a.f18755a.m4171g()) {
            Objects.requireNonNull((C2384c) p9Var.f19300a.f18755a.f18962n);
            p9Var.m3973b(System.currentTimeMillis(), false);
        }
    }
}
