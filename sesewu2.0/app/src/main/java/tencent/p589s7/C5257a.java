package tencent.p589s7;

import android.os.Bundle;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import tencent.p279i7.C2384c;
import tencent.p558r7.C4776b;
import tencent.p558r7.C4791c2;
import tencent.p558r7.C4836g;
import tencent.p558r7.C4866i5;
import tencent.p558r7.C4895ka;
import tencent.p558r7.C4904l7;
import tencent.p558r7.C4943oa;
import tencent.p558r7.C4988s7;
import tencent.p558r7.RunnableC5035w6;
import tencent.p558r7.RunnableC5071z6;
import tencent.p643u.ArrayMap;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.s7.a */
/* loaded from: classes.dex */
public final class C5257a extends AbstractC5259c {

    /* renamed from: a */
    public final C4866i5 f20130a;

    /* renamed from: b */
    public final C4904l7 f20131b;

    public C5257a(C4866i5 i5Var) {
        Objects.requireNonNull(i5Var, "null reference");
        this.f20130a = i5Var;
        this.f20131b = i5Var.m4156v();
    }

    @Override // tencent.p558r7.AbstractC4916m7
    /* renamed from: a */
    public final void mo3579a(String str) {
        C4791c2 n = this.f20130a.m4164n();
        Objects.requireNonNull((C2384c) this.f20130a.f18962n);
        n.m4285i(str, SystemClock.elapsedRealtime());
    }

    @Override // tencent.p558r7.AbstractC4916m7
    /* renamed from: b */
    public final String mo3578b() {
        return this.f20131b.m4109G();
    }

    @Override // tencent.p558r7.AbstractC4916m7
    /* renamed from: c */
    public final void mo3577c(String str, String str2, Bundle bundle) {
        this.f20130a.m4156v().m4105l(str, str2, bundle);
    }

    @Override // tencent.p558r7.AbstractC4916m7
    /* renamed from: d */
    public final long mo3576d() {
        return this.f20130a.m4178A().m3996o0();
    }

    @Override // tencent.p558r7.AbstractC4916m7
    /* renamed from: e */
    public final List mo3575e(String str, String str2) {
        C4904l7 l7Var = this.f20131b;
        if (l7Var.f18755a.mo4177a().m4260t()) {
            l7Var.f18755a.mo4174d().f19578f.m3909a("Cannot get conditional user properties from analytics worker thread");
            return new ArrayList(0);
        }
        C4776b bVar = l7Var.f18755a.f18954f;
        if (C4776b.m4335a()) {
            l7Var.f18755a.mo4174d().f19578f.m3909a("Cannot get conditional user properties from main thread");
            return new ArrayList(0);
        }
        AtomicReference atomicReference = new AtomicReference();
        l7Var.f18755a.mo4177a().m4265o(atomicReference, 5000L, "get conditional user properties", new RunnableC5035w6(l7Var, atomicReference, str, str2));
        List list = (List) atomicReference.get();
        if (list != null) {
            return C4943oa.m3985u(list);
        }
        l7Var.f18755a.mo4174d().f19578f.m3908b("Timed out waiting for get conditional user properties", null);
        return new ArrayList();
    }

    @Override // tencent.p558r7.AbstractC4916m7
    /* renamed from: f */
    public final Map mo3574f(String str, String str2, boolean z) {
        C4904l7 l7Var = this.f20131b;
        if (l7Var.f18755a.mo4177a().m4260t()) {
            l7Var.f18755a.mo4174d().f19578f.m3909a("Cannot get user properties from analytics worker thread");
            return Collections.emptyMap();
        }
        C4776b bVar = l7Var.f18755a.f18954f;
        if (C4776b.m4335a()) {
            l7Var.f18755a.mo4174d().f19578f.m3909a("Cannot get user properties from main thread");
            return Collections.emptyMap();
        }
        AtomicReference atomicReference = new AtomicReference();
        l7Var.f18755a.mo4177a().m4265o(atomicReference, 5000L, "get user properties", new RunnableC5071z6(l7Var, atomicReference, str, str2, z));
        List<C4895ka> list = (List) atomicReference.get();
        if (list == null) {
            l7Var.f18755a.mo4174d().f19578f.m3908b("Timed out waiting for handle get user properties, includeInternal", Boolean.valueOf(z));
            return Collections.emptyMap();
        }
        ArrayMap aVar = new ArrayMap(list.size());
        for (C4895ka kaVar : list) {
            Object w = kaVar.m4117w();
            if (w != null) {
                aVar.put(kaVar.f19040b, w);
            }
        }
        return aVar;
    }

    @Override // tencent.p558r7.AbstractC4916m7
    /* renamed from: g */
    public final void mo3573g(String str) {
        C4791c2 n = this.f20130a.m4164n();
        Objects.requireNonNull((C2384c) this.f20130a.f18962n);
        n.m4284j(str, SystemClock.elapsedRealtime());
    }

    @Override // tencent.p558r7.AbstractC4916m7
    /* renamed from: h */
    public final String mo3572h() {
        C4988s7 s7Var = this.f20131b.f18755a.m4154x().f18658c;
        if (s7Var != null) {
            return s7Var.f19391b;
        }
        return null;
    }

    @Override // tencent.p558r7.AbstractC4916m7
    /* renamed from: i */
    public final int mo3571i(String str) {
        C4904l7 l7Var = this.f20131b;
        Objects.requireNonNull(l7Var);
        C5817h0.m2436n(str);
        C4836g gVar = l7Var.f18755a.f18955g;
        return 25;
    }

    @Override // tencent.p558r7.AbstractC4916m7
    /* renamed from: j */
    public final String mo3570j() {
        C4988s7 s7Var = this.f20131b.f18755a.m4154x().f18658c;
        if (s7Var != null) {
            return s7Var.f19390a;
        }
        return null;
    }

    @Override // tencent.p558r7.AbstractC4916m7
    /* renamed from: k */
    public final void mo3569k(Bundle bundle) {
        C4904l7 l7Var = this.f20131b;
        Objects.requireNonNull((C2384c) l7Var.f18755a.f18962n);
        l7Var.m4095v(bundle, System.currentTimeMillis());
    }

    @Override // tencent.p558r7.AbstractC4916m7
    /* renamed from: l */
    public final String mo3568l() {
        return this.f20131b.m4109G();
    }

    @Override // tencent.p558r7.AbstractC4916m7
    /* renamed from: m */
    public final void mo3567m(String str, String str2, Bundle bundle) {
        this.f20131b.m4103n(str, str2, bundle);
    }
}
