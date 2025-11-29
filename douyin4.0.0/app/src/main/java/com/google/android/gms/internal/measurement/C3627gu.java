package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.gu */
/* loaded from: classes.dex */
final class C3627gu extends AbstractC3626gt<C3628gv, C3628gv> {
    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.AbstractC3626gt
    /* renamed from: a */
    public final boolean mo20273a(AbstractC3609gc gcVar) {
        return false;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    private static void m20267a(Object obj, C3628gv gvVar) {
        ((AbstractC3550ed) obj).zzb = gvVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.AbstractC3626gt
    /* renamed from: d */
    public final void mo20258d(Object obj) {
        ((AbstractC3550ed) obj).zzb.m20247c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.AbstractC3626gt
    /* renamed from: f */
    public final /* synthetic */ int mo20256f(C3628gv gvVar) {
        return gvVar.m20245e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.AbstractC3626gt
    /* renamed from: e */
    public final /* synthetic */ int mo20257e(C3628gv gvVar) {
        return gvVar.m20246d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.AbstractC3626gt
    /* renamed from: c */
    public final /* synthetic */ C3628gv mo20259c(C3628gv gvVar, C3628gv gvVar2) {
        C3628gv gvVar3 = gvVar;
        C3628gv gvVar4 = gvVar2;
        return gvVar4.equals(C3628gv.m20255a()) ? gvVar3 : C3628gv.m20252a(gvVar3, gvVar4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.AbstractC3626gt
    /* renamed from: b */
    public final /* synthetic */ void mo20262b(C3628gv gvVar, AbstractC3652ho hoVar) throws IOException {
        gvVar.m20251a(hoVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.AbstractC3626gt
    /* renamed from: a */
    public final /* synthetic */ void mo20266a(C3628gv gvVar, AbstractC3652ho hoVar) throws IOException {
        gvVar.m20248b(hoVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.AbstractC3626gt
    /* renamed from: b */
    public final /* synthetic */ void mo20261b(Object obj, C3628gv gvVar) {
        m20267a(obj, gvVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.AbstractC3626gt
    /* renamed from: c */
    public final /* synthetic */ C3628gv mo20260c(Object obj) {
        C3628gv gvVar = ((AbstractC3550ed) obj).zzb;
        if (gvVar != C3628gv.m20255a()) {
            return gvVar;
        }
        C3628gv b = C3628gv.m20249b();
        m20267a(obj, b);
        return b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.AbstractC3626gt
    /* renamed from: b */
    public final /* synthetic */ C3628gv mo20264b(Object obj) {
        return ((AbstractC3550ed) obj).zzb;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.AbstractC3626gt
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ void mo20265a(Object obj, C3628gv gvVar) {
        m20267a(obj, gvVar);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3626gt
    /* renamed from: a */
    final /* synthetic */ C3628gv mo20272a(C3628gv gvVar) {
        C3628gv gvVar2 = gvVar;
        gvVar2.m20247c();
        return gvVar2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.AbstractC3626gt
    /* renamed from: a */
    public final /* synthetic */ C3628gv mo20274a() {
        return C3628gv.m20249b();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3626gt
    /* renamed from: a */
    final /* synthetic */ void mo20268a(C3628gv gvVar, int i, C3628gv gvVar2) {
        gvVar.m20254a((i << 3) | 3, gvVar2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.AbstractC3626gt
    /* renamed from: a */
    public final /* synthetic */ void mo20269a(C3628gv gvVar, int i, zzdu zzduVar) {
        gvVar.m20254a((i << 3) | 2, zzduVar);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3626gt
    /* renamed from: b */
    final /* synthetic */ void mo20263b(C3628gv gvVar, int i, long j) {
        gvVar.m20254a((i << 3) | 1, Long.valueOf(j));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3626gt
    /* renamed from: a */
    final /* synthetic */ void mo20271a(C3628gv gvVar, int i, int i2) {
        gvVar.m20254a((i << 3) | 5, Integer.valueOf(i2));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.AbstractC3626gt
    /* renamed from: a */
    public final /* synthetic */ void mo20270a(C3628gv gvVar, int i, long j) {
        gvVar.m20254a(i << 3, Long.valueOf(j));
    }
}
