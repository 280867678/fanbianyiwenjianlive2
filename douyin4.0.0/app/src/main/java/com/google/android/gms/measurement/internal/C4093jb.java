package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.C3690iz;
import com.google.android.gms.internal.measurement.C3703jl;
import kotlinx.coroutines.C7025as;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.jb */
/* loaded from: classes.dex */
public final class C4093jb {

    /* renamed from: a */
    final /* synthetic */ C4084it f23303a;

    /* renamed from: b */
    private final AbstractC4010g f23304b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4093jb(C4084it itVar) {
        this.f23303a = itVar;
        this.f23304b = new C4096je(this, this.f23303a.f23060x);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: a */
    public final void m18620a(long j) {
        this.f23303a.mo18251j();
        if (this.f23303a.f23060x.m18933B()) {
            if (this.f23303a.mo18278A_().m18403e(this.f23303a.mo18260c().m19053B(), C4132o.f23443Y)) {
                this.f23303a.mo18277B_().f22873t.m18980a(false);
            }
            if (this.f23303a.mo18278A_().m18393n(this.f23303a.mo18260c().m19053B())) {
                m18619a(this.f23303a.mo18249l().mo21031a(), false);
                return;
            }
            this.f23304b.m18795c();
            if (this.f23303a.mo18277B_().m19002a(this.f23303a.mo18249l().mo21031a())) {
                this.f23303a.mo18277B_().f22866m.m18980a(true);
                this.f23303a.mo18277B_().f22871r.m18982a(0L);
            }
            if (this.f23303a.mo18277B_().f22866m.m18981a()) {
                this.f23304b.m18798a(Math.max(0L, this.f23303a.mo18277B_().f22864k.m18983a() - this.f23303a.mo18277B_().f22871r.m18983a()));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: a */
    public final void m18619a(long j, boolean z) {
        this.f23303a.mo18251j();
        this.f23303a.m18641C();
        if (this.f23303a.mo18277B_().m19002a(j)) {
            this.f23303a.mo18277B_().f22866m.m18980a(true);
            this.f23303a.mo18277B_().f22871r.m18982a(0L);
        }
        if (z && this.f23303a.mo18278A_().m18392o(this.f23303a.mo18260c().m19053B())) {
            this.f23303a.mo18277B_().f22870q.m18982a(j);
        }
        if (this.f23303a.mo18277B_().f22866m.m18981a()) {
            m18618b(j, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    @WorkerThread
    /* renamed from: b */
    public final void m18618b(long j, boolean z) {
        this.f23303a.mo18251j();
        if (C3703jl.m19997b() && this.f23303a.mo18278A_().m18403e(this.f23303a.mo18260c().m19053B(), C4132o.f23472ac)) {
            if (this.f23303a.f23060x.m18933B()) {
                this.f23303a.mo18277B_().f22870q.m18982a(j);
            } else {
                return;
            }
        }
        this.f23303a.mo18276C_().m19016x().m19013a("Session started, time", Long.valueOf(this.f23303a.mo18249l().mo21030b()));
        Long l = null;
        if (this.f23303a.mo18278A_().m18395l(this.f23303a.mo18260c().m19053B())) {
            l = Long.valueOf(j / 1000);
        }
        this.f23303a.mo18264b().m18760a(C7025as.f35422c, "_sid", l, j);
        this.f23303a.mo18277B_().f22866m.m18980a(false);
        Bundle bundle = new Bundle();
        if (this.f23303a.mo18278A_().m18395l(this.f23303a.mo18260c().m19053B())) {
            bundle.putLong("_sid", l.longValue());
        }
        if (this.f23303a.mo18278A_().m18419a(C4132o.f23456aK) && z) {
            bundle.putLong("_aib", 1L);
        }
        this.f23303a.mo18264b().m18766a(C7025as.f35422c, "_s", j, bundle);
        if (C3690iz.m20010b() && this.f23303a.mo18278A_().m18419a(C4132o.f23463aR)) {
            String a = this.f23303a.mo18277B_().f22876w.m18979a();
            if (!TextUtils.isEmpty(a)) {
                Bundle bundle2 = new Bundle();
                bundle2.putString("_ffr", a);
                this.f23303a.mo18264b().m18766a(C7025as.f35422c, "_ssr", j, bundle2);
            }
        }
        if (!C3703jl.m19997b() || !this.f23303a.mo18278A_().m18403e(this.f23303a.mo18260c().m19053B(), C4132o.f23472ac)) {
            this.f23303a.mo18277B_().f22870q.m18982a(j);
        }
    }
}
