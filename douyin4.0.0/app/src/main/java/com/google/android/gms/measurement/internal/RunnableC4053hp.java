package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import kotlinx.coroutines.C7025as;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.hp */
/* loaded from: classes.dex */
public final class RunnableC4053hp implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ boolean f23178a;

    /* renamed from: b */
    private final /* synthetic */ C4051hn f23179b;

    /* renamed from: c */
    private final /* synthetic */ C4051hn f23180c;

    /* renamed from: d */
    private final /* synthetic */ C4050hm f23181d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4053hp(C4050hm hmVar, boolean z, C4051hn hnVar, C4051hn hnVar2) {
        this.f23181d = hmVar;
        this.f23178a = z;
        this.f23179b = hnVar;
        this.f23180c = hnVar2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        boolean z2 = false;
        if (this.f23181d.mo18278A_().m18391p(this.f23181d.mo18260c().m19053B())) {
            z = this.f23178a && this.f23181d.f23166a != null;
            if (z) {
                C4050hm hmVar = this.f23181d;
                hmVar.m18708a(hmVar.f23166a, true);
            }
        } else {
            if (this.f23178a && this.f23181d.f23166a != null) {
                C4050hm hmVar2 = this.f23181d;
                hmVar2.m18708a(hmVar2.f23166a, true);
            }
            z = false;
        }
        C4051hn hnVar = this.f23179b;
        if (hnVar == null || hnVar.f23174c != this.f23180c.f23174c || !C4111js.m18456d(this.f23179b.f23173b, this.f23180c.f23173b) || !C4111js.m18456d(this.f23179b.f23172a, this.f23180c.f23172a)) {
            z2 = true;
        }
        if (z2) {
            Bundle bundle = new Bundle();
            C4050hm.m18709a(this.f23180c, bundle, true);
            C4051hn hnVar2 = this.f23179b;
            if (hnVar2 != null) {
                if (hnVar2.f23172a != null) {
                    bundle.putString("_pn", this.f23179b.f23172a);
                }
                bundle.putString("_pc", this.f23179b.f23173b);
                bundle.putLong("_pi", this.f23179b.f23174c);
            }
            if (this.f23181d.mo18278A_().m18391p(this.f23181d.mo18260c().m19053B()) && z) {
                long b = this.f23181d.mo18248u().f23286b.m18623b();
                if (b > 0) {
                    this.f23181d.mo18274E_().m18498a(bundle, b);
                }
            }
            this.f23181d.mo18264b().m18746b(C7025as.f35422c, "_vs", bundle);
        }
        C4050hm hmVar3 = this.f23181d;
        hmVar3.f23166a = this.f23180c;
        hmVar3.mo18258d().m18683a(this.f23180c);
    }
}
