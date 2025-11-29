package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzmb;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzfj extends zzgx {
    @VisibleForTesting

    /* renamed from: c */
    public static final Pair<String, Long> f21426c = new Pair<>("", 0L);

    /* renamed from: d */
    public SharedPreferences f21431d;

    /* renamed from: e */
    public zzfm f21432e;

    /* renamed from: n */
    public String f21441n;

    /* renamed from: o */
    public boolean f21442o;

    /* renamed from: p */
    public long f21443p;

    /* renamed from: w */
    public boolean f21450w;

    /* renamed from: f */
    public final zzfn f21433f = new zzfn(this, "last_upload", 0);

    /* renamed from: g */
    public final zzfn f21434g = new zzfn(this, "last_upload_attempt", 0);

    /* renamed from: h */
    public final zzfn f21435h = new zzfn(this, "backoff", 0);

    /* renamed from: i */
    public final zzfn f21436i = new zzfn(this, "last_delete_stale", 0);

    /* renamed from: q */
    public final zzfn f21444q = new zzfn(this, "time_before_start", 10000);

    /* renamed from: r */
    public final zzfn f21445r = new zzfn(this, "session_timeout", 1800000);

    /* renamed from: s */
    public final zzfl f21446s = new zzfl(this, "start_new_session", true);

    /* renamed from: v */
    public final zzfn f21449v = new zzfn(this, "last_pause_time", 0);

    /* renamed from: t */
    public final zzfp f21447t = new zzfp(this, "non_personalized_ads", null);

    /* renamed from: u */
    public final zzfl f21448u = new zzfl(this, "allow_remote_dynamite", false);

    /* renamed from: j */
    public final zzfn f21437j = new zzfn(this, "midnight_offset", 0);

    /* renamed from: k */
    public final zzfn f21438k = new zzfn(this, "first_open_time", 0);

    /* renamed from: l */
    public final zzfn f21439l = new zzfn(this, "app_install_time", 0);

    /* renamed from: m */
    public final zzfp f21440m = new zzfp(this, "app_instance_id", null);

    /* renamed from: x */
    public zzfl f21451x = new zzfl(this, "app_backgrounded", false);

    /* renamed from: y */
    public zzfl f21452y = new zzfl(this, "deep_link_retrieval_complete", false);

    /* renamed from: z */
    public zzfn f21453z = new zzfn(this, "deep_link_retrieval_attempts", 0);

    /* renamed from: A */
    public final zzfp f21427A = new zzfp(this, "firebase_feature_rollouts", null);

    /* renamed from: B */
    public final zzfp f21428B = new zzfp(this, "deferred_attribution_cache", null);

    /* renamed from: C */
    public final zzfn f21429C = new zzfn(this, "deferred_attribution_cache_timestamp", 0);

    /* renamed from: D */
    public final zzfk f21430D = new zzfk(this, "default_event_parameters", null);

    public zzfj(zzgb zzgbVar) {
        super(zzgbVar);
    }

    @WorkerThread
    /* renamed from: A */
    public final String m22489A() {
        mo22342c();
        String string = m22477s().getString("previous_os_version", null);
        m22341d().m22336n();
        String str = Build.VERSION.RELEASE;
        if (!TextUtils.isEmpty(str) && !str.equals(string)) {
            SharedPreferences.Editor edit = m22477s().edit();
            edit.putString("previous_os_version", str);
            edit.apply();
        }
        return string;
    }

    @WorkerThread
    /* renamed from: B */
    public final boolean m22488B() {
        return this.f21431d.contains("deferred_analytics_collection");
    }

    @NonNull
    @WorkerThread
    /* renamed from: a */
    public final Pair<String, Boolean> m22483a(String str) {
        mo22342c();
        long a = mo22132a().mo24757a();
        String str2 = this.f21441n;
        if (str2 != null && a < this.f21443p) {
            return new Pair<>(str2, Boolean.valueOf(this.f21442o));
        }
        this.f21443p = a + m22337l().m21917e(str);
        AdvertisingIdClient.m25003a(true);
        try {
            AdvertisingIdClient.Info a2 = AdvertisingIdClient.m25007a(mo22088f());
            if (a2 != null) {
                this.f21441n = a2.m24999a();
                this.f21442o = a2.m24998b();
            }
            if (this.f21441n == null) {
                this.f21441n = "";
            }
        } catch (Exception e) {
            mo22086h().m22569z().m22566a("Unable to get advertising id", e);
            this.f21441n = "";
        }
        AdvertisingIdClient.m25003a(false);
        return new Pair<>(this.f21441n, Boolean.valueOf(this.f21442o));
    }

    @WorkerThread
    /* renamed from: b */
    public final void m22480b(String str) {
        mo22342c();
        SharedPreferences.Editor edit = m22477s().edit();
        edit.putString("gmp_app_id", str);
        edit.apply();
    }

    @WorkerThread
    /* renamed from: c */
    public final void m22478c(String str) {
        mo22342c();
        SharedPreferences.Editor edit = m22477s().edit();
        edit.putString("admob_app_id", str);
        edit.apply();
    }

    @Override // com.google.android.gms.measurement.internal.zzgx
    @WorkerThread
    /* renamed from: m */
    public final void mo21964m() {
        this.f21431d = mo22088f().getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
        this.f21450w = this.f21431d.getBoolean("has_been_opened", false);
        if (!this.f21450w) {
            SharedPreferences.Editor edit = this.f21431d.edit();
            edit.putBoolean("has_been_opened", true);
            edit.apply();
        }
        this.f21432e = new zzfm(this, "health_monitor", Math.max(0L, zzat.f21173d.m22624a(null).longValue()));
    }

    @Override // com.google.android.gms.measurement.internal.zzgx
    /* renamed from: q */
    public final boolean mo21963q() {
        return true;
    }

    @VisibleForTesting
    @WorkerThread
    /* renamed from: s */
    public final SharedPreferences m22477s() {
        mo22342c();
        m22336n();
        return this.f21431d;
    }

    @WorkerThread
    /* renamed from: t */
    public final String m22476t() {
        mo22342c();
        return m22477s().getString("gmp_app_id", null);
    }

    @WorkerThread
    /* renamed from: u */
    public final String m22475u() {
        mo22342c();
        return m22477s().getString("admob_app_id", null);
    }

    @WorkerThread
    /* renamed from: v */
    public final Boolean m22474v() {
        mo22342c();
        if (!m22477s().contains("use_service")) {
            return null;
        }
        return Boolean.valueOf(m22477s().getBoolean("use_service", false));
    }

    @WorkerThread
    /* renamed from: w */
    public final void m22473w() {
        mo22342c();
        Boolean x = m22472x();
        SharedPreferences.Editor edit = m22477s().edit();
        edit.clear();
        edit.apply();
        if (x != null) {
            m22484a(x);
        }
    }

    @WorkerThread
    /* renamed from: x */
    public final Boolean m22472x() {
        mo22342c();
        if (m22477s().contains("measurement_enabled")) {
            return Boolean.valueOf(m22477s().getBoolean("measurement_enabled", true));
        }
        return null;
    }

    @WorkerThread
    /* renamed from: y */
    public final Boolean m22471y() {
        if (!zzmb.m23010a() || !m22337l().m21929a(zzat.f21153Ra)) {
            return null;
        }
        mo22342c();
        if (m22477s().contains("measurement_enabled_from_api")) {
            return Boolean.valueOf(m22477s().getBoolean("measurement_enabled_from_api", true));
        }
        return null;
    }

    @WorkerThread
    /* renamed from: z */
    public final zzad m22470z() {
        mo22342c();
        return zzad.m22768a(m22477s().getString("consent_settings", "G1"));
    }

    @WorkerThread
    /* renamed from: b */
    public final void m22481b(Boolean bool) {
        if (zzmb.m23010a() && m22337l().m21929a(zzat.f21153Ra)) {
            mo22342c();
            SharedPreferences.Editor edit = m22477s().edit();
            if (bool != null) {
                edit.putBoolean("measurement_enabled_from_api", bool.booleanValue());
            } else {
                edit.remove("measurement_enabled_from_api");
            }
            edit.apply();
        }
    }

    @WorkerThread
    /* renamed from: b */
    public final void m22479b(boolean z) {
        mo22342c();
        mo22086h().m22590A().m22566a("App measurement setting deferred collection", Boolean.valueOf(z));
        SharedPreferences.Editor edit = m22477s().edit();
        edit.putBoolean("deferred_analytics_collection", z);
        edit.apply();
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22482a(boolean z) {
        mo22342c();
        SharedPreferences.Editor edit = m22477s().edit();
        edit.putBoolean("use_service", z);
        edit.apply();
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22484a(Boolean bool) {
        mo22342c();
        SharedPreferences.Editor edit = m22477s().edit();
        if (bool != null) {
            edit.putBoolean("measurement_enabled", bool.booleanValue());
        } else {
            edit.remove("measurement_enabled");
        }
        edit.apply();
    }

    @WorkerThread
    /* renamed from: a */
    public final boolean m22485a(zzad zzadVar, int i) {
        if (!zzmb.m23010a() || !m22337l().m21929a(zzat.f21153Ra)) {
            return false;
        }
        mo22342c();
        if (!m22487a(i)) {
            return false;
        }
        SharedPreferences.Editor edit = m22477s().edit();
        edit.putString("consent_settings", zzadVar.m22775a());
        edit.putInt("consent_source", i);
        edit.apply();
        return true;
    }

    @WorkerThread
    /* renamed from: a */
    public final boolean m22487a(int i) {
        return zzad.m22773a(i, m22477s().getInt("consent_source", 100));
    }

    /* renamed from: a */
    public final boolean m22486a(long j) {
        return j - this.f21445r.m22460a() > this.f21449v.m22460a();
    }
}
