package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Size;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.p210e.C3138c;
import com.google.android.gms.common.util.AbstractC3319f;
import com.google.android.gms.common.util.C3337x;
import com.google.android.gms.common.util.VisibleForTesting;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.kg */
/* loaded from: classes.dex */
public final class C4126kg extends C4007fx {

    /* renamed from: a */
    private Boolean f23408a;
    @NonNull

    /* renamed from: b */
    private AbstractC4128ki f23409b = C3875b.f22699a;

    /* renamed from: c */
    private Boolean f23410c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4126kg(C3985fb fbVar) {
        super(fbVar);
        C4132o.m18354a(fbVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m18418a(@NonNull AbstractC4128ki kiVar) {
        this.f23409b = kiVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m18420a() {
        return C4132o.f23498d.m19067a(null);
    }

    @WorkerThread
    /* renamed from: a */
    public final int m18417a(@Size(min = 1) String str) {
        return m18412b(str, C4132o.f23512r);
    }

    /* renamed from: b */
    public final long m18414b() {
        mo18247z_();
        return 18202L;
    }

    /* renamed from: c */
    public final boolean m18411c() {
        if (this.f23410c == null) {
            synchronized (this) {
                if (this.f23410c == null) {
                    ApplicationInfo applicationInfo = mo18272G_().getApplicationInfo();
                    String a = C3337x.m20977a();
                    if (applicationInfo != null) {
                        String str = applicationInfo.processName;
                        this.f23410c = Boolean.valueOf(str != null && str.equals(a));
                    }
                    if (this.f23410c == null) {
                        this.f23410c = Boolean.TRUE;
                        mo18276C_().m19035I_().m19014a("My process not in the list of running processes");
                    }
                }
            }
        }
        return this.f23410c.booleanValue();
    }

    @WorkerThread
    /* renamed from: a */
    public final long m18416a(String str, @NonNull C3945dp<Long> dpVar) {
        if (str == null) {
            return dpVar.m19067a(null).longValue();
        }
        String a = this.f23409b.mo18384a(str, dpVar.m19068a());
        if (TextUtils.isEmpty(a)) {
            return dpVar.m19067a(null).longValue();
        }
        try {
            return dpVar.m19067a(Long.valueOf(Long.parseLong(a))).longValue();
        } catch (NumberFormatException unused) {
            return dpVar.m19067a(null).longValue();
        }
    }

    @WorkerThread
    /* renamed from: b */
    public final int m18412b(String str, @NonNull C3945dp<Integer> dpVar) {
        if (str == null) {
            return dpVar.m19067a(null).intValue();
        }
        String a = this.f23409b.mo18384a(str, dpVar.m19068a());
        if (TextUtils.isEmpty(a)) {
            return dpVar.m19067a(null).intValue();
        }
        try {
            return dpVar.m19067a(Integer.valueOf(Integer.parseInt(a))).intValue();
        } catch (NumberFormatException unused) {
            return dpVar.m19067a(null).intValue();
        }
    }

    @WorkerThread
    /* renamed from: c */
    public final double m18409c(String str, @NonNull C3945dp<Double> dpVar) {
        if (str == null) {
            return dpVar.m19067a(null).doubleValue();
        }
        String a = this.f23409b.mo18384a(str, dpVar.m19068a());
        if (TextUtils.isEmpty(a)) {
            return dpVar.m19067a(null).doubleValue();
        }
        try {
            return dpVar.m19067a(Double.valueOf(Double.parseDouble(a))).doubleValue();
        } catch (NumberFormatException unused) {
            return dpVar.m19067a(null).doubleValue();
        }
    }

    @WorkerThread
    /* renamed from: d */
    public final boolean m18406d(String str, @NonNull C3945dp<Boolean> dpVar) {
        if (str == null) {
            return dpVar.m19067a(null).booleanValue();
        }
        String a = this.f23409b.mo18384a(str, dpVar.m19068a());
        if (TextUtils.isEmpty(a)) {
            return dpVar.m19067a(null).booleanValue();
        }
        return dpVar.m19067a(Boolean.valueOf(Boolean.parseBoolean(a))).booleanValue();
    }

    /* renamed from: e */
    public final boolean m18403e(String str, C3945dp<Boolean> dpVar) {
        return m18406d(str, dpVar);
    }

    /* renamed from: a */
    public final boolean m18419a(C3945dp<Boolean> dpVar) {
        return m18406d(null, dpVar);
    }

    @Nullable
    @VisibleForTesting
    /* renamed from: A */
    private final Bundle m18421A() {
        try {
            if (mo18272G_().getPackageManager() == null) {
                mo18276C_().m19035I_().m19014a("Failed to load metadata: PackageManager is null");
                return null;
            }
            ApplicationInfo a = C3138c.m21757a(mo18272G_()).m21762a(mo18272G_().getPackageName(), 128);
            if (a != null) {
                return a.metaData;
            }
            mo18276C_().m19035I_().m19014a("Failed to load metadata: ApplicationInfo is null");
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            mo18276C_().m19035I_().m19013a("Failed to load metadata: Package name not found", e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    @VisibleForTesting
    /* renamed from: b */
    public final Boolean m18413b(@Size(min = 1) String str) {
        C3156aa.m21633a(str);
        Bundle A = m18421A();
        if (A == null) {
            mo18276C_().m19035I_().m19014a("Failed to load metadata: Metadata bundle is null");
            return null;
        } else if (!A.containsKey(str)) {
            return null;
        } else {
            return Boolean.valueOf(A.getBoolean(str));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    @VisibleForTesting
    /* renamed from: c */
    public final List<String> m18410c(@Size(min = 1) String str) {
        Integer num;
        C3156aa.m21633a(str);
        Bundle A = m18421A();
        if (A == null) {
            mo18276C_().m19035I_().m19014a("Failed to load metadata: Metadata bundle is null");
            num = null;
        } else {
            num = !A.containsKey(str) ? null : Integer.valueOf(A.getInt(str));
        }
        if (num == null) {
            return null;
        }
        try {
            String[] stringArray = mo18272G_().getResources().getStringArray(num.intValue());
            if (stringArray == null) {
                return null;
            }
            return Arrays.asList(stringArray);
        } catch (Resources.NotFoundException e) {
            mo18276C_().m19035I_().m19013a("Failed to load string array from metadata: resource not found", e);
            return null;
        }
    }

    /* renamed from: d */
    public final boolean m18408d() {
        mo18247z_();
        Boolean b = m18413b("firebase_analytics_collection_deactivated");
        return b != null && b.booleanValue();
    }

    /* renamed from: e */
    public final Boolean m18405e() {
        mo18247z_();
        return m18413b("firebase_analytics_collection_enabled");
    }

    /* renamed from: f */
    public final Boolean m18402f() {
        mo18253h();
        Boolean b = m18413b("google_analytics_adid_collection_enabled");
        return Boolean.valueOf(b == null || b.booleanValue());
    }

    /* renamed from: u */
    public static long m18390u() {
        return C4132o.f23425G.m19067a(null).longValue();
    }

    /* renamed from: v */
    public static long m18389v() {
        return C4132o.f23501g.m19067a(null).longValue();
    }

    /* renamed from: w */
    public final String m18388w() {
        return m18415a("debug.firebase.analytics.app", "");
    }

    /* renamed from: x */
    public final String m18387x() {
        return m18415a("debug.deferred.deeplink", "");
    }

    /* renamed from: a */
    private final String m18415a(String str, String str2) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, str2);
        } catch (ClassNotFoundException e) {
            mo18276C_().m19035I_().m19013a("Could not find SystemProperties class", e);
            return str2;
        } catch (IllegalAccessException e2) {
            mo18276C_().m19035I_().m19013a("Could not access SystemProperties.get()", e2);
            return str2;
        } catch (NoSuchMethodException e3) {
            mo18276C_().m19035I_().m19013a("Could not find SystemProperties.get() method", e3);
            return str2;
        } catch (InvocationTargetException e4) {
            mo18276C_().m19035I_().m19013a("SystemProperties.get() threw an exception", e4);
            return str2;
        }
    }

    /* renamed from: y */
    public static boolean m18386y() {
        return C4132o.f23497c.m19067a(null).booleanValue();
    }

    /* renamed from: d */
    public final boolean m18407d(String str) {
        return "1".equals(this.f23409b.mo18384a(str, "gaia_collection_enabled"));
    }

    /* renamed from: e */
    public final boolean m18404e(String str) {
        return "1".equals(this.f23409b.mo18384a(str, "measurement.event_sampling_enabled"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: f */
    public final boolean m18401f(String str) {
        return m18406d(str, C4132o.f23435Q);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: g */
    public final boolean m18400g(String str) {
        return m18406d(str, C4132o.f23429K);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: h */
    public final String m18399h(String str) {
        C3945dp<String> dpVar = C4132o.f23430L;
        if (str == null) {
            return dpVar.m19067a(null);
        }
        return dpVar.m19067a(this.f23409b.mo18384a(str, dpVar.m19068a()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: i */
    public final boolean m18398i(String str) {
        return m18406d(str, C4132o.f23436R);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: j */
    public final boolean m18397j(String str) {
        return m18406d(str, C4132o.f23438T);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: z */
    public final boolean m18385z() {
        if (this.f23408a == null) {
            this.f23408a = m18413b("app_measurement_lite");
            if (this.f23408a == null) {
                this.f23408a = false;
            }
        }
        return this.f23408a.booleanValue() || !this.f23060x.m18898u();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: k */
    public final boolean m18396k(String str) {
        return m18406d(str, C4132o.f23437S);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: l */
    public final boolean m18395l(String str) {
        return m18406d(str, C4132o.f23439U);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: m */
    public final boolean m18394m(String str) {
        return m18406d(str, C4132o.f23440V);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: n */
    public final boolean m18393n(String str) {
        return m18406d(str, C4132o.f23441W);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: o */
    public final boolean m18392o(String str) {
        return m18406d(str, C4132o.f23442X);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: p */
    public final boolean m18391p(String str) {
        return m18406d(str, C4132o.f23474ae);
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: g */
    public final /* bridge */ /* synthetic */ void mo18254g() {
        super.mo18254g();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: h */
    public final /* bridge */ /* synthetic */ void mo18253h() {
        super.mo18253h();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: i */
    public final /* bridge */ /* synthetic */ void mo18252i() {
        super.mo18252i();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: j */
    public final /* bridge */ /* synthetic */ void mo18251j() {
        super.mo18251j();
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
