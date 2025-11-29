package com.google.android.gms.measurement.internal;

import android.os.Binder;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.BinderThread;
import androidx.annotation.Nullable;
import com.google.android.gms.common.GooglePlayServicesUtilLight;
import com.google.android.gms.common.GoogleSignatureVerifier;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.UidVerifier;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzmb;
import com.google.android.gms.internal.measurement.zznr;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutionException;

/* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
/* loaded from: classes.dex */
public final class zzgc extends zzeo {

    /* renamed from: a */
    public final zzkp f21550a;

    /* renamed from: b */
    public Boolean f21551b;
    @Nullable

    /* renamed from: c */
    public String f21552c;

    public zzgc(zzkp zzkpVar) {
        this(zzkpVar, null);
    }

    @Override // com.google.android.gms.measurement.internal.zzep
    @BinderThread
    /* renamed from: a */
    public final void mo22365a(zzar zzarVar, zzn zznVar) {
        Preconditions.m24858a(zzarVar);
        m22347b(zznVar, false);
        m22355a(new zzgp(this, zzarVar, zznVar));
    }

    @Override // com.google.android.gms.measurement.internal.zzep
    @BinderThread
    /* renamed from: b */
    public final void mo22348b(zzn zznVar) {
        m22347b(zznVar, false);
        m22355a(new zzge(this, zznVar));
    }

