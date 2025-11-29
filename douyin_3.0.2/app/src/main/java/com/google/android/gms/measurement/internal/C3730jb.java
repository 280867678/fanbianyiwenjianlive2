package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.C3327iz;
import com.google.android.gms.internal.measurement.C3340jl;
import kotlinx.coroutines.Debug;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.jb */
/* loaded from: classes.dex */
public final class C3730jb {

    /* renamed from: a */
    final /* synthetic */ C3721it f21277a;

    /* renamed from: b */
    private final AbstractC3647g f21278b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3730jb(C3721it itVar) {
        this.f21277a = itVar;
        this.f21278b = new C3733je(this, this.f21277a.f21034x);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: a */
    public final void m16035a(long j) {
        this.f21277a.mo15665j();
        if (this.f21277a.f21034x.m16348B()) {
            if (this.f21277a.mo15692B_().m15818e(this.f21277a.mo15674c().m16468B(), C3769o.f21417Y)) {
                this.f21277a.mo15691C_().f20847t.m16395a(false);
            }
            if (this.f21277a.mo15692B_().m15808n(this.f21277a.mo15674c().m16468B())) {
                m16034a(this.f21277a.mo15663l().mo18446a(), false);
                return;
            }
            this.f21278b.m16210c();
            if (this.f21277a.mo15691C_().m16417a(this.f21277a.mo15663l().mo18446a())) {
                this.f21277a.mo15691C_().f20840m.m16395a(true);
                this.f21277a.mo15691C_().f20845r.m16397a(0L);
            }
            if (this.f21277a.mo15691C_().f20840m.m16396a()) {
                this.f21278b.m16213a(Math.max(0L, this.f21277a.mo15691C_().f20838k.m16398a() - this.f21277a.mo15691C_().f20845r.m16398a()));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: a */
    public final void m16034a(long j, boolean z) {
        this.f21277a.mo15665j();
        this.f21277a.m16056C();
        if (this.f21277a.mo15691C_().m16417a(j)) {
            this.f21277a.mo15691C_().f20840m.m16395a(true);
            this.f21277a.mo15691C_().f20845r.m16397a(0L);
        }
        if (z && this.f21277a.mo15692B_().m15807o(this.f21277a.mo15674c().m16468B())) {
            this.f21277a.mo15691C_().f20844q.m16397a(j);
        }
        if (this.f21277a.mo15691C_().f20840m.m16396a()) {
            m16033b(j, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    @WorkerThread
    /* renamed from: b */
    public final void m16033b(long j, boolean z) {
        this.f21277a.mo15665j();
        if (C3340jl.m17412b() && this.f21277a.mo15692B_().m15818e(this.f21277a.mo15674c().m16468B(), C3769o.f21446ac)) {
            if (this.f21277a.f21034x.m16348B()) {
                this.f21277a.mo15691C_().f20844q.m16397a(j);
            } else {
                return;
            }
        }
        this.f21277a.mo15690D_().m16431x().m16428a("Session started, time", Long.valueOf(this.f21277a.mo15663l().mo18445b()));
        Long l = null;
        if (this.f21277a.mo15692B_().m15810l(this.f21277a.mo15674c().m16468B())) {
            l = Long.valueOf(j / 1000);
        }
        this.f21277a.mo15678b().m16175a(Debug.f31904c, "_sid", l, j);
        this.f21277a.mo15691C_().f20840m.m16395a(false);
        Bundle bundle = new Bundle();
        if (this.f21277a.mo15692B_().m15810l(this.f21277a.mo15674c().m16468B())) {
            bundle.putLong("_sid", l.longValue());
        }
        if (this.f21277a.mo15692B_().m15834a(C3769o.f21430aK) && z) {
            bundle.putLong("_aib", 1L);
        }
        this.f21277a.mo15678b().m16181a(Debug.f31904c, "_s", j, bundle);
        if (C3327iz.m17425b() && this.f21277a.mo15692B_().m15834a(C3769o.f21437aR)) {
            String a = this.f21277a.mo15691C_().f20850w.m16394a();
            if (!TextUtils.isEmpty(a)) {
                Bundle bundle2 = new Bundle();
                bundle2.putString("_ffr", a);
                this.f21277a.mo15678b().m16181a(Debug.f31904c, "_ssr", j, bundle2);
            }
        }
        if (!C3340jl.m17412b() || !this.f21277a.mo15692B_().m15818e(this.f21277a.mo15674c().m16468B(), C3769o.f21446ac)) {
            this.f21277a.mo15691C_().f20844q.m16397a(j);
        }
    }
}
