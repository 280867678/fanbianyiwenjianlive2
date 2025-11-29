package com.google.android.gms.measurement.internal;

import android.os.Binder;
import android.text.TextUtils;
import androidx.annotation.BinderThread;
import androidx.annotation.Nullable;
import com.google.android.gms.common.C3140g;
import com.google.android.gms.common.C3141h;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.util.C3309ab;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutionException;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.fh */
/* loaded from: classes.dex */
public final class BinderC3991fh extends AbstractBinderC3947dr {

    /* renamed from: a */
    private final C4103jl f23012a;

    /* renamed from: b */
    private Boolean f23013b;
    @Nullable

    /* renamed from: c */
    private String f23014c;

    public BinderC3991fh(C4103jl jlVar) {
        this(jlVar, null);
    }

    private BinderC3991fh(C4103jl jlVar, @Nullable String str) {
        C3156aa.m21635a(jlVar);
        this.f23012a = jlVar;
        this.f23014c = null;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3944do
    @BinderThread
    /* renamed from: b */
    public final void mo18808b(zzm zzmVar) {
        m18807b(zzmVar, false);
        m18815a(new RunnableC3990fg(this, zzmVar));
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3944do
    @BinderThread
    /* renamed from: a */
    public final void mo18823a(zzan zzanVar, zzm zzmVar) {
        C3156aa.m21635a(zzanVar);
        m18807b(zzmVar, false);
        m18815a(new RunnableC3999fp(this, zzanVar, zzmVar));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    /* renamed from: b */
    public final zzan m18809b(zzan zzanVar, zzm zzmVar) {
        boolean z = false;
        if (!(!"_cmp".equals(zzanVar.f23534a) || zzanVar.f23535b == null || zzanVar.f23535b.m18246a() == 0)) {
            String d = zzanVar.f23535b.m18240d("_cis");
            if (!TextUtils.isEmpty(d) && (("referrer broadcast".equals(d) || "referrer API".equals(d)) && this.f23012a.m18575b().m18397j(zzmVar.f23546a))) {
                z = true;
            }
        }
        if (!z) {
            return zzanVar;
        }
        this.f23012a.mo18276C_().m19018v().m19013a("Event has been filtered ", zzanVar.toString());
        return new zzan("_cmpx", zzanVar.f23535b, zzanVar.f23536c, zzanVar.f23537d);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3944do
    @BinderThread
    /* renamed from: a */
    public final void mo18821a(zzan zzanVar, String str, String str2) {
        C3156aa.m21635a(zzanVar);
        C3156aa.m21633a(str);
        m18810a(str, true);
        m18815a(new RunnableC3998fo(this, zzanVar, str));
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3944do
    @BinderThread
    /* renamed from: a */
    public final byte[] mo18822a(zzan zzanVar, String str) {
        C3156aa.m21633a(str);
        C3156aa.m21635a(zzanVar);
        m18810a(str, true);
        this.f23012a.mo18276C_().m19017w().m19013a("Log and bundle. event", this.f23012a.m18558i().m19041a(zzanVar.f23534a));
        long c = this.f23012a.mo18249l().mo21029c() / 1000000;
        try {
            byte[] bArr = (byte[]) this.f23012a.mo18275D_().m18940b(new CallableC4001fr(this, zzanVar, str)).get();
            if (bArr == null) {
                this.f23012a.mo18276C_().m19035I_().m19013a("Log and bundle returned null. appId", C3952dw.m19028a(str));
                bArr = new byte[0];
            }
            this.f23012a.mo18276C_().m19017w().m19011a("Log and bundle processed. event, size, time_ms", this.f23012a.m18558i().m19041a(zzanVar.f23534a), Integer.valueOf(bArr.length), Long.valueOf((this.f23012a.mo18249l().mo21029c() / 1000000) - c));
            return bArr;
        } catch (InterruptedException | ExecutionException e) {
            this.f23012a.mo18276C_().m19035I_().m19011a("Failed to log and bundle. appId, event, error", C3952dw.m19028a(str), this.f23012a.m18558i().m19041a(zzanVar.f23534a), e);
            return null;
        }
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3944do
    @BinderThread
    /* renamed from: a */
    public final void mo18820a(zzkj zzkjVar, zzm zzmVar) {
        C3156aa.m21635a(zzkjVar);
        m18807b(zzmVar, false);
        m18815a(new RunnableC4000fq(this, zzkjVar, zzmVar));
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3944do
    @BinderThread
    /* renamed from: a */
    public final List<zzkj> mo18818a(zzm zzmVar, boolean z) {
        m18807b(zzmVar, false);
        try {
            List<C4112jt> list = (List) this.f23012a.mo18275D_().m18945a(new CallableC4003ft(this, zzmVar)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (C4112jt jtVar : list) {
                if (z || !C4111js.m18454e(jtVar.f23366c)) {
                    arrayList.add(new zzkj(jtVar));
                }
            }
            return arrayList;
        } catch (InterruptedException | ExecutionException e) {
            this.f23012a.mo18276C_().m19035I_().m19012a("Failed to get user attributes. appId", C3952dw.m19028a(zzmVar.f23546a), e);
            return null;
        }
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3944do
    @BinderThread
    /* renamed from: a */
    public final void mo18819a(zzm zzmVar) {
        m18807b(zzmVar, false);
        m18815a(new RunnableC4002fs(this, zzmVar));
    }

    @BinderThread
    /* renamed from: b */
    private final void m18807b(zzm zzmVar, boolean z) {
        C3156aa.m21635a(zzmVar);
        m18810a(zzmVar.f23546a, false);
        this.f23012a.m18557j().m18459c(zzmVar.f23547b, zzmVar.f23563r);
    }

    @BinderThread
    /* renamed from: a */
    private final void m18810a(String str, boolean z) {
        boolean z2;
        if (!TextUtils.isEmpty(str)) {
            if (z) {
                try {
                    if (this.f23013b == null) {
                        if (!"com.google.android.gms".equals(this.f23014c) && !C3309ab.m21099a(this.f23012a.mo18272G_(), Binder.getCallingUid()) && !C3141h.m21719a(this.f23012a.mo18272G_()).m21720a(Binder.getCallingUid())) {
                            z2 = false;
                            this.f23013b = Boolean.valueOf(z2);
                        }
                        z2 = true;
                        this.f23013b = Boolean.valueOf(z2);
                    }
                    if (this.f23013b.booleanValue()) {
                        return;
                    }
                } catch (SecurityException e) {
                    this.f23012a.mo18276C_().m19035I_().m19013a("Measurement Service called with invalid calling package. appId", C3952dw.m19028a(str));
                    throw e;
                }
            }
            if (this.f23014c == null && C3140g.m21741a(this.f23012a.mo18272G_(), Binder.getCallingUid(), str)) {
                this.f23014c = str;
            }
            if (!str.equals(this.f23014c)) {
                throw new SecurityException(String.format("Unknown calling package name '%s'.", str));
            }
            return;
        }
        this.f23012a.mo18276C_().m19035I_().m19014a("Measurement Service called without app package");
        throw new SecurityException("Measurement Service called without app package");
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3944do
    @BinderThread
    /* renamed from: a */
    public final void mo18825a(long j, String str, String str2, String str3) {
        m18815a(new RunnableC4005fv(this, str2, str3, str, j));
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3944do
    @BinderThread
    /* renamed from: c */
    public final String mo18806c(zzm zzmVar) {
        m18807b(zzmVar, false);
        return this.f23012a.m18563d(zzmVar);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3944do
    @BinderThread
    /* renamed from: a */
    public final void mo18816a(zzv zzvVar, zzm zzmVar) {
        C3156aa.m21635a(zzvVar);
        C3156aa.m21635a(zzvVar.f23570c);
        m18807b(zzmVar, false);
        zzv zzvVar2 = new zzv(zzvVar);
        zzvVar2.f23568a = zzmVar.f23546a;
        m18815a(new RunnableC4004fu(this, zzvVar2, zzmVar));
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3944do
    @BinderThread
    /* renamed from: a */
    public final void mo18817a(zzv zzvVar) {
        C3156aa.m21635a(zzvVar);
        C3156aa.m21635a(zzvVar.f23570c);
        m18810a(zzvVar.f23568a, true);
        m18815a(new RunnableC3993fj(this, new zzv(zzvVar)));
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3944do
    @BinderThread
    /* renamed from: a */
    public final List<zzkj> mo18811a(String str, String str2, boolean z, zzm zzmVar) {
        m18807b(zzmVar, false);
        try {
            List<C4112jt> list = (List) this.f23012a.mo18275D_().m18945a(new CallableC3992fi(this, zzmVar, str, str2)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (C4112jt jtVar : list) {
                if (z || !C4111js.m18454e(jtVar.f23366c)) {
                    arrayList.add(new zzkj(jtVar));
                }
            }
            return arrayList;
        } catch (InterruptedException | ExecutionException e) {
            this.f23012a.mo18276C_().m19035I_().m19012a("Failed to get user attributes. appId", C3952dw.m19028a(zzmVar.f23546a), e);
            return Collections.emptyList();
        }
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3944do
    @BinderThread
    /* renamed from: a */
    public final List<zzkj> mo18812a(String str, String str2, String str3, boolean z) {
        m18810a(str, true);
        try {
            List<C4112jt> list = (List) this.f23012a.mo18275D_().m18945a(new CallableC3995fl(this, str, str2, str3)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (C4112jt jtVar : list) {
                if (z || !C4111js.m18454e(jtVar.f23366c)) {
                    arrayList.add(new zzkj(jtVar));
                }
            }
            return arrayList;
        } catch (InterruptedException | ExecutionException e) {
            this.f23012a.mo18276C_().m19035I_().m19012a("Failed to get user attributes. appId", C3952dw.m19028a(str), e);
            return Collections.emptyList();
        }
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3944do
    @BinderThread
    /* renamed from: a */
    public final List<zzv> mo18814a(String str, String str2, zzm zzmVar) {
        m18807b(zzmVar, false);
        try {
            return (List) this.f23012a.mo18275D_().m18945a(new CallableC3994fk(this, zzmVar, str, str2)).get();
        } catch (InterruptedException | ExecutionException e) {
            this.f23012a.mo18276C_().m19035I_().m19013a("Failed to get conditional user properties", e);
            return Collections.emptyList();
        }
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3944do
    @BinderThread
    /* renamed from: a */
    public final List<zzv> mo18813a(String str, String str2, String str3) {
        m18810a(str, true);
        try {
            return (List) this.f23012a.mo18275D_().m18945a(new CallableC3997fn(this, str, str2, str3)).get();
        } catch (InterruptedException | ExecutionException e) {
            this.f23012a.mo18276C_().m19035I_().m19013a("Failed to get conditional user properties", e);
            return Collections.emptyList();
        }
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3944do
    @BinderThread
    /* renamed from: d */
    public final void mo18805d(zzm zzmVar) {
        m18810a(zzmVar.f23546a, false);
        m18815a(new RunnableC3996fm(this, zzmVar));
    }

    @VisibleForTesting
    /* renamed from: a */
    private final void m18815a(Runnable runnable) {
        C3156aa.m21635a(runnable);
        if (this.f23012a.mo18275D_().m18939c()) {
            runnable.run();
        } else {
            this.f23012a.mo18275D_().m18946a(runnable);
        }
    }
}
