package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzmb;

/* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
/* loaded from: classes.dex */
public final class zzgm implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ zzn f21581a;

    /* renamed from: b */
    public final /* synthetic */ zzgc f21582b;

    public zzgm(zzgc zzgcVar, zzn zznVar) {
        this.f21582b = zzgcVar;
        this.f21581a = zznVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzkp zzkpVar;
        zzkp zzkpVar2;
        zzkpVar = this.f21582b.f21550a;
        zzkpVar.m22071w();
        zzkpVar2 = this.f21582b.f21550a;
        zzn zznVar = this.f21581a;
        if (zzmb.m23010a() && zzkpVar2.m22083k().m21929a(zzat.f21155Sa)) {
            zzkpVar2.mo22087g().mo22342c();
            zzkpVar2.m22073u();
            Preconditions.m24851b(zznVar.f21968a);
            zzad a = zzad.m22768a(zznVar.f21990w);
            zzad a2 = zzkpVar2.m22111a(zznVar.f21968a);
            zzkpVar2.m22108a(zznVar.f21968a, a);
            if (a.m22771a(a2)) {
                zzkpVar2.m22116a(zznVar);
            }
        }
    }
}
