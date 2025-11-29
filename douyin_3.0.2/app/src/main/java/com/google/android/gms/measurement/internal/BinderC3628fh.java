package com.google.android.gms.measurement.internal;

import android.os.Binder;
import android.text.TextUtils;
import androidx.annotation.BinderThread;
import androidx.annotation.Nullable;
import com.google.android.gms.common.C2777g;
import com.google.android.gms.common.C2778h;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.util.C2946ab;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutionException;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.fh */
/* loaded from: classes.dex */
public final class BinderC3628fh extends AbstractBinderC3584dr {

    /* renamed from: a */
    private final C3740jl f20986a;

    /* renamed from: b */
    private Boolean f20987b;
    @Nullable

    /* renamed from: c */
    private String f20988c;

    public BinderC3628fh(C3740jl jlVar) {
        this(jlVar, null);
    }

    private BinderC3628fh(C3740jl jlVar, @Nullable String str) {
        C2793aa.m19050a(jlVar);
        this.f20986a = jlVar;
        this.f20988c = null;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3581do
    @BinderThread
    /* renamed from: b */
    public final void mo16223b(zzm zzmVar) {
        m16222b(zzmVar, false);
        m16230a(new RunnableC3627fg(this, zzmVar));
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3581do
    @BinderThread
    /* renamed from: a */
    public final void mo16238a(zzan zzanVar, zzm zzmVar) {
        C2793aa.m19050a(zzanVar);
        m16222b(zzmVar, false);
        m16230a(new RunnableC3636fp(this, zzanVar, zzmVar));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    /* renamed from: b */
    public final zzan m16224b(zzan zzanVar, zzm zzmVar) {
        boolean z = false;
        if (!(!"_cmp".equals(zzanVar.f21508a) || zzanVar.f21509b == null || zzanVar.f21509b.m15661a() == 0)) {
            String d = zzanVar.f21509b.m15655d("_cis");
            if (!TextUtils.isEmpty(d) && (("referrer broadcast".equals(d) || "referrer API".equals(d)) && this.f20986a.m15990b().m15812j(zzmVar.f21520a))) {
                z = true;
            }
        }
        if (!z) {
            return zzanVar;
        }
        this.f20986a.mo15690D_().m16433v().m16428a("Event has been filtered ", zzanVar.toString());
        return new zzan("_cmpx", zzanVar.f21509b, zzanVar.f21510c, zzanVar.f21511d);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3581do
    @BinderThread
    /* renamed from: a */
    public final void mo16236a(zzan zzanVar, String str, String str2) {
        C2793aa.m19050a(zzanVar);
        C2793aa.m19048a(str);
        m16225a(str, true);
        m16230a(new RunnableC3635fo(this, zzanVar, str));
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3581do
    @BinderThread
    /* renamed from: a */
    public final byte[] mo16237a(zzan zzanVar, String str) {
        C2793aa.m19048a(str);
        C2793aa.m19050a(zzanVar);
        m16225a(str, true);
        this.f20986a.mo15690D_().m16432w().m16428a("Log and bundle. event", this.f20986a.m15973i().m16456a(zzanVar.f21508a));
        long c = this.f20986a.mo15663l().mo18444c() / 1000000;
        try {
            byte[] bArr = (byte[]) this.f20986a.mo15689E_().m16355b(new CallableC3638fr(this, zzanVar, str)).get();
            if (bArr == null) {
                this.f20986a.mo15690D_().m16450J_().m16428a("Log and bundle returned null. appId", C3589dw.m16443a(str));
                bArr = new byte[0];
            }
            this.f20986a.mo15690D_().m16432w().m16426a("Log and bundle processed. event, size, time_ms", this.f20986a.m15973i().m16456a(zzanVar.f21508a), Integer.valueOf(bArr.length), Long.valueOf((this.f20986a.mo15663l().mo18444c() / 1000000) - c));
            return bArr;
        } catch (InterruptedException | ExecutionException e) {
            this.f20986a.mo15690D_().m16450J_().m16426a("Failed to log and bundle. appId, event, error", C3589dw.m16443a(str), this.f20986a.m15973i().m16456a(zzanVar.f21508a), e);
            return null;
        }
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3581do
    @BinderThread
    /* renamed from: a */
    public final void mo16235a(zzkj zzkjVar, zzm zzmVar) {
        C2793aa.m19050a(zzkjVar);
        m16222b(zzmVar, false);
        m16230a(new RunnableC3637fq(this, zzkjVar, zzmVar));
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3581do
    @BinderThread
    /* renamed from: a */
    public final List<zzkj> mo16233a(zzm zzmVar, boolean z) {
        m16222b(zzmVar, false);
        try {
            List<C3749jt> list = (List) this.f20986a.mo15689E_().m16360a(new CallableC3640ft(this, zzmVar)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (C3749jt jtVar : list) {
                if (z || !C3748js.m15869e(jtVar.f21340c)) {
                    arrayList.add(new zzkj(jtVar));
                }
            }
            return arrayList;
        } catch (InterruptedException | ExecutionException e) {
            this.f20986a.mo15690D_().m16450J_().m16427a("Failed to get user attributes. appId", C3589dw.m16443a(zzmVar.f21520a), e);
            return null;
        }
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3581do
    @BinderThread
    /* renamed from: a */
    public final void mo16234a(zzm zzmVar) {
        m16222b(zzmVar, false);
        m16230a(new RunnableC3639fs(this, zzmVar));
    }

    @BinderThread
    /* renamed from: b */
    private final void m16222b(zzm zzmVar, boolean z) {
        C2793aa.m19050a(zzmVar);
        m16225a(zzmVar.f21520a, false);
        this.f20986a.m15972j().m15874c(zzmVar.f21521b, zzmVar.f21537r);
    }

    @BinderThread
    /* renamed from: a */
    private final void m16225a(String str, boolean z) {
        boolean z2;
        if (!TextUtils.isEmpty(str)) {
            if (z) {
                try {
                    if (this.f20987b == null) {
                        if (!"com.google.android.gms".equals(this.f20988c) && !C2946ab.m18514a(this.f20986a.mo15686H_(), Binder.getCallingUid()) && !C2778h.m19134a(this.f20986a.mo15686H_()).m19135a(Binder.getCallingUid())) {
                            z2 = false;
                            this.f20987b = Boolean.valueOf(z2);
                        }
                        z2 = true;
                        this.f20987b = Boolean.valueOf(z2);
                    }
                    if (this.f20987b.booleanValue()) {
                        return;
                    }
                } catch (SecurityException e) {
                    this.f20986a.mo15690D_().m16450J_().m16428a("Measurement Service called with invalid calling package. appId", C3589dw.m16443a(str));
                    throw e;
                }
            }
            if (this.f20988c == null && C2777g.m19156a(this.f20986a.mo15686H_(), Binder.getCallingUid(), str)) {
                this.f20988c = str;
            }
            if (!str.equals(this.f20988c)) {
                throw new SecurityException(String.format("Unknown calling package name '%s'.", str));
            }
            return;
        }
        this.f20986a.mo15690D_().m16450J_().m16429a("Measurement Service called without app package");
        throw new SecurityException("Measurement Service called without app package");
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3581do
    @BinderThread
    /* renamed from: a */
    public final void mo16240a(long j, String str, String str2, String str3) {
        m16230a(new RunnableC3642fv(this, str2, str3, str, j));
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3581do
    @BinderThread
    /* renamed from: c */
    public final String mo16221c(zzm zzmVar) {
        m16222b(zzmVar, false);
        return this.f20986a.m15978d(zzmVar);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3581do
    @BinderThread
    /* renamed from: a */
    public final void mo16231a(zzv zzvVar, zzm zzmVar) {
        C2793aa.m19050a(zzvVar);
        C2793aa.m19050a(zzvVar.f21544c);
        m16222b(zzmVar, false);
        zzv zzvVar2 = new zzv(zzvVar);
        zzvVar2.f21542a = zzmVar.f21520a;
        m16230a(new RunnableC3641fu(this, zzvVar2, zzmVar));
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3581do
    @BinderThread
    /* renamed from: a */
    public final void mo16232a(zzv zzvVar) {
        C2793aa.m19050a(zzvVar);
        C2793aa.m19050a(zzvVar.f21544c);
        m16225a(zzvVar.f21542a, true);
        m16230a(new RunnableC3630fj(this, new zzv(zzvVar)));
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3581do
    @BinderThread
    /* renamed from: a */
    public final List<zzkj> mo16226a(String str, String str2, boolean z, zzm zzmVar) {
        m16222b(zzmVar, false);
        try {
            List<C3749jt> list = (List) this.f20986a.mo15689E_().m16360a(new CallableC3629fi(this, zzmVar, str, str2)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (C3749jt jtVar : list) {
                if (z || !C3748js.m15869e(jtVar.f21340c)) {
                    arrayList.add(new zzkj(jtVar));
                }
            }
            return arrayList;
        } catch (InterruptedException | ExecutionException e) {
            this.f20986a.mo15690D_().m16450J_().m16427a("Failed to get user attributes. appId", C3589dw.m16443a(zzmVar.f21520a), e);
            return Collections.emptyList();
        }
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3581do
    @BinderThread
    /* renamed from: a */
    public final List<zzkj> mo16227a(String str, String str2, String str3, boolean z) {
        m16225a(str, true);
        try {
            List<C3749jt> list = (List) this.f20986a.mo15689E_().m16360a(new CallableC3632fl(this, str, str2, str3)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (C3749jt jtVar : list) {
                if (z || !C3748js.m15869e(jtVar.f21340c)) {
                    arrayList.add(new zzkj(jtVar));
                }
            }
            return arrayList;
        } catch (InterruptedException | ExecutionException e) {
            this.f20986a.mo15690D_().m16450J_().m16427a("Failed to get user attributes. appId", C3589dw.m16443a(str), e);
            return Collections.emptyList();
        }
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3581do
    @BinderThread
    /* renamed from: a */
    public final List<zzv> mo16229a(String str, String str2, zzm zzmVar) {
        m16222b(zzmVar, false);
        try {
            return (List) this.f20986a.mo15689E_().m16360a(new CallableC3631fk(this, zzmVar, str, str2)).get();
        } catch (InterruptedException | ExecutionException e) {
            this.f20986a.mo15690D_().m16450J_().m16428a("Failed to get conditional user properties", e);
            return Collections.emptyList();
        }
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3581do
    @BinderThread
    /* renamed from: a */
    public final List<zzv> mo16228a(String str, String str2, String str3) {
        m16225a(str, true);
        try {
            return (List) this.f20986a.mo15689E_().m16360a(new CallableC3634fn(this, str, str2, str3)).get();
        } catch (InterruptedException | ExecutionException e) {
            this.f20986a.mo15690D_().m16450J_().m16428a("Failed to get conditional user properties", e);
            return Collections.emptyList();
        }
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3581do
    @BinderThread
    /* renamed from: d */
    public final void mo16220d(zzm zzmVar) {
        m16225a(zzmVar.f21520a, false);
        m16230a(new RunnableC3633fm(this, zzmVar));
    }

    @VisibleForTesting
    /* renamed from: a */
    private final void m16230a(Runnable runnable) {
        C2793aa.m19050a(runnable);
        if (this.f20986a.mo15689E_().m16354c()) {
            runnable.run();
        } else {
            this.f20986a.mo15689E_().m16361a(runnable);
        }
    }
}
