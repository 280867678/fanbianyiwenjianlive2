package tencent.p558r7;

import android.os.Bundle;
import java.util.Map;
import tencent.p643u.ArrayMap;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.c2 */
/* loaded from: classes.dex */
public final class C4791c2 extends C4804d3 {

    /* renamed from: d */
    public long f18751d;

    /* renamed from: c */
    public final Map f18750c = new ArrayMap();

    /* renamed from: b */
    public final Map f18749b = new ArrayMap();

    public C4791c2(C4866i5 i5Var) {
        super(i5Var);
    }

    /* renamed from: i */
    public final void m4285i(String str, long j) {
        if (str == null || str.length() == 0) {
            this.f18755a.mo4174d().f19578f.m3909a("Ad unit id must be a non-empty string");
        } else {
            this.f18755a.mo4177a().m4262r(new RunnableC4763a(this, str, j));
        }
    }

    /* renamed from: j */
    public final void m4284j(String str, long j) {
        if (str == null || str.length() == 0) {
            this.f18755a.mo4174d().f19578f.m3909a("Ad unit id must be a non-empty string");
        } else {
            this.f18755a.mo4177a().m4262r(new RunnableC4764a0(this, str, j));
        }
    }

    /* renamed from: k */
    public final void m4283k(long j) {
        C4988s7 o = this.f18755a.m4154x().m4358o(false);
        for (String str : this.f18749b.keySet()) {
            m4281m(str, j - ((Long) this.f18749b.get(str)).longValue(), o);
        }
        if (!this.f18749b.isEmpty()) {
            m4282l(j - this.f18751d, o);
        }
        m4280n(j);
    }

    /* renamed from: l */
    public final void m4282l(long j, C4988s7 s7Var) {
        if (s7Var == null) {
            this.f18755a.mo4174d().f19586n.m3909a("Not logging ad exposure. No active activity");
        } else if (j < 1000) {
            this.f18755a.mo4174d().f19586n.m3908b("Not logging ad exposure. Less than 1000 ms. exposure", Long.valueOf(j));
        } else {
            Bundle bundle = new Bundle();
            bundle.putLong("_xt", j);
            C4943oa.m3982x(s7Var, bundle, true);
            this.f18755a.m4156v().m4101p("am", "_xa", bundle);
        }
    }

    /* renamed from: m */
    public final void m4281m(String str, long j, C4988s7 s7Var) {
        if (s7Var == null) {
            this.f18755a.mo4174d().f19586n.m3909a("Not logging ad unit exposure. No active activity");
        } else if (j < 1000) {
            this.f18755a.mo4174d().f19586n.m3908b("Not logging ad unit exposure. Less than 1000 ms. exposure", Long.valueOf(j));
        } else {
            Bundle bundle = new Bundle();
            bundle.putString("_ai", str);
            bundle.putLong("_xt", j);
            C4943oa.m3982x(s7Var, bundle, true);
            this.f18755a.m4156v().m4101p("am", "_xu", bundle);
        }
    }

    /* renamed from: n */
    public final void m4280n(long j) {
        for (String str : this.f18749b.keySet()) {
            this.f18749b.put(str, Long.valueOf(j));
        }
        if (!this.f18749b.isEmpty()) {
            this.f18751d = j;
        }
    }
}
