package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
final class u6 extends t6<v6, v6> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    private static void a2(Object obj, v6 v6Var) {
        ((d4) obj).zzb = v6Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.t6
    public final boolean a(c6 c6Var) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.t6
    public final /* synthetic */ void b(v6 v6Var, o7 o7Var) throws IOException {
        v6Var.a(o7Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.t6
    public final /* synthetic */ v6 c(v6 v6Var, v6 v6Var2) {
        v6 v6Var3 = v6Var;
        v6 v6Var4 = v6Var2;
        return v6Var4.equals(v6.d()) ? v6Var3 : v6.a(v6Var3, v6Var4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.t6
    public final void d(Object obj) {
        ((d4) obj).zzb.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.t6
    public final /* synthetic */ int e(v6 v6Var) {
        return v6Var.b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.t6
    public final /* synthetic */ int f(v6 v6Var) {
        return v6Var.c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.t6
    public final /* synthetic */ void a(v6 v6Var, o7 o7Var) throws IOException {
        v6Var.b(o7Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.t6
    public final /* synthetic */ void b(Object obj, v6 v6Var) {
        a2(obj, v6Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.t6
    public final /* bridge */ /* synthetic */ void a(Object obj, v6 v6Var) {
        a2(obj, v6Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.t6
    public final /* synthetic */ v6 c(Object obj) {
        v6 v6Var = ((d4) obj).zzb;
        if (v6Var != v6.d()) {
            return v6Var;
        }
        v6 e = v6.e();
        a2(obj, e);
        return e;
    }

    @Override // com.google.android.gms.internal.measurement.t6
    final /* synthetic */ v6 a(v6 v6Var) {
        v6 v6Var2 = v6Var;
        v6Var2.a();
        return v6Var2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.t6
    public final /* synthetic */ v6 b(Object obj) {
        return ((d4) obj).zzb;
    }

    @Override // com.google.android.gms.internal.measurement.t6
    final /* synthetic */ void b(v6 v6Var, int i, long j) {
        v6Var.a((i << 3) | 1, Long.valueOf(j));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.t6
    public final /* synthetic */ v6 a() {
        return v6.e();
    }

    @Override // com.google.android.gms.internal.measurement.t6
    final /* synthetic */ void a(v6 v6Var, int i, v6 v6Var2) {
        v6Var.a((i << 3) | 3, v6Var2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.t6
    public final /* synthetic */ void a(v6 v6Var, int i, zzdu zzduVar) {
        v6Var.a((i << 3) | 2, zzduVar);
    }

    @Override // com.google.android.gms.internal.measurement.t6
    final /* synthetic */ void a(v6 v6Var, int i, int i2) {
        v6Var.a((i << 3) | 5, Integer.valueOf(i2));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.t6
    public final /* synthetic */ void a(v6 v6Var, int i, long j) {
        v6Var.a(i << 3, Long.valueOf(j));
    }
}
