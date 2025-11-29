package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public final class zzkp extends zzkn<zzkq, zzkq> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public static void m23253a(Object obj, zzkq zzkqVar) {
        ((zzhv) obj).zzb = zzkqVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzkn
    /* renamed from: a */
    public final boolean mo23259a(zzjw zzjwVar) {
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.zzkn
    /* renamed from: b */
    public final /* synthetic */ void mo23248b(zzkq zzkqVar, zzlk zzlkVar) throws IOException {
        zzkqVar.m23237a(zzlkVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzkn
    /* renamed from: c */
    public final /* synthetic */ zzkq mo23245c(zzkq zzkqVar, zzkq zzkqVar2) {
        zzkq zzkqVar3 = zzkqVar;
        zzkq zzkqVar4 = zzkqVar2;
        return zzkqVar4.equals(zzkq.m23241a()) ? zzkqVar3 : zzkq.m23238a(zzkqVar3, zzkqVar4);
    }

    @Override // com.google.android.gms.internal.measurement.zzkn
    /* renamed from: d */
    public final void mo23244d(Object obj) {
        ((zzhv) obj).zzb.m23233c();
    }

    @Override // com.google.android.gms.internal.measurement.zzkn
    /* renamed from: e */
    public final /* synthetic */ int mo23243e(zzkq zzkqVar) {
        return zzkqVar.m23232d();
    }

    @Override // com.google.android.gms.internal.measurement.zzkn
    /* renamed from: f */
    public final /* synthetic */ int mo23242f(zzkq zzkqVar) {
        return zzkqVar.m23231e();
    }

    @Override // com.google.android.gms.internal.measurement.zzkn
    /* renamed from: a */
    public final /* synthetic */ void mo23252a(zzkq zzkqVar, zzlk zzlkVar) throws IOException {
        zzkqVar.m23234b(zzlkVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzkn
    /* renamed from: b */
    public final /* synthetic */ void mo23247b(Object obj, zzkq zzkqVar) {
        m23253a(obj, zzkqVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzkn
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ void mo23251a(Object obj, zzkq zzkqVar) {
        m23253a(obj, zzkqVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzkn
    /* renamed from: c */
    public final /* synthetic */ zzkq mo23246c(Object obj) {
        zzkq zzkqVar = ((zzhv) obj).zzb;
        if (zzkqVar != zzkq.m23241a()) {
            return zzkqVar;
        }
        zzkq b = zzkq.m23235b();
        m23253a(obj, b);
        return b;
    }

    @Override // com.google.android.gms.internal.measurement.zzkn
    /* renamed from: a */
    public final /* synthetic */ zzkq mo23258a(zzkq zzkqVar) {
        zzkq zzkqVar2 = zzkqVar;
        zzkqVar2.m23233c();
        return zzkqVar2;
    }

    @Override // com.google.android.gms.internal.measurement.zzkn
    /* renamed from: b */
    public final /* synthetic */ zzkq mo23250b(Object obj) {
        return ((zzhv) obj).zzb;
    }

    @Override // com.google.android.gms.internal.measurement.zzkn
    /* renamed from: b */
    public final /* synthetic */ void mo23249b(zzkq zzkqVar, int i, long j) {
        zzkqVar.m23240a((i << 3) | 1, Long.valueOf(j));
    }

    @Override // com.google.android.gms.internal.measurement.zzkn
    /* renamed from: a */
    public final /* synthetic */ zzkq mo23260a() {
        return zzkq.m23235b();
    }

    @Override // com.google.android.gms.internal.measurement.zzkn
    /* renamed from: a */
    public final /* synthetic */ void mo23254a(zzkq zzkqVar, int i, zzkq zzkqVar2) {
        zzkqVar.m23240a((i << 3) | 3, zzkqVar2);
    }

    @Override // com.google.android.gms.internal.measurement.zzkn
    /* renamed from: a */
    public final /* synthetic */ void mo23255a(zzkq zzkqVar, int i, zzgm zzgmVar) {
        zzkqVar.m23240a((i << 3) | 2, zzgmVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzkn
    /* renamed from: a */
    public final /* synthetic */ void mo23257a(zzkq zzkqVar, int i, int i2) {
        zzkqVar.m23240a((i << 3) | 5, Integer.valueOf(i2));
    }

    @Override // com.google.android.gms.internal.measurement.zzkn
    /* renamed from: a */
    public final /* synthetic */ void mo23256a(zzkq zzkqVar, int i, long j) {
        zzkqVar.m23240a(i << 3, Long.valueOf(j));
    }
}
