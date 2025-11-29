package tencent.p558r7;

import java.util.Objects;
import tencent.p279i7.C2384c;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.j9 */
/* loaded from: classes.dex */
public final class RunnableC4882j9 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ long f19004a;

    /* renamed from: b */
    public final /* synthetic */ C4966q9 f19005b;

    public RunnableC4882j9(C4966q9 q9Var, long j) {
        this.f19005b = q9Var;
        this.f19004a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4966q9 q9Var = this.f19005b;
        long j = this.f19004a;
        q9Var.mo4266h();
        q9Var.m3954l();
        q9Var.f18755a.mo4174d().f19586n.m3908b("Activity paused, time", Long.valueOf(j));
        C4918m9 m9Var = q9Var.f19325f;
        Objects.requireNonNull((C2384c) m9Var.f19109b.f18755a.f18962n);
        RunnableC4906l9 l9Var = new RunnableC4906l9(m9Var, System.currentTimeMillis(), j);
        m9Var.f19108a = l9Var;
        m9Var.f19109b.f19322c.postDelayed(l9Var, 2000L);
        if (q9Var.f18755a.f18955g.m4239x()) {
            q9Var.f19324e.f19273c.m4043a();
        }
    }
}
