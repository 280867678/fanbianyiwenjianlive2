package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import androidx.work.s;
import c.c.a.a.b.a.a;
import com.google.android.gms.common.util.VisibleForTesting;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.Locale;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class k4 extends w5 {
    @VisibleForTesting
    static final Pair<String, Long> C = new Pair<>("", 0L);

    /* renamed from: c  reason: collision with root package name */
    private SharedPreferences f6533c;

    /* renamed from: d  reason: collision with root package name */
    public o4 f6534d;
    private String m;
    private boolean n;
    private long o;
    public boolean x;
    public final l4 e = new l4(this, "last_upload", 0);
    public final l4 f = new l4(this, "last_upload_attempt", 0);
    public final l4 g = new l4(this, "backoff", 0);
    public final l4 h = new l4(this, "last_delete_stale", 0);
    public final l4 p = new l4(this, "time_before_start", s.f);
    public final l4 q = new l4(this, "session_timeout", 1800000);
    public final m4 r = new m4(this, "start_new_session", true);
    public final l4 v = new l4(this, "last_pause_time", 0);
    public final l4 w = new l4(this, "time_active", 0);
    public final n4 s = new n4(this, "non_personalized_ads", null);
    public final m4 t = new m4(this, "use_dynamite_api", false);
    public final m4 u = new m4(this, "allow_remote_dynamite", false);
    public final l4 i = new l4(this, "midnight_offset", 0);
    public final l4 j = new l4(this, "first_open_time", 0);
    public final l4 k = new l4(this, "app_install_time", 0);
    public final n4 l = new n4(this, "app_instance_id", null);
    public m4 y = new m4(this, "app_backgrounded", false);
    public m4 z = new m4(this, "deep_link_retrieval_complete", false);
    public l4 A = new l4(this, "deep_link_retrieval_attempts", 0);
    public final n4 B = new n4(this, "firebase_feature_rollouts", null);

    /* JADX INFO: Access modifiers changed from: package-private */
    public k4(b5 b5Var) {
        super(b5Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public final SharedPreferences C() {
        g();
        o();
        return this.f6533c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final boolean A() {
        g();
        return C().getBoolean("deferred_analytics_collection", false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final boolean B() {
        return this.f6533c.contains("deferred_analytics_collection");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    @WorkerThread
    public final Pair<String, Boolean> a(String str) {
        g();
        long a2 = l().a();
        String str2 = this.m;
        if (str2 != null && a2 < this.o) {
            return new Pair<>(str2, Boolean.valueOf(this.n));
        }
        this.o = a2 + m().a(str, o.i);
        a.a(true);
        try {
            a.C0094a a3 = a.a(f());
            if (a3 != null) {
                this.m = a3.a();
                this.n = a3.b();
            }
            if (this.m == null) {
                this.m = "";
            }
        } catch (Exception e) {
            b().B().a("Unable to get advertising id", e);
            this.m = "";
        }
        a.a(false);
        return new Pair<>(this.m, Boolean.valueOf(this.n));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final String b(String str) {
        g();
        String str2 = (String) a(str).first;
        MessageDigest z = s9.z();
        if (z == null) {
            return null;
        }
        return String.format(Locale.US, "%032X", new BigInteger(1, z.digest(str2.getBytes())));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final void c(String str) {
        g();
        SharedPreferences.Editor edit = C().edit();
        edit.putString("gmp_app_id", str);
        edit.apply();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final void d(String str) {
        g();
        SharedPreferences.Editor edit = C().edit();
        edit.putString("admob_app_id", str);
        edit.apply();
    }

    @Override // com.google.android.gms.measurement.internal.w5
    @WorkerThread
    protected final void n() {
        this.f6533c = f().getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
        this.x = this.f6533c.getBoolean("has_been_opened", false);
        if (!this.x) {
            SharedPreferences.Editor edit = this.f6533c.edit();
            edit.putBoolean("has_been_opened", true);
            edit.apply();
        }
        this.f6534d = new o4(this, "health_monitor", Math.max(0L, o.j.a(null).longValue()));
    }

    @Override // com.google.android.gms.measurement.internal.w5
    protected final boolean s() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final String u() {
        g();
        return C().getString("gmp_app_id", null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final String v() {
        g();
        return C().getString("admob_app_id", null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final Boolean w() {
        g();
        if (!C().contains("use_service")) {
            return null;
        }
        return Boolean.valueOf(C().getBoolean("use_service", false));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final void x() {
        g();
        b().C().a("Clearing collection preferences.");
        if (m().a(o.m0)) {
            Boolean y = y();
            SharedPreferences.Editor edit = C().edit();
            edit.clear();
            edit.apply();
            if (y != null) {
                b(y.booleanValue());
                return;
            }
            return;
        }
        boolean contains = C().contains("measurement_enabled");
        boolean z = true;
        if (contains) {
            z = c(true);
        }
        SharedPreferences.Editor edit2 = C().edit();
        edit2.clear();
        edit2.apply();
        if (contains) {
            b(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final Boolean y() {
        g();
        if (C().contains("measurement_enabled")) {
            return Boolean.valueOf(C().getBoolean("measurement_enabled", true));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @WorkerThread
    public final String z() {
        g();
        String string = C().getString("previous_os_version", null);
        h().o();
        String str = Build.VERSION.RELEASE;
        if (!TextUtils.isEmpty(str) && !str.equals(string)) {
            SharedPreferences.Editor edit = C().edit();
            edit.putString("previous_os_version", str);
            edit.apply();
        }
        return string;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final void b(boolean z) {
        g();
        b().C().a("Setting measurementEnabled", Boolean.valueOf(z));
        SharedPreferences.Editor edit = C().edit();
        edit.putBoolean("measurement_enabled", z);
        edit.apply();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final boolean c(boolean z) {
        g();
        return C().getBoolean("measurement_enabled", z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final void d(boolean z) {
        g();
        b().C().a("Updating deferred analytics collection", Boolean.valueOf(z));
        SharedPreferences.Editor edit = C().edit();
        edit.putBoolean("deferred_analytics_collection", z);
        edit.apply();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final void a(boolean z) {
        g();
        b().C().a("Setting useService", Boolean.valueOf(z));
        SharedPreferences.Editor edit = C().edit();
        edit.putBoolean("use_service", z);
        edit.apply();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean a(long j) {
        return j - this.q.a() > this.v.a();
    }
}
