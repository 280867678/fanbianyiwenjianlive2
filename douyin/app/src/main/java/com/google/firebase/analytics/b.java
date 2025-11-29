package com.google.firebase.analytics;

import android.os.Bundle;
import com.google.android.gms.internal.measurement.ic;
import com.google.android.gms.measurement.internal.c6;
import com.google.android.gms.measurement.internal.d7;
import com.google.android.gms.measurement.internal.g6;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-api@@17.2.0 */
/* loaded from: classes.dex */
final class b implements d7 {

    /* renamed from: a  reason: collision with root package name */
    private final /* synthetic */ ic f7005a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(ic icVar) {
        this.f7005a = icVar;
    }

    @Override // com.google.android.gms.measurement.internal.d7
    public final void a(String str, String str2, Bundle bundle, long j) {
        this.f7005a.a(str, str2, bundle, j);
    }

    @Override // com.google.android.gms.measurement.internal.d7
    public final void b(String str, String str2, Bundle bundle) {
        this.f7005a.a(str, str2, bundle);
    }

    @Override // com.google.android.gms.measurement.internal.d7
    public final String c() {
        return this.f7005a.d();
    }

    @Override // com.google.android.gms.measurement.internal.d7
    public final String d() {
        return this.f7005a.c();
    }

    @Override // com.google.android.gms.measurement.internal.d7
    public final long e() {
        return this.f7005a.e();
    }

    @Override // com.google.android.gms.measurement.internal.d7
    public final String zza() {
        return this.f7005a.f();
    }

    @Override // com.google.android.gms.measurement.internal.d7
    public final String zzb() {
        return this.f7005a.g();
    }

    @Override // com.google.android.gms.measurement.internal.d7
    public final void a(String str, String str2, Object obj) {
        this.f7005a.a(str, str2, obj);
    }

    @Override // com.google.android.gms.measurement.internal.d7
    public final void b(boolean z) {
        this.f7005a.b(z);
    }

    @Override // com.google.android.gms.measurement.internal.d7
    public final void c(String str) {
        this.f7005a.c(str);
    }

    @Override // com.google.android.gms.measurement.internal.d7
    public final Object zza(int i) {
        return this.f7005a.a(i);
    }

    @Override // com.google.android.gms.measurement.internal.d7
    public final void a(boolean z) {
        this.f7005a.a(z);
    }

    @Override // com.google.android.gms.measurement.internal.d7
    public final void b(g6 g6Var) {
        this.f7005a.a(g6Var);
    }

    @Override // com.google.android.gms.measurement.internal.d7
    public final Map<String, Object> a(String str, String str2, boolean z) {
        return this.f7005a.a(str, str2, z);
    }

    @Override // com.google.android.gms.measurement.internal.d7
    public final void b(Bundle bundle) {
        this.f7005a.a(bundle);
    }

    @Override // com.google.android.gms.measurement.internal.d7
    public final void a(c6 c6Var) {
        this.f7005a.a(c6Var);
    }

    @Override // com.google.android.gms.measurement.internal.d7
    public final int b(String str) {
        return this.f7005a.d(str);
    }

    @Override // com.google.android.gms.measurement.internal.d7
    public final void a(g6 g6Var) {
        this.f7005a.b(g6Var);
    }

    @Override // com.google.android.gms.measurement.internal.d7
    public final void a(String str) {
        this.f7005a.b(str);
    }

    @Override // com.google.android.gms.measurement.internal.d7
    public final void a(String str, String str2, Bundle bundle) {
        this.f7005a.b(str, str2, bundle);
    }

    @Override // com.google.android.gms.measurement.internal.d7
    public final List<Bundle> a(String str, String str2) {
        return this.f7005a.b(str, str2);
    }
}
