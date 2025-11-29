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
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.p190e.C2775c;
import com.google.android.gms.common.util.AbstractC2956f;
import com.google.android.gms.common.util.C2974x;
import com.google.android.gms.common.util.VisibleForTesting;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.kg */
/* loaded from: classes.dex */
public final class C3763kg extends C3644fx {

    /* renamed from: a */
    private Boolean f21382a;
    @NonNull

    /* renamed from: b */
    private AbstractC3765ki f21383b = C3512b.f20673a;

    /* renamed from: c */
    private Boolean f21384c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3763kg(C3622fb fbVar) {
        super(fbVar);
        C3769o.m15769a(fbVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m15833a(@NonNull AbstractC3765ki kiVar) {
        this.f21383b = kiVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m15835a() {
        return C3769o.f21472d.m16482a(null);
    }

    @WorkerThread
    /* renamed from: a */
    public final int m15832a(@Size(min = 1) String str) {
        return m15827b(str, C3769o.f21486r);
    }

    /* renamed from: b */
    public final long m15829b() {
        mo15693A_();
        return 18202L;
    }

    /* renamed from: c */
    public final boolean m15826c() {
        if (this.f21384c == null) {
            synchronized (this) {
                if (this.f21384c == null) {
                    ApplicationInfo applicationInfo = mo15686H_().getApplicationInfo();
                    String a = C2974x.m18392a();
                    if (applicationInfo != null) {
                        String str = applicationInfo.processName;
                        this.f21384c = Boolean.valueOf(str != null && str.equals(a));
                    }
                    if (this.f21384c == null) {
                        this.f21384c = Boolean.TRUE;
                        mo15690D_().m16450J_().m16429a("My process not in the list of running processes");
                    }
                }
            }
        }
        return this.f21384c.booleanValue();
    }

    @WorkerThread
    /* renamed from: a */
    public final long m15831a(String str, @NonNull C3582dp<Long> dpVar) {
        if (str == null) {
            return dpVar.m16482a(null).longValue();
        }
        String a = this.f21383b.mo15799a(str, dpVar.m16483a());
        if (TextUtils.isEmpty(a)) {
            return dpVar.m16482a(null).longValue();
        }
        try {
            return dpVar.m16482a(Long.valueOf(Long.parseLong(a))).longValue();
        } catch (NumberFormatException unused) {
            return dpVar.m16482a(null).longValue();
        }
    }

    @WorkerThread
    /* renamed from: b */
    public final int m15827b(String str, @NonNull C3582dp<Integer> dpVar) {
        if (str == null) {
            return dpVar.m16482a(null).intValue();
        }
        String a = this.f21383b.mo15799a(str, dpVar.m16483a());
        if (TextUtils.isEmpty(a)) {
            return dpVar.m16482a(null).intValue();
        }
        try {
            return dpVar.m16482a(Integer.valueOf(Integer.parseInt(a))).intValue();
        } catch (NumberFormatException unused) {
            return dpVar.m16482a(null).intValue();
        }
    }

    @WorkerThread
    /* renamed from: c */
    public final double m15824c(String str, @NonNull C3582dp<Double> dpVar) {
        if (str == null) {
            return dpVar.m16482a(null).doubleValue();
        }
        String a = this.f21383b.mo15799a(str, dpVar.m16483a());
        if (TextUtils.isEmpty(a)) {
            return dpVar.m16482a(null).doubleValue();
        }
        try {
            return dpVar.m16482a(Double.valueOf(Double.parseDouble(a))).doubleValue();
        } catch (NumberFormatException unused) {
            return dpVar.m16482a(null).doubleValue();
        }
    }

    @WorkerThread
    /* renamed from: d */
    public final boolean m15821d(String str, @NonNull C3582dp<Boolean> dpVar) {
        if (str == null) {
            return dpVar.m16482a(null).booleanValue();
        }
        String a = this.f21383b.mo15799a(str, dpVar.m16483a());
        if (TextUtils.isEmpty(a)) {
            return dpVar.m16482a(null).booleanValue();
        }
        return dpVar.m16482a(Boolean.valueOf(Boolean.parseBoolean(a))).booleanValue();
    }

    /* renamed from: e */
    public final boolean m15818e(String str, C3582dp<Boolean> dpVar) {
        return m15821d(str, dpVar);
    }

    /* renamed from: a */
    public final boolean m15834a(C3582dp<Boolean> dpVar) {
        return m15821d(null, dpVar);
    }

    @Nullable
    @VisibleForTesting
    /* renamed from: A */
    private final Bundle m15836A() {
        try {
            if (mo15686H_().getPackageManager() == null) {
                mo15690D_().m16450J_().m16429a("Failed to load metadata: PackageManager is null");
                return null;
            }
            ApplicationInfo a = C2775c.m19172a(mo15686H_()).m19177a(mo15686H_().getPackageName(), 128);
            if (a != null) {
                return a.metaData;
            }
            mo15690D_().m16450J_().m16429a("Failed to load metadata: ApplicationInfo is null");
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            mo15690D_().m16450J_().m16428a("Failed to load metadata: Package name not found", e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    @VisibleForTesting
    /* renamed from: b */
    public final Boolean m15828b(@Size(min = 1) String str) {
        C2793aa.m19048a(str);
        Bundle A = m15836A();
        if (A == null) {
            mo15690D_().m16450J_().m16429a("Failed to load metadata: Metadata bundle is null");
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
    public final List<String> m15825c(@Size(min = 1) String str) {
        Integer num;
        C2793aa.m19048a(str);
        Bundle A = m15836A();
        if (A == null) {
            mo15690D_().m16450J_().m16429a("Failed to load metadata: Metadata bundle is null");
            num = null;
        } else {
            num = !A.containsKey(str) ? null : Integer.valueOf(A.getInt(str));
        }
        if (num == null) {
            return null;
        }
        try {
            String[] stringArray = mo15686H_().getResources().getStringArray(num.intValue());
            if (stringArray == null) {
                return null;
            }
            return Arrays.asList(stringArray);
        } catch (Resources.NotFoundException e) {
            mo15690D_().m16450J_().m16428a("Failed to load string array from metadata: resource not found", e);
            return null;
        }
    }

    /* renamed from: d */
    public final boolean m15823d() {
        mo15693A_();
        Boolean b = m15828b("firebase_analytics_collection_deactivated");
        return b != null && b.booleanValue();
    }

    /* renamed from: e */
    public final Boolean m15820e() {
        mo15693A_();
        return m15828b("firebase_analytics_collection_enabled");
    }

    /* renamed from: f */
    public final Boolean m15817f() {
        mo15667h();
        Boolean b = m15828b("google_analytics_adid_collection_enabled");
        return Boolean.valueOf(b == null || b.booleanValue());
    }

    /* renamed from: u */
    public static long m15805u() {
        return C3769o.f21399G.m16482a(null).longValue();
    }

    /* renamed from: v */
    public static long m15804v() {
        return C3769o.f21475g.m16482a(null).longValue();
    }

    /* renamed from: w */
    public final String m15803w() {
        return m15830a("debug.firebase.analytics.app", "");
    }

    /* renamed from: x */
    public final String m15802x() {
        return m15830a("debug.deferred.deeplink", "");
    }

    /* renamed from: a */
    private final String m15830a(String str, String str2) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, str2);
        } catch (ClassNotFoundException e) {
            mo15690D_().m16450J_().m16428a("Could not find SystemProperties class", e);
            return str2;
        } catch (IllegalAccessException e2) {
            mo15690D_().m16450J_().m16428a("Could not access SystemProperties.get()", e2);
            return str2;
        } catch (NoSuchMethodException e3) {
            mo15690D_().m16450J_().m16428a("Could not find SystemProperties.get() method", e3);
            return str2;
        } catch (InvocationTargetException e4) {
            mo15690D_().m16450J_().m16428a("SystemProperties.get() threw an exception", e4);
            return str2;
        }
    }

    /* renamed from: y */
    public static boolean m15801y() {
        return C3769o.f21471c.m16482a(null).booleanValue();
    }

    /* renamed from: d */
    public final boolean m15822d(String str) {
        return "1".equals(this.f21383b.mo15799a(str, "gaia_collection_enabled"));
    }

    /* renamed from: e */
    public final boolean m15819e(String str) {
        return "1".equals(this.f21383b.mo15799a(str, "measurement.event_sampling_enabled"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: f */
    public final boolean m15816f(String str) {
        return m15821d(str, C3769o.f21409Q);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: g */
    public final boolean m15815g(String str) {
        return m15821d(str, C3769o.f21403K);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: h */
    public final String m15814h(String str) {
        C3582dp<String> dpVar = C3769o.f21404L;
        if (str == null) {
            return dpVar.m16482a(null);
        }
        return dpVar.m16482a(this.f21383b.mo15799a(str, dpVar.m16483a()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: i */
    public final boolean m15813i(String str) {
        return m15821d(str, C3769o.f21410R);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: j */
    public final boolean m15812j(String str) {
        return m15821d(str, C3769o.f21412T);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: z */
    public final boolean m15800z() {
        if (this.f21382a == null) {
            this.f21382a = m15828b("app_measurement_lite");
            if (this.f21382a == null) {
                this.f21382a = false;
            }
        }
        return this.f21382a.booleanValue() || !this.f21034x.m16313u();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: k */
    public final boolean m15811k(String str) {
        return m15821d(str, C3769o.f21411S);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: l */
    public final boolean m15810l(String str) {
        return m15821d(str, C3769o.f21413U);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: m */
    public final boolean m15809m(String str) {
        return m15821d(str, C3769o.f21414V);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: n */
    public final boolean m15808n(String str) {
        return m15821d(str, C3769o.f21415W);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: o */
    public final boolean m15807o(String str) {
        return m15821d(str, C3769o.f21416X);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: p */
    public final boolean m15806p(String str) {
        return m15821d(str, C3769o.f21448ae);
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: g */
    public final /* bridge */ /* synthetic */ void mo15668g() {
        super.mo15668g();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: h */
    public final /* bridge */ /* synthetic */ void mo15667h() {
        super.mo15667h();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: i */
    public final /* bridge */ /* synthetic */ void mo15666i() {
        super.mo15666i();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: j */
    public final /* bridge */ /* synthetic */ void mo15665j() {
        super.mo15665j();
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
