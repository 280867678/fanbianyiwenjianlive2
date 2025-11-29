package tencent.p558r7;

import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.a0 */
/* loaded from: classes.dex */
public final class RunnableC4764a0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ String f18634a;

    /* renamed from: b */
    public final /* synthetic */ long f18635b;

    /* renamed from: c */
    public final /* synthetic */ C4791c2 f18636c;

    public RunnableC4764a0(C4791c2 c2Var, String str, long j) {
        this.f18636c = c2Var;
        this.f18634a = str;
        this.f18635b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4791c2 c2Var = this.f18636c;
        String str = this.f18634a;
        long j = this.f18635b;
        c2Var.mo4266h();
        C5817h0.m2436n(str);
        Integer num = (Integer) c2Var.f18750c.get(str);
        if (num != null) {
            C4988s7 o = c2Var.f18755a.m4154x().m4358o(false);
            int intValue = num.intValue() - 1;
            if (intValue == 0) {
                c2Var.f18750c.remove(str);
                Long l = (Long) c2Var.f18749b.get(str);
                if (l == null) {
                    c2Var.f18755a.mo4174d().f19578f.m3909a("First ad unit exposure time was never set");
                } else {
                    long longValue = l.longValue();
                    c2Var.f18749b.remove(str);
                    c2Var.m4281m(str, j - longValue, o);
                }
                if (c2Var.f18750c.isEmpty()) {
                    long j2 = c2Var.f18751d;
                    if (j2 == 0) {
                        c2Var.f18755a.mo4174d().f19578f.m3909a("First ad exposure time was never set");
                        return;
                    }
                    c2Var.m4282l(j - j2, o);
                    c2Var.f18751d = 0L;
                    return;
                }
                return;
            }
            c2Var.f18750c.put(str, Integer.valueOf(intValue));
            return;
        }
        c2Var.f18755a.mo4174d().f19578f.m3908b("Call to endAdUnitExposure for unknown ad unit id", str);
    }
}
