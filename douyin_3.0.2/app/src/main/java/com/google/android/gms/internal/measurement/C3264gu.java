package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.gu */
/* loaded from: classes.dex */
final class C3264gu extends AbstractC3263gt<C3265gv, C3265gv> {
    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.AbstractC3263gt
    /* renamed from: a */
    public final boolean mo17688a(AbstractC3246gc gcVar) {
        return false;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    private static void m17682a(Object obj, C3265gv gvVar) {
        ((AbstractC3187ed) obj).zzb = gvVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.AbstractC3263gt
    /* renamed from: d */
    public final void mo17673d(Object obj) {
        ((AbstractC3187ed) obj).zzb.m17662c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.AbstractC3263gt
    /* renamed from: f */
    public final /* synthetic */ int mo17671f(C3265gv gvVar) {
        return gvVar.m17660e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.AbstractC3263gt
    /* renamed from: e */
    public final /* synthetic */ int mo17672e(C3265gv gvVar) {
        return gvVar.m17661d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.AbstractC3263gt
    /* renamed from: c */
    public final /* synthetic */ C3265gv mo17674c(C3265gv gvVar, C3265gv gvVar2) {
        C3265gv gvVar3 = gvVar;
        C3265gv gvVar4 = gvVar2;
        return gvVar4.equals(C3265gv.m17670a()) ? gvVar3 : C3265gv.m17667a(gvVar3, gvVar4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.AbstractC3263gt
    /* renamed from: b */
    public final /* synthetic */ void mo17677b(C3265gv gvVar, AbstractC3289ho hoVar) throws IOException {
        gvVar.m17666a(hoVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.AbstractC3263gt
    /* renamed from: a */
    public final /* synthetic */ void mo17681a(C3265gv gvVar, AbstractC3289ho hoVar) throws IOException {
        gvVar.m17663b(hoVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.AbstractC3263gt
    /* renamed from: b */
    public final /* synthetic */ void mo17676b(Object obj, C3265gv gvVar) {
        m17682a(obj, gvVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.AbstractC3263gt
    /* renamed from: c */
    public final /* synthetic */ C3265gv mo17675c(Object obj) {
        C3265gv gvVar = ((AbstractC3187ed) obj).zzb;
        if (gvVar != C3265gv.m17670a()) {
            return gvVar;
        }
        C3265gv b = C3265gv.m17664b();
        m17682a(obj, b);
        return b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.AbstractC3263gt
    /* renamed from: b */
    public final /* synthetic */ C3265gv mo17679b(Object obj) {
        return ((AbstractC3187ed) obj).zzb;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.AbstractC3263gt
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ void mo17680a(Object obj, C3265gv gvVar) {
        m17682a(obj, gvVar);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3263gt
    /* renamed from: a */
    final /* synthetic */ C3265gv mo17687a(C3265gv gvVar) {
        C3265gv gvVar2 = gvVar;
        gvVar2.m17662c();
        return gvVar2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.AbstractC3263gt
    /* renamed from: a */
    public final /* synthetic */ C3265gv mo17689a() {
        return C3265gv.m17664b();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3263gt
    /* renamed from: a */
    final /* synthetic */ void mo17683a(C3265gv gvVar, int i, C3265gv gvVar2) {
        gvVar.m17669a((i << 3) | 3, gvVar2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.AbstractC3263gt
    /* renamed from: a */
    public final /* synthetic */ void mo17684a(C3265gv gvVar, int i, zzdu zzduVar) {
        gvVar.m17669a((i << 3) | 2, zzduVar);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3263gt
    /* renamed from: b */
    final /* synthetic */ void mo17678b(C3265gv gvVar, int i, long j) {
        gvVar.m17669a((i << 3) | 1, Long.valueOf(j));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3263gt
    /* renamed from: a */
    final /* synthetic */ void mo17686a(C3265gv gvVar, int i, int i2) {
        gvVar.m17669a((i << 3) | 5, Integer.valueOf(i2));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.AbstractC3263gt
    /* renamed from: a */
    public final /* synthetic */ void mo17685a(C3265gv gvVar, int i, long j) {
        gvVar.m17669a(i << 3, Long.valueOf(j));
    }
}
