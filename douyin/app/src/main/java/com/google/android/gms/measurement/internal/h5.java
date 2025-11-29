package com.google.android.gms.measurement.internal;

import android.os.Binder;
import android.text.TextUtils;
import androidx.annotation.BinderThread;
import androidx.annotation.Nullable;
import com.google.android.gms.common.g;
import com.google.android.gms.common.h;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.common.util.b0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutionException;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* loaded from: classes.dex */
public final class h5 extends r3 {

    /* renamed from: d  reason: collision with root package name */
    private final l9 f6501d;
    private Boolean e;
    @Nullable
    private String f;

    public h5(l9 l9Var) {
        this(l9Var, null);
    }

    @Override // com.google.android.gms.measurement.internal.o3
    @BinderThread
    public final void a(zzan zzanVar, zzm zzmVar) {
        a0.a(zzanVar);
        b(zzmVar, false);
        a(new p5(this, zzanVar, zzmVar));
    }

    @Override // com.google.android.gms.measurement.internal.o3
    @BinderThread
    public final void b(zzm zzmVar) {
        b(zzmVar, false);
        a(new g5(this, zzmVar));
    }

    @Override // com.google.android.gms.measurement.internal.o3
    @BinderThread
    public final String c(zzm zzmVar) {
        b(zzmVar, false);
        return this.f6501d.d(zzmVar);
    }

    @Override // com.google.android.gms.measurement.internal.o3
    @BinderThread
    public final void d(zzm zzmVar) {
        b(zzmVar, false);
        a(new s5(this, zzmVar));
    }

