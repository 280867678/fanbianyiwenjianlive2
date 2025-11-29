package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import androidx.work.WorkRequest;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.p183b.p184a.C2534a;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.Locale;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.ek */
/* loaded from: classes.dex */
public final class C3604ek extends AbstractC3643fw {
    @VisibleForTesting

    /* renamed from: a */
    static final Pair<String, Long> f20826a = new Pair<>("", 0L);

    /* renamed from: A */
    private boolean f20827A;

    /* renamed from: B */
    private long f20828B;

    /* renamed from: b */
    public C3608eo f20829b;

    /* renamed from: s */
    public boolean f20846s;

    /* renamed from: y */
    private SharedPreferences f20851y;

    /* renamed from: z */
    private String f20852z;

    /* renamed from: c */
    public final C3605el f20830c = new C3605el(this, "last_upload", 0);

    /* renamed from: d */
    public final C3605el f20831d = new C3605el(this, "last_upload_attempt", 0);

    /* renamed from: e */
    public final C3605el f20832e = new C3605el(this, "backoff", 0);

    /* renamed from: f */
    public final C3605el f20833f = new C3605el(this, "last_delete_stale", 0);

    /* renamed from: k */
    public final C3605el f20838k = new C3605el(this, "time_before_start", WorkRequest.f8541e);

    /* renamed from: l */
    public final C3605el f20839l = new C3605el(this, "session_timeout", 1800000);

    /* renamed from: m */
    public final C3606em f20840m = new C3606em(this, "start_new_session", true);

    /* renamed from: q */
    public final C3605el f20844q = new C3605el(this, "last_pause_time", 0);

    /* renamed from: r */
    public final C3605el f20845r = new C3605el(this, "time_active", 0);

    /* renamed from: n */
    public final C3607en f20841n = new C3607en(this, "non_personalized_ads", null);

    /* renamed from: o */
    public final C3606em f20842o = new C3606em(this, "use_dynamite_api", false);

    /* renamed from: p */
    public final C3606em f20843p = new C3606em(this, "allow_remote_dynamite", false);

    /* renamed from: g */
    public final C3605el f20834g = new C3605el(this, "midnight_offset", 0);

    /* renamed from: h */
    public final C3605el f20835h = new C3605el(this, "first_open_time", 0);

    /* renamed from: i */
    public final C3605el f20836i = new C3605el(this, "app_install_time", 0);

    /* renamed from: j */
    public final C3607en f20837j = new C3607en(this, "app_instance_id", null);

    /* renamed from: t */
    public C3606em f20847t = new C3606em(this, "app_backgrounded", false);

    /* renamed from: u */
    public C3606em f20848u = new C3606em(this, "deep_link_retrieval_complete", false);

    /* renamed from: v */
    public C3605el f20849v = new C3605el(this, "deep_link_retrieval_attempts", 0);

