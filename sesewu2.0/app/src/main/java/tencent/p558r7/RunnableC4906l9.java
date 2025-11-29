package tencent.p558r7;

import android.os.Bundle;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.l9 */
/* loaded from: classes.dex */
public final class RunnableC4906l9 implements Runnable {

    /* renamed from: a */
    public final long f19073a;

    /* renamed from: b */
    public final long f19074b;

    /* renamed from: c */
    public final /* synthetic */ C4918m9 f19075c;

    public RunnableC4906l9(C4918m9 m9Var, long j, long j2) {
        this.f19075c = m9Var;
        this.f19073a = j;
        this.f19074b = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f19075c.f19109b.f18755a.mo4177a().m4262r(new Runnable() { // from class: tencent.r7.k9
            @Override // java.lang.Runnable
            public final void run() {
                RunnableC4906l9 l9Var = RunnableC4906l9.this;
                C4918m9 m9Var = l9Var.f19075c;
                long j = l9Var.f19073a;
                long j2 = l9Var.f19074b;
                m9Var.f19109b.mo4266h();
                m9Var.f19109b.f18755a.mo4174d().f19585m.m3909a("Application going to the background");
                m9Var.f19109b.f18755a.m4158t().f19225q.m4180a(true);
                Bundle bundle = new Bundle();
                if (!m9Var.f19109b.f18755a.f18955g.m4239x()) {
                    m9Var.f19109b.f19324e.f19273c.m4043a();
                    m9Var.f19109b.f19324e.m4039a(false, false, j2);
                }
                m9Var.f19109b.f18755a.m4156v().m4100q("auto", "_ab", j, bundle);
            }
        });
    }
}