    private h5(l9 l9Var, @Nullable String str) {
        a0.a(l9Var);
        this.f6501d = l9Var;
        this.f = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    public final zzan b(zzan zzanVar, zzm zzmVar) {
        zzam zzamVar;
        boolean z = false;
        if (!(!"_cmp".equals(zzanVar.o0) || (zzamVar = zzanVar.p0) == null || zzamVar.zza() == 0)) {
            String h = zzanVar.p0.h("_cis");
            if (!TextUtils.isEmpty(h) && (("referrer broadcast".equals(h) || "referrer API".equals(h)) && this.f6501d.d().j(zzmVar.o0))) {
                z = true;
            }
        }
        if (!z) {
            return zzanVar;
        }
        this.f6501d.b().A().a("Event has been filtered ", zzanVar.toString());
        return new zzan("_cmpx", zzanVar.p0, zzanVar.q0, zzanVar.r0);
    }

    @Override // com.google.android.gms.measurement.internal.o3
    @BinderThread
    public final void a(zzan zzanVar, String str, String str2) {
        a0.a(zzanVar);
        a0.b(str);
        a(str, true);
        a(new o5(this, zzanVar, str));
    }

    @Override // com.google.android.gms.measurement.internal.o3
    @BinderThread
    public final byte[] a(zzan zzanVar, String str) {
        a0.b(str);
        a0.a(zzanVar);
        a(str, true);
        this.f6501d.b().B().a("Log and bundle. event", this.f6501d.m().a(zzanVar.o0));
        long c2 = this.f6501d.l().c() / 1000000;
        try {
            byte[] bArr = (byte[]) this.f6501d.a().b(new r5(this, zzanVar, str)).get();
            if (bArr == null) {
                this.f6501d.b().u().a("Log and bundle returned null. appId", w3.a(str));
                bArr = new byte[0];
            }
            this.f6501d.b().B().a("Log and bundle processed. event, size, time_ms", this.f6501d.m().a(zzanVar.o0), Integer.valueOf(bArr.length), Long.valueOf((this.f6501d.l().c() / 1000000) - c2));
            return bArr;
        } catch (InterruptedException | ExecutionException e) {
            this.f6501d.b().u().a("Failed to log and bundle. appId, event, error", w3.a(str), this.f6501d.m().a(zzanVar.o0), e);
            return null;
        }
    }

    @BinderThread
    private final void b(zzm zzmVar, boolean z) {
        a0.a(zzmVar);
        a(zzmVar.o0, false);
        this.f6501d.n().c(zzmVar.p0, zzmVar.F0);
    }

    @Override // com.google.android.gms.measurement.internal.o3
    @BinderThread
    public final void a(zzkj zzkjVar, zzm zzmVar) {
        a0.a(zzkjVar);
        b(zzmVar, false);
        a(new q5(this, zzkjVar, zzmVar));
    }

    @Override // com.google.android.gms.measurement.internal.o3
    @BinderThread
    public final List<zzkj> a(zzm zzmVar, boolean z) {
        b(zzmVar, false);
        try {
            List<t9> list = (List) this.f6501d.a().a(new t5(this, zzmVar)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (t9 t9Var : list) {
                if (z || !s9.f(t9Var.f6647c)) {
                    arrayList.add(new zzkj(t9Var));
                }
            }
            return arrayList;
        } catch (InterruptedException | ExecutionException e) {
            this.f6501d.b().u().a("Failed to get user attributes. appId", w3.a(zzmVar.o0), e);
            return null;
        }
    }

    @BinderThread
    private final void a(String str, boolean z) {
        boolean z2;
        if (!TextUtils.isEmpty(str)) {
            if (z) {
                try {
                    if (this.e == null) {
                        if (!"com.google.android.gms".equals(this.f) && !b0.a(this.f6501d.f(), Binder.getCallingUid()) && !h.a(this.f6501d.f()).a(Binder.getCallingUid())) {
                            z2 = false;
                            this.e = Boolean.valueOf(z2);
                        }
                        z2 = true;
                        this.e = Boolean.valueOf(z2);
                    }
                    if (this.e.booleanValue()) {
                        return;
                    }
                } catch (SecurityException e) {
                    this.f6501d.b().u().a("Measurement Service called with invalid calling package. appId", w3.a(str));
                    throw e;
                }
            }
            if (this.f == null && g.a(this.f6501d.f(), Binder.getCallingUid(), str)) {
                this.f = str;
            }
            if (!str.equals(this.f)) {
                throw new SecurityException(String.format("Unknown calling package name '%s'.", str));
            }
            return;
        }
        this.f6501d.b().u().a("Measurement Service called without app package");
        throw new SecurityException("Measurement Service called without app package");
    }

    @Override // com.google.android.gms.measurement.internal.o3
    @BinderThread
    public final void a(long j, String str, String str2, String str3) {
        a(new v5(this, str2, str3, str, j));
    }

    @Override // com.google.android.gms.measurement.internal.o3
    @BinderThread
    public final void a(zzv zzvVar, zzm zzmVar) {
        a0.a(zzvVar);
        a0.a(zzvVar.q0);
        b(zzmVar, false);
        zzv zzvVar2 = new zzv(zzvVar);
        zzvVar2.o0 = zzmVar.o0;
        a(new u5(this, zzvVar2, zzmVar));
    }

    @Override // com.google.android.gms.measurement.internal.o3
    @BinderThread
    public final void a(zzv zzvVar) {
        a0.a(zzvVar);
        a0.a(zzvVar.q0);
        a(zzvVar.o0, true);
        a(new j5(this, new zzv(zzvVar)));
    }

    @Override // com.google.android.gms.measurement.internal.o3
    @BinderThread
    public final List<zzkj> a(String str, String str2, boolean z, zzm zzmVar) {
        b(zzmVar, false);
        try {
            List<t9> list = (List) this.f6501d.a().a(new i5(this, zzmVar, str, str2)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (t9 t9Var : list) {
                if (z || !s9.f(t9Var.f6647c)) {
                    arrayList.add(new zzkj(t9Var));
                }
            }
            return arrayList;
        } catch (InterruptedException | ExecutionException e) {
            this.f6501d.b().u().a("Failed to get user attributes. appId", w3.a(zzmVar.o0), e);
            return Collections.emptyList();
        }
    }

    @Override // com.google.android.gms.measurement.internal.o3
    @BinderThread
    public final List<zzkj> a(String str, String str2, String str3, boolean z) {
        a(str, true);
        try {
            List<t9> list = (List) this.f6501d.a().a(new l5(this, str, str2, str3)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (t9 t9Var : list) {
                if (z || !s9.f(t9Var.f6647c)) {
                    arrayList.add(new zzkj(t9Var));
                }
            }
            return arrayList;
        } catch (InterruptedException | ExecutionException e) {
            this.f6501d.b().u().a("Failed to get user attributes. appId", w3.a(str), e);
            return Collections.emptyList();
        }
    }

    @Override // com.google.android.gms.measurement.internal.o3
    @BinderThread
    public final List<zzv> a(String str, String str2, zzm zzmVar) {
        b(zzmVar, false);
        try {
            return (List) this.f6501d.a().a(new k5(this, zzmVar, str, str2)).get();
        } catch (InterruptedException | ExecutionException e) {
            this.f6501d.b().u().a("Failed to get conditional user properties", e);
            return Collections.emptyList();
        }
    }

    @Override // com.google.android.gms.measurement.internal.o3
    @BinderThread
    public final List<zzv> a(String str, String str2, String str3) {
        a(str, true);
        try {
            return (List) this.f6501d.a().a(new n5(this, str, str2, str3)).get();
        } catch (InterruptedException | ExecutionException e) {
            this.f6501d.b().u().a("Failed to get conditional user properties", e);
            return Collections.emptyList();
        }
    }

    @Override // com.google.android.gms.measurement.internal.o3
    @BinderThread
    public final void a(zzm zzmVar) {
        a(zzmVar.o0, false);
        a(new m5(this, zzmVar));
    }

    @VisibleForTesting
    private final void a(Runnable runnable) {
        a0.a(runnable);
        if (this.f6501d.a().u()) {
            runnable.run();
        } else {
            this.f6501d.a().a(runnable);
        }
    }
}
