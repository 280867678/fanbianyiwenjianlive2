package tencent.p558r7;

import android.content.SharedPreferences;
import android.util.Pair;
import java.util.Objects;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.n4 */
/* loaded from: classes.dex */
public final class C4925n4 extends AbstractC4807d6 {

    /* renamed from: x */
    public static final Pair f19210x = new Pair("", 0L);

    /* renamed from: c */
    public SharedPreferences f19211c;

    /* renamed from: d */
    public C4901l4 f19212d;

    /* renamed from: h */
    public String f19216h;

    /* renamed from: i */
    public boolean f19217i;

    /* renamed from: j */
    public long f19218j;

    /* renamed from: p */
    public boolean f19224p;

    /* renamed from: k */
    public final C4889k4 f19219k = new C4889k4(this, "session_timeout", 1800000);

    /* renamed from: l */
    public final C4865i4 f19220l = new C4865i4(this, "start_new_session", true);

    /* renamed from: o */
    public final C4889k4 f19223o = new C4889k4(this, "last_pause_time", 0);

    /* renamed from: m */
    public final C4913m4 f19221m = new C4913m4(this, "non_personalized_ads");

    /* renamed from: n */
    public final C4865i4 f19222n = new C4865i4(this, "allow_remote_dynamite", false);

    /* renamed from: e */
    public final C4889k4 f19213e = new C4889k4(this, "first_open_time", 0);

    /* renamed from: f */
    public final C4889k4 f19214f = new C4889k4(this, "app_install_time", 0);

    /* renamed from: g */
    public final C4913m4 f19215g = new C4913m4(this, "app_instance_id");

    /* renamed from: q */
    public final C4865i4 f19225q = new C4865i4(this, "app_backgrounded", false);

    /* renamed from: r */
    public final C4865i4 f19226r = new C4865i4(this, "deep_link_retrieval_complete", false);

    /* renamed from: s */
    public final C4889k4 f19227s = new C4889k4(this, "deep_link_retrieval_attempts", 0);

    /* renamed from: t */
    public final C4913m4 f19228t = new C4913m4(this, "firebase_feature_rollouts");

    /* renamed from: u */
    public final C4913m4 f19229u = new C4913m4(this, "deferred_attribution_cache");

    /* renamed from: v */
    public final C4889k4 f19230v = new C4889k4(this, "deferred_attribution_cache_timestamp", 0);

    /* renamed from: w */
    public final C4877j4 f19231w = new C4877j4(this);

    public C4925n4(C4866i5 i5Var) {
        super(i5Var);
    }

    @Override // tencent.p558r7.AbstractC4807d6
    @EnsuresNonNull.List({@EnsuresNonNull({"this.preferences"}), @EnsuresNonNull({"this.monitoringSample"})})
    /* renamed from: i */
    public final void mo4004i() {
        SharedPreferences sharedPreferences = this.f18755a.f18949a.getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
        this.f19211c = sharedPreferences;
        boolean z = sharedPreferences.getBoolean("has_been_opened", false);
        this.f19224p = z;
        if (!z) {
            SharedPreferences.Editor edit = this.f19211c.edit();
            edit.putBoolean("has_been_opened", true);
            edit.apply();
        }
        C4836g gVar = this.f18755a.f18955g;
        this.f19212d = new C4901l4(this, Math.max(0L, ((Long) C4924n3.f19162c.m4056a(null)).longValue()));
    }

    @Override // tencent.p558r7.AbstractC4807d6
    /* renamed from: j */
    public final boolean mo3896j() {
        return true;
    }

    /* renamed from: o */
    public final SharedPreferences m4051o() {
        mo4266h();
        m4276k();
        Objects.requireNonNull(this.f19211c, "null reference");
        return this.f19211c;
    }

    /* renamed from: p */
    public final C4860i m4050p() {
        mo4266h();
        return C4860i.m4189b(m4051o().getString("consent_settings", "G1"));
    }

    /* renamed from: q */
    public final Boolean m4049q() {
        mo4266h();
        if (m4051o().contains("measurement_enabled")) {
            return Boolean.valueOf(m4051o().getBoolean("measurement_enabled", true));
        }
        return null;
    }

    /* renamed from: r */
    public final void m4048r(Boolean bool) {
        mo4266h();
        SharedPreferences.Editor edit = m4051o().edit();
        if (bool != null) {
            edit.putBoolean("measurement_enabled", bool.booleanValue());
        } else {
            edit.remove("measurement_enabled");
        }
        edit.apply();
    }

    /* renamed from: s */
    public final void m4047s(boolean z) {
        mo4266h();
        this.f18755a.mo4174d().f19586n.m3908b("App measurement setting deferred collection", Boolean.valueOf(z));
        SharedPreferences.Editor edit = m4051o().edit();
        edit.putBoolean("deferred_analytics_collection", z);
        edit.apply();
    }

    /* renamed from: t */
    public final boolean m4046t(long j) {
        return j - this.f19219k.m4119a() > this.f19223o.m4119a();
    }

    /* renamed from: u */
    public final boolean m4045u(int i) {
        return C4860i.m4185f(i, m4051o().getInt("consent_source", 100));
    }
}