    @Override // com.google.android.gms.measurement.internal.zzep
    @BinderThread
    /* renamed from: c */
    public final void mo22346c(zzn zznVar) {
        if (zzmb.m23010a() && this.f21550a.m22083k().m21929a(zzat.f21155Sa)) {
            Preconditions.m24851b(zznVar.f21968a);
            Preconditions.m24858a(zznVar.f21990w);
            zzgm zzgmVar = new zzgm(this, zznVar);
            Preconditions.m24858a(zzgmVar);
            if (this.f21550a.mo22087g().m22435s()) {
                zzgmVar.run();
            } else {
                this.f21550a.mo22087g().m22441b(zzgmVar);
            }
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzep
    @BinderThread
    /* renamed from: d */
    public final String mo22345d(zzn zznVar) {
        m22347b(zznVar, false);
        return this.f21550a.m22091d(zznVar);
    }

    @Override // com.google.android.gms.measurement.internal.zzep
    @BinderThread
    /* renamed from: e */
    public final void mo22344e(zzn zznVar) {
        m22350a(zznVar.f21968a, false);
        m22355a(new zzgn(this, zznVar));
    }

    public zzgc(zzkp zzkpVar, @Nullable String str) {
        Preconditions.m24858a(zzkpVar);
        this.f21550a = zzkpVar;
        this.f21552c = null;
    }

    @VisibleForTesting
    /* renamed from: b */
    public final zzar m22349b(zzar zzarVar, zzn zznVar) {
        zzam zzamVar;
        boolean z = false;
        if (!(!"_cmp".equals(zzarVar.f21113a) || (zzamVar = zzarVar.f21114b) == null || zzamVar.m22740b() == 0)) {
            String d = zzarVar.f21114b.m22737d("_cis");
            if (!TextUtils.isEmpty(d) && (("referrer broadcast".equals(d) || "referrer API".equals(d)) && this.f21550a.m22083k().m21916e(zznVar.f21968a, zzat.f21156T))) {
                z = true;
            }
        }
        if (!z) {
            return zzarVar;
        }
        this.f21550a.mo22086h().m22570y().m22566a("Event has been filtered ", zzarVar.toString());
        return new zzar("_cmpx", zzarVar.f21114b, zzarVar.f21115c, zzarVar.f21116d);
    }

    @Override // com.google.android.gms.measurement.internal.zzep
    @BinderThread
    /* renamed from: a */
    public final void mo22363a(zzar zzarVar, String str, String str2) {
        Preconditions.m24858a(zzarVar);
        Preconditions.m24851b(str);
        m22350a(str, true);
        m22355a(new zzgo(this, zzarVar, str));
    }

    @Override // com.google.android.gms.measurement.internal.zzep
    @BinderThread
    /* renamed from: a */
    public final byte[] mo22364a(zzar zzarVar, String str) {
        Preconditions.m24851b(str);
        Preconditions.m24858a(zzarVar);
        m22350a(str, true);
        this.f21550a.mo22086h().m22569z().m22566a("Log and bundle. event", this.f21550a.m22075s().m22596a(zzarVar.f21113a));
        long c = this.f21550a.mo22132a().mo24755c() / 1000000;
        try {
            byte[] bArr = (byte[]) this.f21550a.mo22087g().m22440b(new zzgr(this, zzarVar, str)).get();
            if (bArr == null) {
                this.f21550a.mo22086h().m22576s().m22566a("Log and bundle returned null. appId", zzex.m22581a(str));
                bArr = new byte[0];
            }
            this.f21550a.mo22086h().m22569z().m22564a("Log and bundle processed. event, size, time_ms", this.f21550a.m22075s().m22596a(zzarVar.f21113a), Integer.valueOf(bArr.length), Long.valueOf((this.f21550a.mo22132a().mo24755c() / 1000000) - c));
            return bArr;
        } catch (InterruptedException | ExecutionException e) {
            this.f21550a.mo22086h().m22576s().m22564a("Failed to log and bundle. appId, event, error", zzex.m22581a(str), this.f21550a.m22075s().m22596a(zzarVar.f21113a), e);
            return null;
        }
    }

    @BinderThread
    /* renamed from: b */
    public final void m22347b(zzn zznVar, boolean z) {
        Preconditions.m24858a(zznVar);
        m22350a(zznVar.f21968a, false);
        this.f21550a.m22074t().m21995a(zznVar.f21969b, zznVar.f21985r, zznVar.f21989v);
    }

    @Override // com.google.android.gms.measurement.internal.zzep
    @BinderThread
    /* renamed from: a */
    public final void mo22361a(zzkw zzkwVar, zzn zznVar) {
        Preconditions.m24858a(zzkwVar);
        m22347b(zznVar, false);
        m22355a(new zzgq(this, zzkwVar, zznVar));
    }

    @Override // com.google.android.gms.measurement.internal.zzep
    @BinderThread
    /* renamed from: a */
    public final List<zzkw> mo22358a(zzn zznVar, boolean z) {
        m22347b(zznVar, false);
        try {
            List<zzky> list = (List) this.f21550a.mo22087g().m22445a(new zzgt(this, zznVar)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (zzky zzkyVar : list) {
                if (z || !zzkx.m21971d(zzkyVar.f21959c)) {
                    arrayList.add(new zzkw(zzkyVar));
                }
            }
            return arrayList;
        } catch (InterruptedException | ExecutionException e) {
            this.f21550a.mo22086h().m22576s().m22565a("Failed to get user properties. appId", zzex.m22581a(zznVar.f21968a), e);
            return null;
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzep
    @BinderThread
    /* renamed from: a */
    public final void mo22360a(zzn zznVar) {
        m22347b(zznVar, false);
        m22355a(new zzgs(this, zznVar));
    }

    @BinderThread
    /* renamed from: a */
    public final void m22350a(String str, boolean z) {
        boolean z2;
        if (!TextUtils.isEmpty(str)) {
            if (z) {
                try {
                    if (this.f21551b == null) {
                        if (!"com.google.android.gms".equals(this.f21552c) && !UidVerifier.m24733a(this.f21550a.mo22088f(), Binder.getCallingUid()) && !GoogleSignatureVerifier.m24966a(this.f21550a.mo22088f()).m24967a(Binder.getCallingUid())) {
                            z2 = false;
                            this.f21551b = Boolean.valueOf(z2);
                        }
                        z2 = true;
                        this.f21551b = Boolean.valueOf(z2);
                    }
                    if (this.f21551b.booleanValue()) {
                        return;
                    }
                } catch (SecurityException e) {
                    this.f21550a.mo22086h().m22576s().m22566a("Measurement Service called with invalid calling package. appId", zzex.m22581a(str));
                    throw e;
                }
            }
            if (this.f21552c == null && GooglePlayServicesUtilLight.m24975a(this.f21550a.mo22088f(), Binder.getCallingUid(), str)) {
                this.f21552c = str;
            }
            if (!str.equals(this.f21552c)) {
                throw new SecurityException(String.format("Unknown calling package name '%s'.", str));
            }
            return;
        }
        this.f21550a.mo22086h().m22576s().m22567a("Measurement Service called without app package");
        throw new SecurityException("Measurement Service called without app package");
    }

    @Override // com.google.android.gms.measurement.internal.zzep
    @BinderThread
    /* renamed from: a */
    public final void mo22367a(long j, String str, String str2, String str3) {
        m22355a(new zzgv(this, str2, str3, str, j));
    }

    @Override // com.google.android.gms.measurement.internal.zzep
    @BinderThread
    /* renamed from: a */
    public final void mo22366a(final Bundle bundle, final zzn zznVar) {
        if (zznr.m22941a() && this.f21550a.m22083k().m21929a(zzat.f21139Ka)) {
            m22347b(zznVar, false);
            m22355a(new Runnable(this, zznVar, bundle) { // from class: com.google.android.gms.measurement.internal.zzgf

                /* renamed from: a */
                public final zzgc f21557a;

                /* renamed from: b */
                public final zzn f21558b;

                /* renamed from: c */
                public final Bundle f21559c;

                {
                    this.f21557a = this;
                    this.f21558b = zznVar;
                    this.f21559c = bundle;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.f21557a.m22359a(this.f21558b, this.f21559c);
                }
            });
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzep
    @BinderThread
    /* renamed from: a */
    public final void mo22356a(zzw zzwVar, zzn zznVar) {
        Preconditions.m24858a(zzwVar);
        Preconditions.m24858a(zzwVar.f22023c);
        m22347b(zznVar, false);
        zzw zzwVar2 = new zzw(zzwVar);
        zzwVar2.f22021a = zznVar.f21968a;
        m22355a(new zzgh(this, zzwVar2, zznVar));
    }

    @Override // com.google.android.gms.measurement.internal.zzep
    @BinderThread
    /* renamed from: a */
    public final void mo22357a(zzw zzwVar) {
        Preconditions.m24858a(zzwVar);
        Preconditions.m24858a(zzwVar.f22023c);
        m22350a(zzwVar.f22021a, true);
        m22355a(new zzgg(this, new zzw(zzwVar)));
    }

    @Override // com.google.android.gms.measurement.internal.zzep
    @BinderThread
    /* renamed from: a */
    public final List<zzkw> mo22351a(String str, String str2, boolean z, zzn zznVar) {
        m22347b(zznVar, false);
        try {
            List<zzky> list = (List) this.f21550a.mo22087g().m22445a(new zzgj(this, zznVar, str, str2)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (zzky zzkyVar : list) {
                if (z || !zzkx.m21971d(zzkyVar.f21959c)) {
                    arrayList.add(new zzkw(zzkyVar));
                }
            }
            return arrayList;
        } catch (InterruptedException | ExecutionException e) {
            this.f21550a.mo22086h().m22576s().m22565a("Failed to query user properties. appId", zzex.m22581a(zznVar.f21968a), e);
            return Collections.emptyList();
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzep
    @BinderThread
    /* renamed from: a */
    public final List<zzkw> mo22352a(String str, String str2, String str3, boolean z) {
        m22350a(str, true);
        try {
            List<zzky> list = (List) this.f21550a.mo22087g().m22445a(new zzgi(this, str, str2, str3)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (zzky zzkyVar : list) {
                if (z || !zzkx.m21971d(zzkyVar.f21959c)) {
                    arrayList.add(new zzkw(zzkyVar));
                }
            }
            return arrayList;
        } catch (InterruptedException | ExecutionException e) {
            this.f21550a.mo22086h().m22576s().m22565a("Failed to get user properties as. appId", zzex.m22581a(str), e);
            return Collections.emptyList();
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzep
    @BinderThread
    /* renamed from: a */
    public final List<zzw> mo22354a(String str, String str2, zzn zznVar) {
        m22347b(zznVar, false);
        try {
            return (List) this.f21550a.mo22087g().m22445a(new zzgl(this, zznVar, str, str2)).get();
        } catch (InterruptedException | ExecutionException e) {
            this.f21550a.mo22086h().m22576s().m22566a("Failed to get conditional user properties", e);
            return Collections.emptyList();
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzep
    @BinderThread
    /* renamed from: a */
    public final List<zzw> mo22353a(String str, String str2, String str3) {
        m22350a(str, true);
        try {
            return (List) this.f21550a.mo22087g().m22445a(new zzgk(this, str, str2, str3)).get();
        } catch (InterruptedException | ExecutionException e) {
            this.f21550a.mo22086h().m22576s().m22566a("Failed to get conditional user properties as", e);
            return Collections.emptyList();
        }
    }

    @VisibleForTesting
    /* renamed from: a */
    public final void m22355a(Runnable runnable) {
        Preconditions.m24858a(runnable);
        if (this.f21550a.mo22087g().m22435s()) {
            runnable.run();
        } else {
            this.f21550a.mo22087g().m22446a(runnable);
        }
    }

    /* renamed from: a */
    public final /* synthetic */ void m22359a(zzn zznVar, Bundle bundle) {
        this.f21550a.m22080n().m22809a(zznVar.f21968a, bundle);
    }
}
