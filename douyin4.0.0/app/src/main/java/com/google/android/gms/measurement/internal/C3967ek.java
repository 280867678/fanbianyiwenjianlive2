package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import androidx.work.WorkRequest;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.p203b.p204a.C2897a;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.Locale;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.ek */
/* loaded from: classes.dex */
public final class C3967ek extends AbstractC4006fw {
    @VisibleForTesting

    /* renamed from: a */
    static final Pair<String, Long> f22852a = new Pair<>("", 0L);

    /* renamed from: A */
    private boolean f22853A;

    /* renamed from: B */
    private long f22854B;

    /* renamed from: b */
    public C3971eo f22855b;

    /* renamed from: s */
    public boolean f22872s;

    /* renamed from: y */
    private SharedPreferences f22877y;

    /* renamed from: z */
    private String f22878z;

    /* renamed from: c */
    public final C3968el f22856c = new C3968el(this, "last_upload", 0);

    /* renamed from: d */
    public final C3968el f22857d = new C3968el(this, "last_upload_attempt", 0);

    /* renamed from: e */
    public final C3968el f22858e = new C3968el(this, "backoff", 0);

    /* renamed from: f */
    public final C3968el f22859f = new C3968el(this, "last_delete_stale", 0);

    /* renamed from: k */
    public final C3968el f22864k = new C3968el(this, "time_before_start", WorkRequest.f10064e);

    /* renamed from: l */
    public final C3968el f22865l = new C3968el(this, "session_timeout", 1800000);

    /* renamed from: m */
    public final C3969em f22866m = new C3969em(this, "start_new_session", true);

    /* renamed from: q */
    public final C3968el f22870q = new C3968el(this, "last_pause_time", 0);

    /* renamed from: r */
    public final C3968el f22871r = new C3968el(this, "time_active", 0);

    /* renamed from: n */
    public final C3970en f22867n = new C3970en(this, "non_personalized_ads", null);

    /* renamed from: o */
    public final C3969em f22868o = new C3969em(this, "use_dynamite_api", false);

    /* renamed from: p */
    public final C3969em f22869p = new C3969em(this, "allow_remote_dynamite", false);

    /* renamed from: g */
    public final C3968el f22860g = new C3968el(this, "midnight_offset", 0);

    /* renamed from: h */
    public final C3968el f22861h = new C3968el(this, "first_open_time", 0);

    /* renamed from: i */
    public final C3968el f22862i = new C3968el(this, "app_install_time", 0);

    /* renamed from: j */
    public final C3970en f22863j = new C3970en(this, "app_instance_id", null);

    /* renamed from: t */
    public C3969em f22873t = new C3969em(this, "app_backgrounded", false);

    /* renamed from: u */
    public C3969em f22874u = new C3969em(this, "deep_link_retrieval_complete", false);

    /* renamed from: v */
    public C3968el f22875v = new C3968el(this, "deep_link_retrieval_attempts", 0);