    /* renamed from: w */
    public final C3607en f20850w = new C3607en(this, "firebase_feature_rollouts", null);

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    @WorkerThread
    /* renamed from: a */
    public final Pair<String, Boolean> m16415a(String str) {
        mo15665j();
        long b = mo15663l().mo18445b();
        String str2 = this.f20852z;
        if (str2 != null && b < this.f20828B) {
            return new Pair<>(str2, Boolean.valueOf(this.f20827A));
        }
        this.f20828B = b + mo15692B_().m15831a(str, C3769o.f21473e);
        C2534a.m19915a(true);
        try {
            C2534a.C2535a a = C2534a.m19919a(mo15686H_());
            if (a != null) {
                this.f20852z = a.m19908a();
                this.f20827A = a.m19907b();
            }
            if (this.f20852z == null) {
                this.f20852z = "";
            }
        } catch (Exception e) {
            mo15690D_().m16432w().m16428a("Unable to get advertising id", e);
            this.f20852z = "";
        }
        C2534a.m19915a(false);
        return new Pair<>(this.f20852z, Boolean.valueOf(this.f20827A));
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3643fw
    /* renamed from: a */
    protected final boolean mo15925a() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: b */
    public final String m16413b(String str) {
        mo15665j();
        String str2 = (String) m16415a(str).first;
        MessageDigest e = C3748js.m15870e();
        if (e == null) {
            return null;
        }
        return String.format(Locale.US, "%032X", new BigInteger(1, e.digest(str2.getBytes())));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3604ek(C3622fb fbVar) {
        super(fbVar);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3643fw
    @WorkerThread
    /* renamed from: b */
    protected final void mo15885b() {
        this.f20851y = mo15686H_().getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
        this.f20846s = this.f20851y.getBoolean("has_been_opened", false);
        if (!this.f20846s) {
            SharedPreferences.Editor edit = this.f20851y.edit();
            edit.putBoolean("has_been_opened", true);
            edit.apply();
        }
        this.f20829b = new C3608eo(this, "health_monitor", Math.max(0L, C3769o.f21474f.m16482a(null).longValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    /* renamed from: y */
    public final SharedPreferences m16399y() {
        mo15665j();
        m16219A();
        return this.f20851y;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: c */
    public final void m16410c(String str) {
        mo15665j();
        SharedPreferences.Editor edit = m16399y().edit();
        edit.putString("gmp_app_id", str);
        edit.apply();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: c */
    public final String m16411c() {
        mo15665j();
        return m16399y().getString("gmp_app_id", null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: d */
    public final void m16407d(String str) {
        mo15665j();
        SharedPreferences.Editor edit = m16399y().edit();
        edit.putString("admob_app_id", str);
        edit.apply();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: d */
    public final String m16408d() {
        mo15665j();
        return m16399y().getString("admob_app_id", null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: e */
    public final Boolean m16405e() {
        mo15665j();
        if (!m16399y().contains("use_service")) {
            return null;
        }
        return Boolean.valueOf(m16399y().getBoolean("use_service", false));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: a */
    public final void m16414a(boolean z) {
        mo15665j();
        mo15690D_().m16431x().m16428a("Setting useService", Boolean.valueOf(z));
        SharedPreferences.Editor edit = m16399y().edit();
        edit.putBoolean("use_service", z);
        edit.apply();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: f */
    public final void m16404f() {
        mo15665j();
        mo15690D_().m16431x().m16429a("Clearing collection preferences.");
        if (mo15692B_().m15834a(C3769o.f21452ai)) {
            Boolean u = m16403u();
            SharedPreferences.Editor edit = m16399y().edit();
            edit.clear();
            edit.apply();
            if (u != null) {
                m16412b(u.booleanValue());
                return;
            }
            return;
        }
        boolean contains = m16399y().contains("measurement_enabled");
        boolean z = true;
        if (contains) {
            z = m16409c(true);
        }
        SharedPreferences.Editor edit2 = m16399y().edit();
        edit2.clear();
        edit2.apply();
        if (contains) {
            m16412b(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: b */
    public final void m16412b(boolean z) {
        mo15665j();
        mo15690D_().m16431x().m16428a("Setting measurementEnabled", Boolean.valueOf(z));
        SharedPreferences.Editor edit = m16399y().edit();
        edit.putBoolean("measurement_enabled", z);
        edit.apply();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: c */
    public final boolean m16409c(boolean z) {
        mo15665j();
        return m16399y().getBoolean("measurement_enabled", z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: u */
    public final Boolean m16403u() {
        mo15665j();
        if (m16399y().contains("measurement_enabled")) {
            return Boolean.valueOf(m16399y().getBoolean("measurement_enabled", true));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @WorkerThread
    /* renamed from: v */
    public final String m16402v() {
        mo15665j();
        String string = m16399y().getString("previous_os_version", null);
        mo15664k().m16219A();
        String str = Build.VERSION.RELEASE;
        if (!TextUtils.isEmpty(str) && !str.equals(string)) {
            SharedPreferences.Editor edit = m16399y().edit();
            edit.putString("previous_os_version", str);
            edit.apply();
        }
        return string;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: d */
    public final void m16406d(boolean z) {
        mo15665j();
        mo15690D_().m16431x().m16428a("Updating deferred analytics collection", Boolean.valueOf(z));
        SharedPreferences.Editor edit = m16399y().edit();
        edit.putBoolean("deferred_analytics_collection", z);
        edit.apply();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: w */
    public final boolean m16401w() {
        mo15665j();
        return m16399y().getBoolean("deferred_analytics_collection", false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: x */
    public final boolean m16400x() {
        return this.f20851y.contains("deferred_analytics_collection");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final boolean m16417a(long j) {
        return j - this.f20839l.m16398a() > this.f20844q.m16398a();
    }
}
