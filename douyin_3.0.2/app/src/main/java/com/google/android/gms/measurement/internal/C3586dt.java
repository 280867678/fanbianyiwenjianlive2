package com.google.android.gms.measurement.internal;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.util.AbstractC2956f;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.C3351jw;
import com.google.android.gms.internal.measurement.C3397lo;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.dt */
/* loaded from: classes.dex */
public final class C3586dt extends AbstractC3569dc {

    /* renamed from: a */
    private String f20766a;

    /* renamed from: b */
    private String f20767b;

    /* renamed from: c */
    private int f20768c;

    /* renamed from: d */
    private String f20769d;

    /* renamed from: e */
    private String f20770e;

    /* renamed from: f */
    private long f20771f;

    /* renamed from: g */
    private long f20772g;

    /* renamed from: h */
    private long f20773h;

    /* renamed from: i */
    private List<String> f20774i;

    /* renamed from: j */
    private int f20775j;

    /* renamed from: k */
    private String f20776k;

    /* renamed from: l */
    private String f20777l;

    /* renamed from: m */
    private String f20778m;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3586dt(C3622fb fbVar, long j) {
        super(fbVar);
        this.f20773h = j;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3569dc
    /* renamed from: z */
    protected final boolean mo16048z() {
        return true;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(24:2|(1:4)(6:107|5|(1:8)(2:9|(1:11))|111|12|(3:14|(1:16)|17))|19|(1:24)(1:23)|25|(1:30)(1:29)|31|(1:(1:34)(1:35))|(2:37|(2:39|(1:41))(1:(1:(13:52|54|(1:58)|109|59|(1:61)(1:62)|63|(2:76|(1:78))(4:67|(1:69)(1:70)|71|(1:75))|(1:80)|83|(3:85|(2:87|(1:89)(2:90|(2:91|(2:93|(2:114|95))(1:113))))(0)|(1:97))|98|(1:(2:101|102)(2:103|104))(2:105|106))(1:51))(2:45|(1:47))))|53|54|(2:56|58)|109|59|(0)(0)|63|(1:65)|76|(0)|(0)|83|(0)|98|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0212, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0213, code lost:
        mo15690D_().m16450J_().m16427a("getGoogleAppId or isMeasurementEnabled failed with exception. appId", com.google.android.gms.measurement.internal.C3589dw.m16443a(r3), r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01ed A[Catch: IllegalStateException -> 0x0212, TryCatch #1 {IllegalStateException -> 0x0212, blocks: (B:59:0x0195, B:63:0x01a3, B:65:0x01ab, B:67:0x01b7, B:71:0x01d0, B:73:0x01d8, B:75:0x01de, B:76:0x01e7, B:78:0x01ed, B:80:0x0200), top: B:109:0x0195 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0200 A[Catch: IllegalStateException -> 0x0212, TRY_LEAVE, TryCatch #1 {IllegalStateException -> 0x0212, blocks: (B:59:0x0195, B:63:0x01a3, B:65:0x01ab, B:67:0x01b7, B:71:0x01d0, B:73:0x01d8, B:75:0x01de, B:76:0x01e7, B:78:0x01ed, B:80:0x0200), top: B:109:0x0195 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0235  */
    @Override // com.google.android.gms.measurement.internal.AbstractC3569dc
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected final void mo16469A() {
        /*
            Method dump skipped, instructions count: 659
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C3586dt.mo16469A():void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: a */
    public final zzm m16461a(String str) {
        String str2;
        Boolean b;
        mo15665j();
        mo15667h();
        String B = m16468B();
        String C = m16467C();
        m16486w();
        String str3 = this.f20767b;
        long E = m16465E();
        m16486w();
        String str4 = this.f20769d;
        long b2 = mo15692B_().m15829b();
        m16486w();
        mo15665j();
        if (this.f20771f == 0) {
            this.f20771f = this.f21034x.m16320i().m15919a(mo15686H_(), mo15686H_().getPackageName());
        }
        long j = this.f20771f;
        boolean B2 = this.f21034x.m16348B();
        boolean z = !mo15691C_().f20846s;
        mo15665j();
        mo15667h();
        String H = !this.f21034x.m16348B() ? null : m16462H();
        m16486w();
        long j2 = this.f20772g;
        long C2 = this.f21034x.m16347C();
        int F = m16464F();
        boolean booleanValue = mo15692B_().m15817f().booleanValue();
        C3763kg B_ = mo15692B_();
        B_.mo15667h();
        Boolean b3 = B_.m15828b("google_analytics_ssaid_collection_enabled");
        boolean booleanValue2 = Boolean.valueOf(b3 == null || b3.booleanValue()).booleanValue();
        boolean w = mo15691C_().m16401w();
        String D = m16466D();
        Boolean valueOf = (!mo15692B_().m15818e(m16468B(), C3769o.f21450ag) || (b = mo15692B_().m15828b("google_analytics_default_allow_ad_personalization_signals")) == null) ? null : Boolean.valueOf(!b.booleanValue());
        long j3 = this.f20773h;
        List<String> list = mo15692B_().m15818e(m16468B(), C3769o.f21461ar) ? this.f20774i : null;
        if (!C3351jw.m17398b() || !mo15692B_().m15818e(m16468B(), C3769o.f21428aI)) {
            str2 = null;
        } else {
            m16486w();
            str2 = this.f20778m;
        }
        return new zzm(B, C, str3, E, str4, b2, j, str, B2, z, H, j2, C2, F, booleanValue, booleanValue2, w, D, valueOf, j3, list, str2);
    }

    @VisibleForTesting
    @WorkerThread
    /* renamed from: H */
    private final String m16462H() {
        if (!C3397lo.m17320b() || !mo15692B_().m15834a(C3769o.f21431aL)) {
            try {
                Class<?> loadClass = mo15686H_().getClassLoader().loadClass("com.google.firebase.analytics.FirebaseAnalytics");
                if (loadClass == null) {
                    return null;
                }
                try {
                    Object invoke = loadClass.getDeclaredMethod("getInstance", Context.class).invoke(null, mo15686H_());
                    if (invoke == null) {
                        return null;
                    }
                    try {
                        return (String) loadClass.getDeclaredMethod("getFirebaseInstanceId", new Class[0]).invoke(invoke, new Object[0]);
                    } catch (Exception unused) {
                        mo15690D_().m16434u().m16429a("Failed to retrieve Firebase Instance Id");
                        return null;
                    }
                } catch (Exception unused2) {
                    mo15690D_().m16435f().m16429a("Failed to obtain Firebase Analytics instance");
                    return null;
                }
            } catch (ClassNotFoundException unused3) {
                return null;
            }
        } else {
            mo15690D_().m16431x().m16429a("Disabled IID for tests.");
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: B */
    public final String m16468B() {
        m16486w();
        return this.f20766a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: C */
    public final String m16467C() {
        m16486w();
        return this.f20776k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: D */
    public final String m16466D() {
        m16486w();
        return this.f20777l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: E */
    public final int m16465E() {
        m16486w();
        return this.f20768c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: F */
    public final int m16464F() {
        m16486w();
        return this.f20775j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: G */
    public final List<String> m16463G() {
        return this.f20774i;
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
