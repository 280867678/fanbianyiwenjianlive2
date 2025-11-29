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
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.util.AbstractC2956f;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.hm */
/* loaded from: classes.dex */
public final class C3687hm extends AbstractC3569dc {
    @VisibleForTesting

    /* renamed from: a */
    protected C3688hn f21140a;

    /* renamed from: b */
    private volatile C3688hn f21141b;

    /* renamed from: c */
    private C3688hn f21142c;

    /* renamed from: d */
    private final Map<Activity, C3688hn> f21143d = new ArrayMap();

    /* renamed from: e */
    private C3688hn f21144e;

    /* renamed from: f */
    private String f21145f;

    public C3687hm(C3622fb fbVar) {
        super(fbVar);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3569dc
    /* renamed from: z */
    protected final boolean mo16048z() {
        return false;
    }

    @WorkerThread
    /* renamed from: B */
    public final C3688hn m16131B() {
        m16486w();
        mo15665j();
        return this.f21140a;
    }

    /* renamed from: a */
    public final void m16126a(@NonNull Activity activity, @Nullable @Size(max = 36, min = 1) String str, @Nullable @Size(max = 36, min = 1) String str2) {
        if (this.f21141b == null) {
            mo15690D_().m16434u().m16429a("setCurrentScreen cannot be called while no activity active");
        } else if (this.f21143d.get(activity) == null) {
            mo15690D_().m16434u().m16429a("setCurrentScreen must be called with an activity in the activity lifecycle");
        } else {
            if (str2 == null) {
                str2 = m16122a(activity.getClass().getCanonicalName());
            }
            boolean equals = this.f21141b.f21147b.equals(str2);
            boolean d = C3748js.m15871d(this.f21141b.f21146a, str);
            if (equals && d) {
                mo15690D_().m16434u().m16429a("setCurrentScreen cannot be called with the same class and name");
            } else if (str != null && (str.length() <= 0 || str.length() > 100)) {
                mo15690D_().m16434u().m16428a("Invalid screen name length in setCurrentScreen. Length", Integer.valueOf(str.length()));
            } else if (str2 == null || (str2.length() > 0 && str2.length() <= 100)) {
                mo15690D_().m16431x().m16427a("Setting current screen to name, class", str == null ? "null" : str, str2);
                C3688hn hnVar = new C3688hn(str, str2, mo15688F_().m15878c());
                this.f21143d.put(activity, hnVar);
                m16127a(activity, hnVar, true);
            } else {
                mo15690D_().m16434u().m16428a("Invalid class name length in setCurrentScreen. Length", Integer.valueOf(str2.length()));
            }
        }
    }

    /* renamed from: C */
    public final C3688hn m16130C() {
        mo15667h();
        return this.f21141b;
    }

    @MainThread
    /* renamed from: a */
    private final void m16127a(Activity activity, C3688hn hnVar, boolean z) {
        C3688hn hnVar2 = this.f21141b == null ? this.f21142c : this.f21141b;
        if (hnVar.f21147b == null) {
            hnVar = new C3688hn(hnVar.f21146a, m16122a(activity.getClass().getCanonicalName()), hnVar.f21148c);
        }
        this.f21142c = this.f21141b;
        this.f21141b = hnVar;
        mo15689E_().m16361a(new RunnableC3690hp(this, z, hnVar2, hnVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    /* renamed from: a */
    public final void m16123a(@NonNull C3688hn hnVar, boolean z) {
        mo15685a().m15684a(mo15663l().mo18445b());
        if (mo15662u().m16052a(hnVar.f21149d, z)) {
            hnVar.f21149d = false;
        }
    }

    /* renamed from: a */
    public static void m16124a(C3688hn hnVar, Bundle bundle, boolean z) {
        if (bundle != null && hnVar != null && (!bundle.containsKey("_sc") || z)) {
            if (hnVar.f21146a != null) {
                bundle.putString("_sn", hnVar.f21146a);
            } else {
                bundle.remove("_sn");
            }
            bundle.putString("_sc", hnVar.f21147b);
            bundle.putLong("_si", hnVar.f21148c);
        } else if (bundle != null && hnVar == null && z) {
            bundle.remove("_sn");
            bundle.remove("_sc");
            bundle.remove("_si");
        }
    }

    @WorkerThread
    /* renamed from: a */
    public final void m16121a(String str, C3688hn hnVar) {
        mo15665j();
        synchronized (this) {
            if (this.f21145f == null || this.f21145f.equals(str) || hnVar != null) {
                this.f21145f = str;
                this.f21144e = hnVar;
            }
        }
    }

    @VisibleForTesting
    /* renamed from: a */
    private static String m16122a(String str) {
        String[] split = str.split("\\.");
        String str2 = split.length > 0 ? split[split.length - 1] : "";
        return str2.length() > 100 ? str2.substring(0, 100) : str2;
    }

    @MainThread
    /* renamed from: d */
    private final C3688hn m16117d(@NonNull Activity activity) {
        C2793aa.m19050a(activity);
        C3688hn hnVar = this.f21143d.get(activity);
        if (hnVar != null) {
            return hnVar;
        }
        C3688hn hnVar2 = new C3688hn(null, m16122a(activity.getClass().getCanonicalName()), mo15688F_().m15878c());
        this.f21143d.put(activity, hnVar2);
        return hnVar2;
    }

    @MainThread
    /* renamed from: a */
    public final void m16128a(Activity activity, Bundle bundle) {
        Bundle bundle2;
        if (bundle != null && (bundle2 = bundle.getBundle("com.google.app_measurement.screen_service")) != null) {
            this.f21143d.put(activity, new C3688hn(bundle2.getString("name"), bundle2.getString("referrer_name"), bundle2.getLong("id")));
        }
    }

    @MainThread
    /* renamed from: a */
    public final void m16129a(Activity activity) {
        m16127a(activity, m16117d(activity), false);
        C3780z a = mo15685a();
        a.mo15689E_().m16361a(new RunnableC3513ba(a, a.mo15663l().mo18445b()));
    }

    @MainThread
    /* renamed from: b */
    public final void m16120b(Activity activity) {
        C3688hn d = m16117d(activity);
        this.f21142c = this.f21141b;
        this.f21141b = null;
        mo15689E_().m16361a(new RunnableC3689ho(this, d));
    }

    @MainThread
    /* renamed from: b */
    public final void m16119b(Activity activity, Bundle bundle) {
        C3688hn hnVar;
        if (bundle != null && (hnVar = this.f21143d.get(activity)) != null) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("id", hnVar.f21148c);
            bundle2.putString("name", hnVar.f21146a);
            bundle2.putString("referrer_name", hnVar.f21147b);
            bundle.putBundle("com.google.app_measurement.screen_service", bundle2);
        }
    }

    @MainThread
    /* renamed from: c */
    public final void m16118c(Activity activity) {
        this.f21143d.remove(activity);
    }

    @Override // com.google.android.gms.measurement.internal.C3597ed, com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: g */
    public final /* bridge */ /* synthetic */ void mo15668g() {
        super.mo15668g();
    }

    @Override // com.google.android.gms.measurement.internal.C3597ed, com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: h */
    public final /* bridge */ /* synthetic */ void mo15667h() {
        super.mo15667h();
    }

    @Override // com.google.android.gms.measurement.internal.C3597ed, com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: i */
    public final /* bridge */ /* synthetic */ void mo15666i() {
        super.mo15666i();
    }

    @Override // com.google.android.gms.measurement.internal.C3597ed, com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: j */
    public final /* bridge */ /* synthetic */ void mo15665j() {
        super.mo15665j();
    }

    @Override // com.google.android.gms.measurement.internal.C3597ed
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ C3780z mo15685a() {
        return super.mo15685a();
    }

    @Override // com.google.android.gms.measurement.internal.C3597ed
    /* renamed from: b */
    public final /* bridge */ /* synthetic */ C3656gi mo15678b() {
        return super.mo15678b();
    }

    @Override // com.google.android.gms.measurement.internal.C3597ed
    /* renamed from: c */
    public final /* bridge */ /* synthetic */ C3586dt mo15674c() {
        return super.mo15674c();
    }

    @Override // com.google.android.gms.measurement.internal.C3597ed
    /* renamed from: d */
    public final /* bridge */ /* synthetic */ C3692hr mo15672d() {
        return super.mo15672d();
    }

    @Override // com.google.android.gms.measurement.internal.C3597ed
    /* renamed from: e */
    public final /* bridge */ /* synthetic */ C3687hm mo15670e() {
        return super.mo15670e();
    }

    @Override // com.google.android.gms.measurement.internal.C3597ed
    /* renamed from: f */
    public final /* bridge */ /* synthetic */ C3585ds mo15669f() {
        return super.mo15669f();
    }

    @Override // com.google.android.gms.measurement.internal.C3597ed
    /* renamed from: u */
    public final /* bridge */ /* synthetic */ C3721it mo15662u() {
        return super.mo15662u();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: k */
    public final /* bridge */ /* synthetic */ C3701i mo15664k() {
        return super.mo15664k();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx, com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: l */
    public final /* bridge */ /* synthetic */ AbstractC2956f mo15663l() {
        return super.mo15663l();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx, com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: H_ */
    public final /* bridge */ /* synthetic */ Context mo15686H_() {
        return super.mo15686H_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: G_ */
    public final /* bridge */ /* synthetic */ C3587du mo15687G_() {
        return super.mo15687G_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: F_ */
    public final /* bridge */ /* synthetic */ C3748js mo15688F_() {
        return super.mo15688F_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx, com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: E_ */
    public final /* bridge */ /* synthetic */ C3618ey mo15689E_() {
        return super.mo15689E_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx, com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: D_ */
    public final /* bridge */ /* synthetic */ C3589dw mo15690D_() {
        return super.mo15690D_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: C_ */
    public final /* bridge */ /* synthetic */ C3604ek mo15691C_() {
        return super.mo15691C_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: B_ */
    public final /* bridge */ /* synthetic */ C3763kg mo15692B_() {
        return super.mo15692B_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx, com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: A_ */
    public final /* bridge */ /* synthetic */ C3762kf mo15693A_() {
        return super.mo15693A_();
    }
}
