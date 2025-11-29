package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Size;
import androidx.annotation.WorkerThread;
import androidx.p013b.ArrayMap;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.util.AbstractC3319f;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.hm */
/* loaded from: classes.dex */
public final class C4050hm extends AbstractC3932dc {
    @VisibleForTesting

    /* renamed from: a */
    protected C4051hn f23166a;

    /* renamed from: b */
    private volatile C4051hn f23167b;

    /* renamed from: c */
    private C4051hn f23168c;

    /* renamed from: d */
    private final Map<Activity, C4051hn> f23169d = new ArrayMap();

    /* renamed from: e */
    private C4051hn f23170e;

    /* renamed from: f */
    private String f23171f;

    public C4050hm(C3985fb fbVar) {
        super(fbVar);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3932dc
    /* renamed from: z */
    protected final boolean mo18633z() {
        return false;
    }

    @WorkerThread
    /* renamed from: B */
    public final C4051hn m18716B() {
        m19071w();
        mo18251j();
        return this.f23166a;
    }

    /* renamed from: a */
    public final void m18711a(@NonNull Activity activity, @Nullable @Size(max = 36, min = 1) String str, @Nullable @Size(max = 36, min = 1) String str2) {
        if (this.f23167b == null) {
            mo18276C_().m19019u().m19014a("setCurrentScreen cannot be called while no activity active");
        } else if (this.f23169d.get(activity) == null) {
            mo18276C_().m19019u().m19014a("setCurrentScreen must be called with an activity in the activity lifecycle");
        } else {
            if (str2 == null) {
                str2 = m18707a(activity.getClass().getCanonicalName());
            }
            boolean equals = this.f23167b.f23173b.equals(str2);
            boolean d = C4111js.m18456d(this.f23167b.f23172a, str);
            if (equals && d) {
                mo18276C_().m19019u().m19014a("setCurrentScreen cannot be called with the same class and name");
            } else if (str != null && (str.length() <= 0 || str.length() > 100)) {
                mo18276C_().m19019u().m19013a("Invalid screen name length in setCurrentScreen. Length", Integer.valueOf(str.length()));
            } else if (str2 == null || (str2.length() > 0 && str2.length() <= 100)) {
                mo18276C_().m19016x().m19012a("Setting current screen to name, class", str == null ? "null" : str, str2);
                C4051hn hnVar = new C4051hn(str, str2, mo18274E_().m18463c());
                this.f23169d.put(activity, hnVar);
                m18712a(activity, hnVar, true);
            } else {
                mo18276C_().m19019u().m19013a("Invalid class name length in setCurrentScreen. Length", Integer.valueOf(str2.length()));
            }
        }
    }

    /* renamed from: C */
    public final C4051hn m18715C() {
        mo18253h();
        return this.f23167b;
    }

    @MainThread
    /* renamed from: a */
    private final void m18712a(Activity activity, C4051hn hnVar, boolean z) {
        C4051hn hnVar2 = this.f23167b == null ? this.f23168c : this.f23167b;
        if (hnVar.f23173b == null) {
            hnVar = new C4051hn(hnVar.f23172a, m18707a(activity.getClass().getCanonicalName()), hnVar.f23174c);
        }
        this.f23168c = this.f23167b;
        this.f23167b = hnVar;
        mo18275D_().m18946a(new RunnableC4053hp(this, z, hnVar2, hnVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    /* renamed from: a */
    public final void m18708a(@NonNull C4051hn hnVar, boolean z) {
        mo18271a().m18270a(mo18249l().mo21030b());
        if (mo18248u().m18637a(hnVar.f23175d, z)) {
            hnVar.f23175d = false;
        }
    }

    /* renamed from: a */
    public static void m18709a(C4051hn hnVar, Bundle bundle, boolean z) {
        if (bundle != null && hnVar != null && (!bundle.containsKey("_sc") || z)) {
            if (hnVar.f23172a != null) {
                bundle.putString("_sn", hnVar.f23172a);
            } else {
                bundle.remove("_sn");
            }
            bundle.putString("_sc", hnVar.f23173b);
            bundle.putLong("_si", hnVar.f23174c);
        } else if (bundle != null && hnVar == null && z) {
            bundle.remove("_sn");
            bundle.remove("_sc");
            bundle.remove("_si");
        }
    }

    @WorkerThread
    /* renamed from: a */
    public final void m18706a(String str, C4051hn hnVar) {
        mo18251j();
        synchronized (this) {
            if (this.f23171f == null || this.f23171f.equals(str) || hnVar != null) {
                this.f23171f = str;
                this.f23170e = hnVar;
            }
        }
    }

    @VisibleForTesting
    /* renamed from: a */
    private static String m18707a(String str) {
        String[] split = str.split("\\.");
        String str2 = split.length > 0 ? split[split.length - 1] : "";
        return str2.length() > 100 ? str2.substring(0, 100) : str2;
    }

    @MainThread
    /* renamed from: d */
    private final C4051hn m18702d(@NonNull Activity activity) {
        C3156aa.m21635a(activity);
        C4051hn hnVar = this.f23169d.get(activity);
        if (hnVar != null) {
            return hnVar;
        }
        C4051hn hnVar2 = new C4051hn(null, m18707a(activity.getClass().getCanonicalName()), mo18274E_().m18463c());
        this.f23169d.put(activity, hnVar2);
        return hnVar2;
    }

    @MainThread
    /* renamed from: a */
    public final void m18713a(Activity activity, Bundle bundle) {
        Bundle bundle2;
        if (bundle != null && (bundle2 = bundle.getBundle("com.google.app_measurement.screen_service")) != null) {
            this.f23169d.put(activity, new C4051hn(bundle2.getString("name"), bundle2.getString("referrer_name"), bundle2.getLong("id")));
        }
    }

    @MainThread
    /* renamed from: a */
    public final void m18714a(Activity activity) {
        m18712a(activity, m18702d(activity), false);
        C4143z a = mo18271a();
        a.mo18275D_().m18946a(new RunnableC3876ba(a, a.mo18249l().mo21030b()));
    }

    @MainThread
    /* renamed from: b */
    public final void m18705b(Activity activity) {
        C4051hn d = m18702d(activity);
        this.f23168c = this.f23167b;
        this.f23167b = null;
        mo18275D_().m18946a(new RunnableC4052ho(this, d));
    }

    @MainThread
    /* renamed from: b */
    public final void m18704b(Activity activity, Bundle bundle) {
        C4051hn hnVar;
        if (bundle != null && (hnVar = this.f23169d.get(activity)) != null) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("id", hnVar.f23174c);
            bundle2.putString("name", hnVar.f23172a);
            bundle2.putString("referrer_name", hnVar.f23173b);
            bundle.putBundle("com.google.app_measurement.screen_service", bundle2);
        }
    }

    @MainThread
    /* renamed from: c */
    public final void m18703c(Activity activity) {
        this.f23169d.remove(activity);
    }

    @Override // com.google.android.gms.measurement.internal.C3960ed, com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: g */
    public final /* bridge */ /* synthetic */ void mo18254g() {
        super.mo18254g();
    }

    @Override // com.google.android.gms.measurement.internal.C3960ed, com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: h */
    public final /* bridge */ /* synthetic */ void mo18253h() {
        super.mo18253h();
    }

    @Override // com.google.android.gms.measurement.internal.C3960ed, com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: i */
    public final /* bridge */ /* synthetic */ void mo18252i() {
        super.mo18252i();
    }

    @Override // com.google.android.gms.measurement.internal.C3960ed, com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: j */
    public final /* bridge */ /* synthetic */ void mo18251j() {
        super.mo18251j();
    }

    @Override // com.google.android.gms.measurement.internal.C3960ed
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ C4143z mo18271a() {
        return super.mo18271a();
    }

    @Override // com.google.android.gms.measurement.internal.C3960ed
    /* renamed from: b */
    public final /* bridge */ /* synthetic */ C4019gi mo18264b() {
        return super.mo18264b();
    }

    @Override // com.google.android.gms.measurement.internal.C3960ed
    /* renamed from: c */
    public final /* bridge */ /* synthetic */ C3949dt mo18260c() {
        return super.mo18260c();
    }

    @Override // com.google.android.gms.measurement.internal.C3960ed
    /* renamed from: d */
    public final /* bridge */ /* synthetic */ C4055hr mo18258d() {
        return super.mo18258d();
    }

    @Override // com.google.android.gms.measurement.internal.C3960ed
    /* renamed from: e */
    public final /* bridge */ /* synthetic */ C4050hm mo18256e() {
        return super.mo18256e();
    }

    @Override // com.google.android.gms.measurement.internal.C3960ed
    /* renamed from: f */
    public final /* bridge */ /* synthetic */ C3948ds mo18255f() {
        return super.mo18255f();
    }

    @Override // com.google.android.gms.measurement.internal.C3960ed
    /* renamed from: u */
    public final /* bridge */ /* synthetic */ C4084it mo18248u() {
        return super.mo18248u();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: k */
    public final /* bridge */ /* synthetic */ C4064i mo18250k() {
        return super.mo18250k();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx, com.google.android.gms.measurement.internal.AbstractC4009fz
    /* renamed from: l */
    public final /* bridge */ /* synthetic */ AbstractC3319f mo18249l() {
        return super.mo18249l();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx, com.google.android.gms.measurement.internal.AbstractC4009fz
    /* renamed from: G_ */
    public final /* bridge */ /* synthetic */ Context mo18272G_() {
        return super.mo18272G_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: F_ */
    public final /* bridge */ /* synthetic */ C3950du mo18273F_() {
        return super.mo18273F_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: E_ */
    public final /* bridge */ /* synthetic */ C4111js mo18274E_() {
        return super.mo18274E_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx, com.google.android.gms.measurement.internal.AbstractC4009fz
    /* renamed from: D_ */
    public final /* bridge */ /* synthetic */ C3981ey mo18275D_() {
        return super.mo18275D_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx, com.google.android.gms.measurement.internal.AbstractC4009fz
    /* renamed from: C_ */
    public final /* bridge */ /* synthetic */ C3952dw mo18276C_() {
        return super.mo18276C_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: B_ */
    public final /* bridge */ /* synthetic */ C3967ek mo18277B_() {
        return super.mo18277B_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: A_ */
    public final /* bridge */ /* synthetic */ C4126kg mo18278A_() {
        return super.mo18278A_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx, com.google.android.gms.measurement.internal.AbstractC4009fz
    /* renamed from: z_ */
    public final /* bridge */ /* synthetic */ C4125kf mo18247z_() {
        return super.mo18247z_();
    }
}
