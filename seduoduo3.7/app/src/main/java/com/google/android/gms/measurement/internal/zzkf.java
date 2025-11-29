package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzkf implements Runnable {

    /* renamed from: a */
    public long f21886a;

    /* renamed from: b */
    public long f21887b;

    /* renamed from: c */
    public final /* synthetic */ zzkc f21888c;

    public zzkf(zzkc zzkcVar, long j, long j2) {
        this.f21888c = zzkcVar;
        this.f21886a = j;
        this.f21887b = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21888c.f21882b.mo22087g().m22446a(new Runnable(this) { // from class: com.google.android.gms.measurement.internal.zzke

            /* renamed from: a */
            public final zzkf f21885a;

            {
                this.f21885a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                zzkf zzkfVar = this.f21885a;
                zzkc zzkcVar = zzkfVar.f21888c;
                long j = zzkfVar.f21886a;
                long j2 = zzkfVar.f21887b;
                zzkcVar.f21882b.mo22342c();
                zzkcVar.f21882b.mo22086h().m22569z().m22567a("Application going to the background");
                boolean z = true;
                if (zzkcVar.f21882b.m22337l().m21929a(zzat.f21216ya)) {
                    zzkcVar.f21882b.m22338k().f21451x.m22465a(true);
                }
                Bundle bundle = new Bundle();
                if (!zzkcVar.f21882b.m22337l().m21905q().booleanValue()) {
                    zzkcVar.f21882b.f21879e.m22159b(j2);
                    if (zzkcVar.f21882b.m22337l().m21929a(zzat.f21198pa)) {
                        bundle.putLong("_et", zzkcVar.f21882b.m22175a(j2));
                        zzim.m22249a(zzkcVar.f21882b.m22629r().m22244a(true), bundle, true);
                    } else {
                        z = false;
                    }
                    zzkcVar.f21882b.m22172a(false, z, j2);
                }
                zzkcVar.f21882b.m22632o().m22297a("auto", "_ab", j, bundle);
            }
        });
    }
}
