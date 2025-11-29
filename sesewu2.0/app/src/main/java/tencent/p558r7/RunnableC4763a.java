package tencent.p558r7;

import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.a */
/* loaded from: classes.dex */
public final class RunnableC4763a implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ String f18631a;

    /* renamed from: b */
    public final /* synthetic */ long f18632b;

    /* renamed from: c */
    public final /* synthetic */ C4791c2 f18633c;

    public RunnableC4763a(C4791c2 c2Var, String str, long j) {
        this.f18633c = c2Var;
        this.f18631a = str;
        this.f18632b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4791c2 c2Var = this.f18633c;
        String str = this.f18631a;
        long j = this.f18632b;
        c2Var.mo4266h();
        C5817h0.m2436n(str);
        if (c2Var.f18750c.isEmpty()) {
            c2Var.f18751d = j;
        }
        Integer num = (Integer) c2Var.f18750c.get(str);
        if (num != null) {
            c2Var.f18750c.put(str, Integer.valueOf(num.intValue() + 1));
        } else if (c2Var.f18750c.size() >= 100) {
            c2Var.f18755a.mo4174d().f19581i.m3909a("Too many ads visible");
        } else {
            c2Var.f18750c.put(str, 1);
            c2Var.f18749b.put(str, Long.valueOf(j));
        }
    }
}