    /* renamed from: w */
    public final C3970en f22876w = new C3970en(this, "firebase_feature_rollouts", null);

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    @WorkerThread
    /* renamed from: a */
    public final Pair<String, Boolean> m19000a(String str) {
        mo18251j();
        long b = mo18249l().mo21030b();
        String str2 = this.f22878z;
        if (str2 != null && b < this.f22854B) {
            return new Pair<>(str2, Boolean.valueOf(this.f22853A));
        }
        this.f22854B = b + mo18278A_().m18416a(str, C4132o.f23499e);
        C2897a.m22500a(true);
        try {
            C2897a.C2898a a = C2897a.m22504a(mo18272G_());
            if (a != null) {
                this.f22878z = a.m22493a();
                this.f22853A = a.m22492b();
            }
            if (this.f22878z == null) {
                this.f22878z = "";
            }
        } catch (Exception e) {
            mo18276C_().m19017w().m19013a("Unable to get advertising id", e);
            this.f22878z = "";
        }
        C2897a.m22500a(false);
        return new Pair<>(this.f22878z, Boolean.valueOf(this.f22853A));
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC4006fw
    /* renamed from: a */
    protected final boolean mo18510a() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: b */
    public final String m18998b(String str) {
        mo18251j();
        String str2 = (String) m19000a(str).first;
        MessageDigest e = C4111js.m18455e();
        if (e == null) {
            return null;
        }
        return String.format(Locale.US, "%032X", new BigInteger(1, e.digest(str2.getBytes())));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3967ek(C3985fb fbVar) {
        super(fbVar);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC4006fw
    @WorkerThread
    /* renamed from: b */
    protected final void mo18470b() {
        this.f22877y = mo18272G_().getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
        this.f22872s = this.f22877y.getBoolean("has_been_opened", false);
        if (!this.f22872s) {
            SharedPreferences.Editor edit = this.f22877y.edit();
            edit.putBoolean("has_been_opened", true);
            edit.apply();
        }
        this.f22855b = new C3971eo(this, "health_monitor", Math.max(0L, C4132o.f23500f.m19067a(null).longValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    /* renamed from: y */
    public final SharedPreferences m18984y() {
        mo18251j();
        m18804A();
        return this.f22877y;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: c */
    public final void m18995c(String str) {
        mo18251j();
        SharedPreferences.Editor edit = m18984y().edit();
        edit.putString("gmp_app_id", str);
        edit.apply();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: c */
    public final String m18996c() {
        mo18251j();
        return m18984y().getString("gmp_app_id", null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: d */
    public final void m18992d(String str) {
        mo18251j();
        SharedPreferences.Editor edit = m18984y().edit();
        edit.putString("admob_app_id", str);
        edit.apply();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: d */
    public final String m18993d() {
        mo18251j();
        return m18984y().getString("admob_app_id", null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: e */
    public final Boolean m18990e() {
        mo18251j();
        if (!m18984y().contains("use_service")) {
            return null;
        }
        return Boolean.valueOf(m18984y().getBoolean("use_service", false));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: a */
    public final void m18999a(boolean z) {
        mo18251j();
        mo18276C_().m19016x().m19013a("Setting useService", Boolean.valueOf(z));
        SharedPreferences.Editor edit = m18984y().edit();
        edit.putBoolean("use_service", z);
        edit.apply();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: f */
    public final void m18989f() {
        mo18251j();
        mo18276C_().m19016x().m19014a("Clearing collection preferences.");
        if (mo18278A_().m18419a(C4132o.f23478ai)) {
            Boolean u = m18988u();
            SharedPreferences.Editor edit = m18984y().edit();
            edit.clear();
            edit.apply();
            if (u != null) {
                m18997b(u.booleanValue());
                return;
            }
            return;
        }
        boolean contains = m18984y().contains("measurement_enabled");
        boolean z = true;
        if (contains) {
            z = m18994c(true);
        }
        SharedPreferences.Editor edit2 = m18984y().edit();
        edit2.clear();
        edit2.apply();
        if (contains) {
            m18997b(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: b */
    public final void m18997b(boolean z) {
        mo18251j();
        mo18276C_().m19016x().m19013a("Setting measurementEnabled", Boolean.valueOf(z));
        SharedPreferences.Editor edit = m18984y().edit();
        edit.putBoolean("measurement_enabled", z);
        edit.apply();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: c */
    public final boolean m18994c(boolean z) {
        mo18251j();
        return m18984y().getBoolean("measurement_enabled", z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: u */
    public final Boolean m18988u() {
        mo18251j();
        if (m18984y().contains("measurement_enabled")) {
            return Boolean.valueOf(m18984y().getBoolean("measurement_enabled", true));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @WorkerThread
    /* renamed from: v */
    public final String m18987v() {
        mo18251j();
        String string = m18984y().getString("previous_os_version", null);
        mo18250k().m18804A();
        String str = Build.VERSION.RELEASE;
        if (!TextUtils.isEmpty(str) && !str.equals(string)) {
            SharedPreferences.Editor edit = m18984y().edit();
            edit.putString("previous_os_version", str);
            edit.apply();
        }
        return string;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: d */
    public final void m18991d(boolean z) {
        mo18251j();
        mo18276C_().m19016x().m19013a("Updating deferred analytics collection", Boolean.valueOf(z));
        SharedPreferences.Editor edit = m18984y().edit();
        edit.putBoolean("deferred_analytics_collection", z);
        edit.apply();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: w */
    public final boolean m18986w() {
        mo18251j();
        return m18984y().getBoolean("deferred_analytics_collection", false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: x */
    public final boolean m18985x() {
        return this.f22877y.contains("deferred_analytics_collection");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final boolean m19002a(long j) {
        return j - this.f22865l.m18983a() > this.f22870q.m18983a();
    }
}
