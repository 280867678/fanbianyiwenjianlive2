package tencent.p558r7;

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.text.TextUtils;
import com.umeng.commonsdk.proguard.UMSysLocationCache;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import tencent.p090c7.C1259f;
import tencent.p090c7.C1260g;
import tencent.p279i7.C2384c;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.r7.b6 */
/* loaded from: classes.dex */
public final class BinderC4783b6 extends AbstractBinderC4948p3 {

    /* renamed from: a */
    public final C4859ha f18720a;

    /* renamed from: b */
    public Boolean f18721b;

    /* renamed from: c */
    public String f18722c = null;

    public BinderC4783b6(C4859ha haVar) {
        Objects.requireNonNull(haVar, "null reference");
        this.f18720a = haVar;
    }

    /* renamed from: B */
    public final void m4288B(Runnable runnable) {
        if (this.f18720a.mo4177a().m4260t()) {
            runnable.run();
        } else {
            this.f18720a.mo4177a().m4262r(runnable);
        }
    }

    /* renamed from: C */
    public final void m4287C(C4991sa saVar) {
        Objects.requireNonNull(saVar, "null reference");
        C5817h0.m2436n(saVar.f19403a);
        m4286D(saVar.f19403a, false);
        this.f18720a.m4213Q().m4028K(saVar.f19404b, saVar.f19419q);
    }

    /* renamed from: D */
    public final void m4286D(String str, boolean z) {
        boolean z2;
        if (!TextUtils.isEmpty(str)) {
            if (z) {
                try {
                    if (this.f18721b == null) {
                        if (!"com.google.android.gms".equals(this.f18722c) && !C5817h0.m2497P(this.f18720a.f18915l.f18949a, Binder.getCallingUid()) && !C1260g.m9497a(this.f18720a.f18915l.f18949a).m9496b(Binder.getCallingUid())) {
                            z2 = false;
                            this.f18721b = Boolean.valueOf(z2);
                        }
                        z2 = true;
                        this.f18721b = Boolean.valueOf(z2);
                    }
                    if (this.f18721b.booleanValue()) {
                        return;
                    }
                } catch (SecurityException e) {
                    this.f18720a.mo4174d().f19578f.m3908b("Measurement Service called with invalid calling package. appId", C5068z3.m3890t(str));
                    throw e;
                }
            }
            if (this.f18722c == null) {
                Context context = this.f18720a.f18915l.f18949a;
                int callingUid = Binder.getCallingUid();
                boolean z3 = C1259f.f6604a;
                if (C5817h0.m2450i0(context, callingUid, str)) {
                    this.f18722c = str;
                }
            }
            if (!str.equals(this.f18722c)) {
                throw new SecurityException(String.format("Unknown calling package name '%s'.", str));
            }
            return;
        }
        this.f18720a.mo4174d().f19578f.m3909a("Measurement Service called without app package");
        throw new SecurityException("Measurement Service called without app package");
    }

    @Override // tencent.p558r7.AbstractC4960q3
    /* renamed from: b */
    public final byte[] mo3970b(C5016v vVar, String str) {
        C5817h0.m2436n(str);
        Objects.requireNonNull(vVar, "null reference");
        m4286D(str, true);
        this.f18720a.mo4174d().f19585m.m3908b("Log and bundle. event", this.f18720a.f18915l.f18961m.m3923d(vVar.f19472a));
        Objects.requireNonNull((C2384c) this.f18720a.mo4172f());
        long nanoTime = System.nanoTime() / 1000000;
        C4830f5 a = this.f18720a.mo4177a();
        CallableC5022v5 v5Var = new CallableC5022v5(this, vVar, str);
        a.m4276k();
        C4806d5 d5Var = new C4806d5(a, v5Var, true);
        if (Thread.currentThread() == a.f18830c) {
            d5Var.run();
        } else {
            a.m4259u(d5Var);
        }
        try {
            byte[] bArr = (byte[]) d5Var.get();
            if (bArr == null) {
                this.f18720a.mo4174d().f19578f.m3908b("Log and bundle returned null. appId", C5068z3.m3890t(str));
                bArr = new byte[0];
            }
            Objects.requireNonNull((C2384c) this.f18720a.mo4172f());
            this.f18720a.mo4174d().f19585m.m3906d("Log and bundle processed. event, size, time_ms", this.f18720a.f18915l.f18961m.m3923d(vVar.f19472a), Integer.valueOf(bArr.length), Long.valueOf((System.nanoTime() / 1000000) - nanoTime));
            return bArr;
        } catch (InterruptedException | ExecutionException e) {
            this.f18720a.mo4174d().f19578f.m3906d("Failed to log and bundle. appId, event, error", C5068z3.m3890t(str), this.f18720a.f18915l.f18961m.m3923d(vVar.f19472a), e);
            return null;
        }
    }

    @Override // tencent.p558r7.AbstractC4960q3
    /* renamed from: c */
    public final void mo3969c(C4991sa saVar) {
        C5817h0.m2436n(saVar.f19403a);
        Objects.requireNonNull(saVar.f19424v, "null reference");
        RunnableC4986s5 s5Var = new RunnableC4986s5(this, saVar);
        if (this.f18720a.mo4177a().m4260t()) {
            s5Var.run();
        } else {
            this.f18720a.mo4177a().m4261s(s5Var);
        }
    }

    @Override // tencent.p558r7.AbstractC4960q3
    /* renamed from: h */
    public final void mo3968h(long j, String str, String str2, String str3) {
        m4288B(new RunnableC5070z5(this, str2, str3, str, j));
    }

