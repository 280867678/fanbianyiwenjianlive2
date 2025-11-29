package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzmb;
import java.util.concurrent.Callable;

/* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
/* loaded from: classes.dex */
public final class zzks implements Callable<String> {

    /* renamed from: a */
    public final /* synthetic */ zzn f21940a;

    /* renamed from: b */
    public final /* synthetic */ zzkp f21941b;

    public zzks(zzkp zzkpVar, zzn zznVar) {
        this.f21941b = zzkpVar;
        this.f21940a = zznVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ String call() throws Exception {
        if (!zzmb.m23010a() || !this.f21941b.m22083k().m21929a(zzat.f21155Sa) || (this.f21941b.m22111a(this.f21940a.f21968a).m22759e() && zzad.m22768a(this.f21940a.f21990w).m22759e())) {
            zzf c = this.f21941b.m22093c(this.f21940a);
            if (c != null) {
                return c.m22516m();
            }
            this.f21941b.mo22086h().m22573v().m22567a("App info was null when attempting to get app instance id");
            return null;
        }
        this.f21941b.mo22086h().m22590A().m22567a("Analytics storage consent denied. Returning null app instance id");
        return null;
    }
}
