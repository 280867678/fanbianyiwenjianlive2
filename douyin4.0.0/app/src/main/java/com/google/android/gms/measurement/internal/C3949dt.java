package com.google.android.gms.measurement.internal;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.util.AbstractC3319f;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.C3714jw;
import com.google.android.gms.internal.measurement.C3760lo;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.dt */
/* loaded from: classes.dex */
public final class C3949dt extends AbstractC3932dc {

    /* renamed from: a */
    private String f22792a;

    /* renamed from: b */
    private String f22793b;

    /* renamed from: c */
    private int f22794c;

    /* renamed from: d */
    private String f22795d;

    /* renamed from: e */
    private String f22796e;

    /* renamed from: f */
    private long f22797f;

    /* renamed from: g */
    private long f22798g;

    /* renamed from: h */
    private long f22799h;

    /* renamed from: i */
    private List<String> f22800i;

    /* renamed from: j */
    private int f22801j;

    /* renamed from: k */
    private String f22802k;

    /* renamed from: l */
    private String f22803l;

    /* renamed from: m */
    private String f22804m;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3949dt(C3985fb fbVar, long j) {
        super(fbVar);
        this.f22799h = j;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3932dc
    /* renamed from: z */
    protected final boolean mo18633z() {
        return true;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(24:2|(1:4)(6:107|5|(1:8)(2:9|(1:11))|111|12|(3:14|(1:16)|17))|19|(1:24)(1:23)|25|(1:30)(1:29)|31|(1:(1:34)(1:35))|(2:37|(2:39|(1:41))(1:(1:(13:52|54|(1:58)|109|59|(1:61)(1:62)|63|(2:76|(1:78))(4:67|(1:69)(1:70)|71|(1:75))|(1:80)|83|(3:85|(2:87|(1:89)(2:90|(2:91|(2:93|(2:114|95))(1:113))))(0)|(1:97))|98|(1:(2:101|102)(2:103|104))(2:105|106))(1:51))(2:45|(1:47))))|53|54|(2:56|58)|109|59|(0)(0)|63|(1:65)|76|(0)|(0)|83|(0)|98|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0212, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0213, code lost:
        mo18276C_().m19035I_().m19012a("getGoogleAppId or isMeasurementEnabled failed with exception. appId", com.google.android.gms.measurement.internal.C3952dw.m19028a(r3), r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01ed A[Catch: IllegalStateException -> 0x0212, TryCatch #1 {IllegalStateException -> 0x0212, blocks: (B:59:0x0195, B:63:0x01a3, B:65:0x01ab, B:67:0x01b7, B:71:0x01d0, B:73:0x01d8, B:75:0x01de, B:76:0x01e7, B:78:0x01ed, B:80:0x0200), top: B:109:0x0195 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0200 A[Catch: IllegalStateException -> 0x0212, TRY_LEAVE, TryCatch #1 {IllegalStateException -> 0x0212, blocks: (B:59:0x0195, B:63:0x01a3, B:65:0x01ab, B:67:0x01b7, B:71:0x01d0, B:73:0x01d8, B:75:0x01de, B:76:0x01e7, B:78:0x01ed, B:80:0x0200), top: B:109:0x0195 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0235  */
    @Override // com.google.android.gms.measurement.internal.AbstractC3932dc
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected final void mo19054A() {
        /*
            Method dump skipped, instructions count: 659
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C3949dt.mo19054A():void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: a */
    public final zzm m19046a(String str) {
        String str2;
        Boolean b;
        mo18251j();
        mo18253h();
        String B = m19053B();
        String C = m19052C();
        m19071w();
        String str3 = this.f22793b;
        long E = m19050E();
        m19071w();
        String str4 = this.f22795d;
        long b2 = mo18278A_().m18414b();
        m19071w();
        mo18251j();
        if (this.f22797f == 0) {
            this.f22797f = this.f23060x.m18905i().m18504a(mo18272G_(), mo18272G_().getPackageName());
        }
        long j = this.f22797f;
        boolean B2 = this.f23060x.m18933B();
        boolean z = !mo18277B_().f22872s;
        mo18251j();
        mo18253h();
        String H = !this.f23060x.m18933B() ? null : m19047H();
        m19071w();
        long j2 = this.f22798g;
        long C2 = this.f23060x.m18932C();
        int F = m19049F();
        boolean booleanValue = mo18278A_().m18402f().booleanValue();
        C4126kg A_ = mo18278A_();
        A_.mo18253h();
        Boolean b3 = A_.m18413b("google_analytics_ssaid_collection_enabled");
        boolean booleanValue2 = Boolean.valueOf(b3 == null || b3.booleanValue()).booleanValue();
        boolean w = mo18277B_().m18986w();
        String D = m19051D();
        Boolean valueOf = (!mo18278A_().m18403e(m19053B(), C4132o.f23476ag) || (b = mo18278A_().m18413b("google_analytics_default_allow_ad_personalization_signals")) == null) ? null : Boolean.valueOf(!b.booleanValue());
        long j3 = this.f22799h;
        List<String> list = mo18278A_().m18403e(m19053B(), C4132o.f23487ar) ? this.f22800i : null;
        if (!C3714jw.m19983b() || !mo18278A_().m18403e(m19053B(), C4132o.f23454aI)) {
            str2 = null;
        } else {
            m19071w();
            str2 = this.f22804m;
        }
        return new zzm(B, C, str3, E, str4, b2, j, str, B2, z, H, j2, C2, F, booleanValue, booleanValue2, w, D, valueOf, j3, list, str2);
    }

    @VisibleForTesting
    @WorkerThread
    /* renamed from: H */
    private final String m19047H() {
        if (!C3760lo.m19905b() || !mo18278A_().m18419a(C4132o.f23457aL)) {
            try {
                Class<?> loadClass = mo18272G_().getClassLoader().loadClass("com.google.firebase.analytics.FirebaseAnalytics");
                if (loadClass == null) {
                    return null;
                }
                try {
                    Object invoke = loadClass.getDeclaredMethod("getInstance", Context.class).invoke(null, mo18272G_());
                    if (invoke == null) {
                        return null;
                    }
                    try {
                        return (String) loadClass.getDeclaredMethod("getFirebaseInstanceId", new Class[0]).invoke(invoke, new Object[0]);
                    } catch (Exception unused) {
                        mo18276C_().m19019u().m19014a("Failed to retrieve Firebase Instance Id");
                        return null;
                    }
                } catch (Exception unused2) {
                    mo18276C_().m19020f().m19014a("Failed to obtain Firebase Analytics instance");
                    return null;
                }
            } catch (ClassNotFoundException unused3) {
                return null;
            }
        } else {
            mo18276C_().m19016x().m19014a("Disabled IID for tests.");
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: B */
    public final String m19053B() {
        m19071w();
        return this.f22792a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: C */
    public final String m19052C() {
        m19071w();
        return this.f22802k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: D */
    public final String m19051D() {
        m19071w();
        return this.f22803l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: E */
    public final int m19050E() {
        m19071w();
        return this.f22794c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: F */
    public final int m19049F() {
        m19071w();
        return this.f22801j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: G */
    public final List<String> m19048G() {
        return this.f22800i;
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