    @Override // tencent.p558r7.AbstractC4960q3
    /* renamed from: j */
    public final void mo3967j(Bundle bundle, C4991sa saVar) {
        m4287C(saVar);
        String str = saVar.f19403a;
        Objects.requireNonNull(str, "null reference");
        m4288B(new RunnableC4878j5(this, str, bundle));
    }

    @Override // tencent.p558r7.AbstractC4960q3
    /* renamed from: k */
    public final List mo3966k(String str, String str2, boolean z, C4991sa saVar) {
        m4287C(saVar);
        String str3 = saVar.f19403a;
        Objects.requireNonNull(str3, "null reference");
        try {
            List<C4919ma> list = (List) ((FutureTask) this.f18720a.mo4177a().m4264p(new CallableC4914m5(this, str3, str, str2))).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (C4919ma maVar : list) {
                if (z || !C4943oa.m4017V(maVar.f19112c)) {
                    arrayList.add(new C4895ka(maVar));
                }
            }
            return arrayList;
        } catch (InterruptedException | ExecutionException e) {
            this.f18720a.mo4174d().f19578f.m3907c("Failed to query user properties. appId", C5068z3.m3890t(saVar.f19403a), e);
            return Collections.emptyList();
        }
    }

    @Override // tencent.p558r7.AbstractC4960q3
    /* renamed from: l */
    public final void mo3965l(C4788c cVar, C4991sa saVar) {
        Objects.requireNonNull(cVar, "null reference");
        Objects.requireNonNull(cVar.f18738c, "null reference");
        m4287C(saVar);
        C4788c cVar2 = new C4788c(cVar);
        cVar2.f18736a = saVar.f19403a;
        m4288B(new RunnableC4890k5(this, cVar2, saVar));
    }

    @Override // tencent.p558r7.AbstractC4960q3
    /* renamed from: m */
    public final List mo3964m(String str, String str2, String str3, boolean z) {
        m4286D(str, true);
        try {
            List<C4919ma> list = (List) ((FutureTask) this.f18720a.mo4177a().m4264p(new CallableC4926n5(this, str, str2, str3))).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (C4919ma maVar : list) {
                if (z || !C4943oa.m4017V(maVar.f19112c)) {
                    arrayList.add(new C4895ka(maVar));
                }
            }
            return arrayList;
        } catch (InterruptedException | ExecutionException e) {
            this.f18720a.mo4174d().f19578f.m3907c("Failed to get user properties as. appId", C5068z3.m3890t(str), e);
            return Collections.emptyList();
        }
    }

    @Override // tencent.p558r7.AbstractC4960q3
    /* renamed from: n */
    public final void mo3963n(C4991sa saVar) {
        C5817h0.m2436n(saVar.f19403a);
        m4286D(saVar.f19403a, false);
        m4288B(new RunnableC4962q5(this, saVar));
    }

    @Override // tencent.p558r7.AbstractC4960q3
    /* renamed from: q */
    public final String mo3962q(C4991sa saVar) {
        m4287C(saVar);
        C4859ha haVar = this.f18720a;
        try {
            return (String) ((FutureTask) haVar.mo4177a().m4264p(new CallableC4787ba(haVar, saVar))).get(UMSysLocationCache.f4302d, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            haVar.mo4174d().f19578f.m3907c("Failed to get app instance id. appId", C5068z3.m3890t(saVar.f19403a), e);
            return null;
        }
    }

    @Override // tencent.p558r7.AbstractC4960q3
    /* renamed from: r */
    public final void mo3961r(C5016v vVar, C4991sa saVar) {
        Objects.requireNonNull(vVar, "null reference");
        m4287C(saVar);
        m4288B(new RunnableC4998t5(this, vVar, saVar));
    }

    @Override // tencent.p558r7.AbstractC4960q3
    /* renamed from: t */
    public final List mo3960t(String str, String str2, String str3) {
        m4286D(str, true);
        try {
            return (List) ((FutureTask) this.f18720a.mo4177a().m4264p(new CallableC4950p5(this, str, str2, str3))).get();
        } catch (InterruptedException | ExecutionException e) {
            this.f18720a.mo4174d().f19578f.m3908b("Failed to get conditional user properties as", e);
            return Collections.emptyList();
        }
    }

    @Override // tencent.p558r7.AbstractC4960q3
    /* renamed from: u */
    public final void mo3959u(C4991sa saVar) {
        m4287C(saVar);
        m4288B(new RunnableC5058y5(this, saVar));
    }

    @Override // tencent.p558r7.AbstractC4960q3
    /* renamed from: v */
    public final List mo3958v(String str, String str2, C4991sa saVar) {
        m4287C(saVar);
        String str3 = saVar.f19403a;
        Objects.requireNonNull(str3, "null reference");
        try {
            return (List) ((FutureTask) this.f18720a.mo4177a().m4264p(new CallableC4938o5(this, str3, str, str2))).get();
        } catch (InterruptedException | ExecutionException e) {
            this.f18720a.mo4174d().f19578f.m3908b("Failed to get conditional user properties", e);
            return Collections.emptyList();
        }
    }

    @Override // tencent.p558r7.AbstractC4960q3
    /* renamed from: x */
    public final void mo3957x(C4991sa saVar) {
        m4287C(saVar);
        m4288B(new RunnableC4974r5(this, saVar));
    }

    @Override // tencent.p558r7.AbstractC4960q3
    /* renamed from: y */
    public final void mo3956y(C4895ka kaVar, C4991sa saVar) {
        Objects.requireNonNull(kaVar, "null reference");
        m4287C(saVar);
        m4288B(new RunnableC5034w5(this, kaVar, saVar));
    }
}
