package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzdp {

    /* renamed from: a */
    public final boolean f20411a;

    public zzdp(zzdo zzdoVar) {
        zzdw.m23894a(zzdoVar, "BuildInfo must be non-null");
        this.f20411a = !zzdoVar.mo23902b();
    }

    /* renamed from: a */
    public final boolean m23901a(String str) {
        zzdw.m23894a(str, "flagName must not be null");
        if (!this.f20411a) {
            return true;
        }
        return zzdr.f20413a.mo22870b().mo23842a(str);
    }
}
