package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import kotlinx.coroutines.Debug;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.hp */
/* loaded from: classes.dex */
public final class RunnableC3690hp implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ boolean f21152a;

    /* renamed from: b */
    private final /* synthetic */ C3688hn f21153b;

    /* renamed from: c */
    private final /* synthetic */ C3688hn f21154c;

    /* renamed from: d */
    private final /* synthetic */ C3687hm f21155d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3690hp(C3687hm hmVar, boolean z, C3688hn hnVar, C3688hn hnVar2) {
        this.f21155d = hmVar;
        this.f21152a = z;
        this.f21153b = hnVar;
        this.f21154c = hnVar2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        boolean z2 = false;
        if (this.f21155d.mo15692B_().m15806p(this.f21155d.mo15674c().m16468B())) {
            z = this.f21152a && this.f21155d.f21140a != null;
            if (z) {
                C3687hm hmVar = this.f21155d;
                hmVar.m16123a(hmVar.f21140a, true);
            }
        } else {
            if (this.f21152a && this.f21155d.f21140a != null) {
                C3687hm hmVar2 = this.f21155d;
                hmVar2.m16123a(hmVar2.f21140a, true);
            }
            z = false;
        }
        C3688hn hnVar = this.f21153b;
        if (hnVar == null || hnVar.f21148c != this.f21154c.f21148c || !C3748js.m15871d(this.f21153b.f21147b, this.f21154c.f21147b) || !C3748js.m15871d(this.f21153b.f21146a, this.f21154c.f21146a)) {
            z2 = true;
        }
        if (z2) {
            Bundle bundle = new Bundle();
            C3687hm.m16124a(this.f21154c, bundle, true);
            C3688hn hnVar2 = this.f21153b;
            if (hnVar2 != null) {
                if (hnVar2.f21146a != null) {
                    bundle.putString("_pn", this.f21153b.f21146a);
                }
                bundle.putString("_pc", this.f21153b.f21147b);
                bundle.putLong("_pi", this.f21153b.f21148c);
            }
            if (this.f21155d.mo15692B_().m15806p(this.f21155d.mo15674c().m16468B()) && z) {
                long b = this.f21155d.mo15662u().f21260b.m16038b();
                if (b > 0) {
                    this.f21155d.mo15688F_().m15913a(bundle, b);
                }
            }
            this.f21155d.mo15678b().m16161b(Debug.f31904c, "_vs", bundle);
        }
        C3687hm hmVar3 = this.f21155d;
        hmVar3.f21140a = this.f21154c;
        hmVar3.mo15672d().m16098a(this.f21154c);
    }
}
