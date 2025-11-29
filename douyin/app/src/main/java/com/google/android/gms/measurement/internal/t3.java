package com.google.android.gms.measurement.internal;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.common.util.g;
import com.google.android.gms.internal.measurement.ob;
import com.google.android.gms.internal.measurement.w9;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class t3 extends c3 {

    /* renamed from: c  reason: collision with root package name */
    private String f6639c;

    /* renamed from: d  reason: collision with root package name */
    private String f6640d;
    private int e;
    private String f;
    private String g;
    private long h;
    private long i;
    private long j;
    private List<String> k;
    private int l;
    private String m;
    private String n;
    private String o;

    /* JADX INFO: Access modifiers changed from: package-private */
    public t3(b5 b5Var, long j) {
        super(b5Var);
        this.j = j;
    }

    @VisibleForTesting
    @WorkerThread
    private final String H() {
        if (!ob.a() || !m().a(o.Q0)) {
            try {
                Class<?> loadClass = f().getClassLoader().loadClass("com.google.firebase.analytics.FirebaseAnalytics");
                if (loadClass == null) {
                    return null;
                }
                try {
                    Object invoke = loadClass.getDeclaredMethod("getInstance", Context.class).invoke(null, f());
                    if (invoke == null) {
                        return null;
                    }
                    try {
                        return (String) loadClass.getDeclaredMethod("getFirebaseInstanceId", new Class[0]).invoke(invoke, new Object[0]);
                    } catch (Exception unused) {
                        b().z().a("Failed to retrieve Firebase Instance Id");
                        return null;
                    }
                } catch (Exception unused2) {
                    b().y().a("Failed to obtain Firebase Analytics instance");
                    return null;
                }
            } catch (ClassNotFoundException unused3) {
            }
        } else {
            b().C().a("Disabled IID for tests.");
            return null;
        }
    }

    @Override // com.google.android.gms.measurement.internal.c3
    protected final boolean A() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String B() {
        x();
        return this.f6639c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String C() {
        x();
        return this.m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String D() {
        x();
        return this.n;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int E() {
        x();
        return this.e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int F() {
        x();
        return this.l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    public final List<String> G() {
        return this.k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final zzm a(String str) {
        String str2;
        Boolean b2;
        g();
        d();
        String B = B();
        String C = C();
        x();
        String str3 = this.f6640d;
        long E = E();
        x();
        String str4 = this.f;
        long n = m().n();
        x();
        g();
        if (this.h == 0) {
            this.h = this.f6673a.v().a(f(), f().getPackageName());
        }
        long j = this.h;
        boolean e = this.f6673a.e();
        boolean z = !k().x;
        g();
        d();
        String H = !this.f6673a.e() ? null : H();
        x();
        long j2 = this.i;
        long g = this.f6673a.g();
        int F = F();
        boolean booleanValue = m().s().booleanValue();
        ga m = m();
        m.d();
        Boolean b3 = m.b("google_analytics_ssaid_collection_enabled");
        boolean booleanValue2 = Boolean.valueOf(b3 == null || b3.booleanValue()).booleanValue();
        boolean A = k().A();
        String D = D();
        Boolean valueOf = (!m().e(B(), o.k0) || (b2 = m().b("google_analytics_default_allow_ad_personalization_signals")) == null) ? null : Boolean.valueOf(!b2.booleanValue());
        long j3 = this.j;
        List<String> list = m().e(B(), o.v0) ? this.k : null;
        if (!w9.a() || !m().e(B(), o.N0)) {
            str2 = null;
        } else {
            x();
            str2 = this.o;
        }
        return new zzm(B, C, str3, E, str4, n, j, str, e, z, H, j2, g, F, booleanValue, booleanValue2, A, D, valueOf, j3, list, str2);
    }

    @Override // com.google.android.gms.measurement.internal.x5, com.google.android.gms.measurement.internal.z5
    public final /* bridge */ /* synthetic */ w3 b() {
        return super.b();
    }

    @Override // com.google.android.gms.measurement.internal.d4, com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ void c() {
        super.c();
    }

    @Override // com.google.android.gms.measurement.internal.d4, com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ void d() {
        super.d();
    }

    @Override // com.google.android.gms.measurement.internal.d4, com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ void e() {
        super.e();
    }

    @Override // com.google.android.gms.measurement.internal.x5, com.google.android.gms.measurement.internal.z5
    public final /* bridge */ /* synthetic */ Context f() {
        return super.f();
    }

    @Override // com.google.android.gms.measurement.internal.d4, com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ void g() {
        super.g();
    }

    @Override // com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ i h() {
        return super.h();
    }

    @Override // com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ u3 i() {
        return super.i();
    }

    @Override // com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ s9 j() {
        return super.j();
    }

    @Override // com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ k4 k() {
        return super.k();
    }

    @Override // com.google.android.gms.measurement.internal.x5, com.google.android.gms.measurement.internal.z5
    public final /* bridge */ /* synthetic */ g l() {
        return super.l();
    }

    @Override // com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ ga m() {
        return super.m();
    }

    @Override // com.google.android.gms.measurement.internal.d4
    public final /* bridge */ /* synthetic */ z n() {
        return super.n();
    }

    @Override // com.google.android.gms.measurement.internal.d4
    public final /* bridge */ /* synthetic */ i6 o() {
        return super.o();
    }

    @Override // com.google.android.gms.measurement.internal.d4
    public final /* bridge */ /* synthetic */ t3 p() {
        return super.p();
    }

    @Override // com.google.android.gms.measurement.internal.x5, com.google.android.gms.measurement.internal.z5
    public final /* bridge */ /* synthetic */ fa q() {
        return super.q();
    }

    @Override // com.google.android.gms.measurement.internal.d4
    public final /* bridge */ /* synthetic */ r7 r() {
        return super.r();
    }

    @Override // com.google.android.gms.measurement.internal.d4
    public final /* bridge */ /* synthetic */ m7 s() {
        return super.s();
    }

    @Override // com.google.android.gms.measurement.internal.d4
    public final /* bridge */ /* synthetic */ s3 t() {
        return super.t();
    }

    @Override // com.google.android.gms.measurement.internal.d4
    public final /* bridge */ /* synthetic */ t8 u() {
        return super.u();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(28:2|(1:4)(6:114|6|(1:9)(2:10|(1:12))|112|13|(27:15|(1:17)(1:18)|116|19|23|(1:28)(1:27)|29|(1:34)(1:33)|35|(1:(1:38)(1:39))|(2:41|(2:43|(1:45))(1:(1:(14:56|58|(1:62)|118|63|(1:65)(1:66)|67|68|(2:81|(1:83))(4:72|(1:74)(1:75)|76|(1:80))|(1:85)|88|(3:90|(3:92|(1:94)(3:96|(3:99|(1:121)|97)|120)|95)(0)|(1:102))|103|(1:(2:106|107)(2:108|109))(2:110|111))(1:55))(2:49|(1:51))))|57|58|(2:60|62)|118|63|(0)(0)|67|68|(1:70)|81|(0)|(0)|88|(0)|103|(0)(0)))|5|23|(1:25)|28|29|(1:31)|34|35|(0)|(0)|57|58|(0)|118|63|(0)(0)|67|68|(0)|81|(0)|(0)|88|(0)|103|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x020d, code lost:
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x020e, code lost:
        b().u().a("getGoogleAppId or isMeasurementEnabled failed with exception. appId", com.google.android.gms.measurement.internal.w3.a(r0), r2);
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01ac A[Catch: IllegalStateException -> 0x020d, TRY_ENTER, TryCatch #3 {IllegalStateException -> 0x020d, blocks: (B:63:0x0195, B:67:0x01a2, B:70:0x01ac, B:72:0x01b8, B:76:0x01cf, B:78:0x01d7, B:80:0x01dd, B:81:0x01e4, B:83:0x01ea, B:85:0x01fb), top: B:118:0x0195 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01ea A[Catch: IllegalStateException -> 0x020d, TryCatch #3 {IllegalStateException -> 0x020d, blocks: (B:63:0x0195, B:67:0x01a2, B:70:0x01ac, B:72:0x01b8, B:76:0x01cf, B:78:0x01d7, B:80:0x01dd, B:81:0x01e4, B:83:0x01ea, B:85:0x01fb), top: B:118:0x0195 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01fb A[Catch: IllegalStateException -> 0x020d, TRY_LEAVE, TryCatch #3 {IllegalStateException -> 0x020d, blocks: (B:63:0x0195, B:67:0x01a2, B:70:0x01ac, B:72:0x01b8, B:76:0x01cf, B:78:0x01d7, B:80:0x01dd, B:81:0x01e4, B:83:0x01ea, B:85:0x01fb), top: B:118:0x0195 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0230  */
    @Override // com.google.android.gms.measurement.internal.c3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected final void v() {
        /*
            Method dump skipped, instructions count: 654
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.t3.v():void");
    }

    @Override // com.google.android.gms.measurement.internal.x5, com.google.android.gms.measurement.internal.z5
    public final /* bridge */ /* synthetic */ y4 a() {
        return super.a();
    }
}
