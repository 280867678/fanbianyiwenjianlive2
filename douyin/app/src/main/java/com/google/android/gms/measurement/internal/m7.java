package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Size;
import androidx.annotation.WorkerThread;
import b.b.a;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.common.util.g;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class m7 extends c3 {
    @VisibleForTesting

    /* renamed from: c  reason: collision with root package name */
    protected n7 f6570c;

    /* renamed from: d  reason: collision with root package name */
    private volatile n7 f6571d;
    private n7 e;
    private final Map<Activity, n7> f = new a();
    private n7 g;
    private String h;

    public m7(b5 b5Var) {
        super(b5Var);
    }

    @MainThread
    private final n7 d(@NonNull Activity activity) {
        a0.a(activity);
        n7 n7Var = this.f.get(activity);
        if (n7Var != null) {
            return n7Var;
        }
        n7 n7Var2 = new n7(null, a(activity.getClass().getCanonicalName()), j().u());
        this.f.put(activity, n7Var2);
        return n7Var2;
    }

    @Override // com.google.android.gms.measurement.internal.c3
    protected final boolean A() {
        return false;
    }

    @WorkerThread
    public final n7 B() {
        x();
        g();
        return this.f6570c;
    }

    public final n7 C() {
        d();
        return this.f6571d;
    }

    public final void a(@NonNull Activity activity, @Nullable @Size(max = 36, min = 1) String str, @Nullable @Size(max = 36, min = 1) String str2) {
        if (this.f6571d == null) {
            b().z().a("setCurrentScreen cannot be called while no activity active");
        } else if (this.f.get(activity) == null) {
            b().z().a("setCurrentScreen must be called with an activity in the activity lifecycle");
        } else {
            if (str2 == null) {
                str2 = a(activity.getClass().getCanonicalName());
            }
            boolean equals = this.f6571d.f6585b.equals(str2);
            boolean d2 = s9.d(this.f6571d.f6584a, str);
            if (equals && d2) {
                b().z().a("setCurrentScreen cannot be called with the same class and name");
            } else if (str != null && (str.length() <= 0 || str.length() > 100)) {
                b().z().a("Invalid screen name length in setCurrentScreen. Length", Integer.valueOf(str.length()));
            } else if (str2 == null || (str2.length() > 0 && str2.length() <= 100)) {
                b().C().a("Setting current screen to name, class", str == null ? "null" : str, str2);
                n7 n7Var = new n7(str, str2, j().u());
                this.f.put(activity, n7Var);
                a(activity, n7Var, true);
            } else {
                b().z().a("Invalid class name length in setCurrentScreen. Length", Integer.valueOf(str2.length()));
            }
        }
    }

    @MainThread
    public final void b(Activity activity) {
        n7 d2 = d(activity);
        this.e = this.f6571d;
        this.f6571d = null;
        a().a(new o7(this, d2));
    }

    @MainThread
    public final void c(Activity activity) {
        this.f.remove(activity);
    }

    @Override // com.google.android.gms.measurement.internal.d4, com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ void e() {
        super.e();
    }

    @Override // com.google.android.gms.measurement.internal.x5, com.google.android.gms.measurement.internal.z5
    public final /* bridge */ /* synthetic */ Context f() {
        return super.f();
    }

    @Override // com.google.android.gms.measurement.internal.d4, com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ void g() {
        super.g();
    }

    @Override // com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ i h() {
        return super.h();
    }

    @Override // com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ u3 i() {
        return super.i();
    }

    @Override // com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ s9 j() {
        return super.j();
    }

    @Override // com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ k4 k() {
        return super.k();
    }

    @Override // com.google.android.gms.measurement.internal.x5, com.google.android.gms.measurement.internal.z5
    public final /* bridge */ /* synthetic */ g l() {
        return super.l();
    }

    @Override // com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ ga m() {
        return super.m();
    }

    @Override // com.google.android.gms.measurement.internal.d4
    public final /* bridge */ /* synthetic */ z n() {
        return super.n();
    }

    @Override // com.google.android.gms.measurement.internal.d4
    public final /* bridge */ /* synthetic */ i6 o() {
        return super.o();
    }

    @Override // com.google.android.gms.measurement.internal.d4
    public final /* bridge */ /* synthetic */ t3 p() {
        return super.p();
    }

    @Override // com.google.android.gms.measurement.internal.x5, com.google.android.gms.measurement.internal.z5
    public final /* bridge */ /* synthetic */ fa q() {
        return super.q();
    }

    @Override // com.google.android.gms.measurement.internal.d4
    public final /* bridge */ /* synthetic */ r7 r() {
        return super.r();
    }

    @Override // com.google.android.gms.measurement.internal.d4
    public final /* bridge */ /* synthetic */ m7 s() {
        return super.s();
    }

    @Override // com.google.android.gms.measurement.internal.d4
    public final /* bridge */ /* synthetic */ s3 t() {
        return super.t();
    }

    @Override // com.google.android.gms.measurement.internal.d4
    public final /* bridge */ /* synthetic */ t8 u() {
        return super.u();
    }

    @Override // com.google.android.gms.measurement.internal.d4, com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ void c() {
        super.c();
    }

    @MainThread
    public final void b(Activity activity, Bundle bundle) {
        n7 n7Var;
        if (bundle != null && (n7Var = this.f.get(activity)) != null) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("id", n7Var.f6586c);
            bundle2.putString("name", n7Var.f6584a);
            bundle2.putString("referrer_name", n7Var.f6585b);
            bundle.putBundle("com.google.app_measurement.screen_service", bundle2);
        }
    }

    @Override // com.google.android.gms.measurement.internal.d4, com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ void d() {
        super.d();
    }

    @Override // com.google.android.gms.measurement.internal.x5, com.google.android.gms.measurement.internal.z5
    public final /* bridge */ /* synthetic */ w3 b() {
        return super.b();
    }

    @MainThread
    private final void a(Activity activity, n7 n7Var, boolean z) {
        n7 n7Var2 = this.f6571d == null ? this.e : this.f6571d;
        if (n7Var.f6585b == null) {
            n7Var = new n7(n7Var.f6584a, a(activity.getClass().getCanonicalName()), n7Var.f6586c);
        }
        this.e = this.f6571d;
        this.f6571d = n7Var;
        a().a(new p7(this, z, n7Var2, n7Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public final void a(@NonNull n7 n7Var, boolean z) {
        n().a(l().a());
        if (u().a(n7Var.f6587d, z)) {
            n7Var.f6587d = false;
        }
    }

    public static void a(n7 n7Var, Bundle bundle, boolean z) {
        if (bundle != null && n7Var != null && (!bundle.containsKey("_sc") || z)) {
            String str = n7Var.f6584a;
            if (str != null) {
                bundle.putString("_sn", str);
            } else {
                bundle.remove("_sn");
            }
            bundle.putString("_sc", n7Var.f6585b);
            bundle.putLong("_si", n7Var.f6586c);
        } else if (bundle != null && n7Var == null && z) {
            bundle.remove("_sn");
            bundle.remove("_sc");
            bundle.remove("_si");
        }
    }

    @WorkerThread
    public final void a(String str, n7 n7Var) {
        g();
        synchronized (this) {
            if (this.h == null || this.h.equals(str) || n7Var != null) {
                this.h = str;
                this.g = n7Var;
            }
        }
    }

    @VisibleForTesting
    private static String a(String str) {
        String[] split = str.split("\\.");
        String str2 = split.length > 0 ? split[split.length - 1] : "";
        return str2.length() > 100 ? str2.substring(0, 100) : str2;
    }

    @MainThread
    public final void a(Activity activity, Bundle bundle) {
        Bundle bundle2;
        if (bundle != null && (bundle2 = bundle.getBundle("com.google.app_measurement.screen_service")) != null) {
            this.f.put(activity, new n7(bundle2.getString("name"), bundle2.getString("referrer_name"), bundle2.getLong("id")));
        }
    }

    @MainThread
    public final void a(Activity activity) {
        a(activity, d(activity), false);
        z n = n();
        n.a().a(new a1(n, n.l().a()));
    }

    @Override // com.google.android.gms.measurement.internal.x5, com.google.android.gms.measurement.internal.z5
    public final /* bridge */ /* synthetic */ y4 a() {
        return super.a();
    }
}
