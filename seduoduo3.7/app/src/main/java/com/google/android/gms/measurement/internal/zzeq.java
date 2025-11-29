package com.google.android.gms.measurement.internal;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzmb;
import com.google.android.gms.internal.measurement.zznq;
import com.google.android.gms.internal.measurement.zzpg;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzeq extends zzg {

    /* renamed from: c */
    public String f21330c;

    /* renamed from: d */
    public String f21331d;

    /* renamed from: e */
    public int f21332e;

    /* renamed from: f */
    public String f21333f;

    /* renamed from: g */
    public String f21334g;

    /* renamed from: h */
    public long f21335h;

    /* renamed from: i */
    public long f21336i;

    /* renamed from: j */
    public List<String> f21337j;

    /* renamed from: k */
    public int f21338k;

    /* renamed from: l */
    public String f21339l;

    /* renamed from: m */
    public String f21340m;

    /* renamed from: n */
    public String f21341n;

    public zzeq(zzgb zzgbVar, long j) {
        super(zzgbVar);
        this.f21336i = j;
    }

    /* renamed from: A */
    public final String m22622A() {
        m22412v();
        return this.f21330c;
    }

    /* renamed from: B */
    public final String m22621B() {
        m22412v();
        return this.f21339l;
    }

    /* renamed from: C */
    public final String m22620C() {
        m22412v();
        return this.f21340m;
    }

    /* renamed from: D */
    public final String m22619D() {
        m22412v();
        return this.f21341n;
    }

    /* renamed from: E */
    public final int m22618E() {
        m22412v();
        return this.f21332e;
    }

    /* renamed from: F */
    public final int m22617F() {
        m22412v();
        return this.f21338k;
    }

    @Nullable
    /* renamed from: G */
    public final List<String> m22616G() {
        return this.f21337j;
    }

    @VisibleForTesting
    @WorkerThread
    /* renamed from: H */
    public final String m22615H() {
        if (!zzpg.m22878a() || !m22337l().m21929a(zzat.f21196oa)) {
            try {
                Class<?> loadClass = mo22088f().getClassLoader().loadClass("com.google.firebase.analytics.FirebaseAnalytics");
                if (loadClass == null) {
                    return null;
                }
                try {
                    Object invoke = loadClass.getDeclaredMethod("getInstance", Context.class).invoke(null, mo22088f());
                    if (invoke == null) {
                        return null;
                    }
                    try {
                        return (String) loadClass.getDeclaredMethod("getFirebaseInstanceId", new Class[0]).invoke(invoke, new Object[0]);
                    } catch (Exception unused) {
                        mo22086h().m22571x().m22567a("Failed to retrieve Firebase Instance Id");
                        return null;
                    }
                } catch (Exception unused2) {
                    mo22086h().m22572w().m22567a("Failed to obtain Firebase Analytics instance");
                    return null;
                }
            } catch (ClassNotFoundException unused3) {
            }
        } else {
            mo22086h().m22590A().m22567a("Disabled IID for tests.");
            return null;
        }
    }

    @WorkerThread
    /* renamed from: a */
    public final zzn m22614a(String str) {
        long j;
        mo22342c();
        String A = m22622A();
        String B = m22621B();
        m22412v();
        String str2 = this.f21331d;
        long E = m22618E();
        m22412v();
        String str3 = this.f21333f;
        m22412v();
        mo22342c();
        if (this.f21335h == 0) {
            this.f21335h = this.f21601a.m22373u().m22027a(mo22088f(), mo22088f().getPackageName());
        }
        long j2 = this.f21335h;
        boolean c = this.f21601a.m22387c();
        boolean z = !m22338k().f21450w;
        mo22342c();
        String H = !this.f21601a.m22387c() ? null : m22615H();
        zzgb zzgbVar = this.f21601a;
        Long valueOf = Long.valueOf(zzgbVar.m22379o().f21438k.m22460a());
        if (valueOf.longValue() == 0) {
            j = zzgbVar.f21524H;
        } else {
            j = Math.min(zzgbVar.f21524H, valueOf.longValue());
        }
        int F = m22617F();
        boolean booleanValue = m22337l().m21906p().booleanValue();
        Boolean f = m22337l().m21915f("google_analytics_ssaid_collection_enabled");
        boolean booleanValue2 = Boolean.valueOf(f == null || f.booleanValue()).booleanValue();
        zzfj k = m22338k();
        k.mo22342c();
        boolean z2 = k.m22477s().getBoolean("deferred_analytics_collection", false);
        String C = m22620C();
        Boolean f2 = m22337l().m21915f("google_analytics_default_allow_ad_personalization_signals");
        return new zzn(A, B, str2, E, str3, 31049L, j2, str, c, z, H, 0L, j, F, booleanValue, booleanValue2, z2, C, f2 == null ? null : Boolean.valueOf(true ^ f2.booleanValue()), this.f21336i, this.f21337j, (!zznq.m22943a() || !m22337l().m21929a(zzat.f21190la)) ? null : m22619D(), (!zzmb.m23010a() || !m22337l().m21929a(zzat.f21153Ra)) ? "" : m22338k().m22470z().m22775a());
    }

    @Override // com.google.android.gms.measurement.internal.zzg
    /* renamed from: y */
    public final boolean mo22167y() {
        return true;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(32:2|(1:4)(6:118|6|(1:9)(2:10|(1:12))|116|13|(31:15|(1:17)(1:18)|120|19|23|(1:28)(1:27)|29|(1:34)(1:33)|35|(1:(1:38)(1:39))|(3:41|42|(17:54|56|(1:58)|122|59|(1:64)(1:63)|65|(1:67)(1:68)|69|70|(2:83|(1:85))(4:74|(1:76)(1:77)|78|(1:82))|(3:87|(1:89)(1:90)|91)|94|(3:96|(1:98)(3:100|(3:103|(1:125)|101)|124)|99)|(1:106)|107|(1:(2:110|111)(2:112|113))(2:114|115)))|55|56|(0)|122|59|(1:61)|64|65|(0)(0)|69|70|(1:72)|83|(0)|(0)|94|(0)|(0)|107|(0)(0)))|5|23|(1:25)|28|29|(1:31)|34|35|(0)|(0)|55|56|(0)|122|59|(0)|64|65|(0)(0)|69|70|(0)|83|(0)|(0)|94|(0)|(0)|107|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0253, code lost:
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0254, code lost:
        mo22086h().m22576s().m22565a("Fetching Google App Id failed with exception. appId", com.google.android.gms.measurement.internal.zzex.m22581a(r0), r2);
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01b9 A[Catch: IllegalStateException -> 0x0253, TryCatch #3 {IllegalStateException -> 0x0253, blocks: (B:59:0x01b3, B:61:0x01b9, B:63:0x01c5, B:64:0x01d0, B:65:0x01d4, B:69:0x01dd, B:72:0x01e7, B:74:0x01f3, B:78:0x020a, B:80:0x0212, B:82:0x0218, B:83:0x021f, B:85:0x0225, B:87:0x0236, B:89:0x024a, B:90:0x024d, B:91:0x024f), top: B:122:0x01b3 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01e7 A[Catch: IllegalStateException -> 0x0253, TRY_ENTER, TryCatch #3 {IllegalStateException -> 0x0253, blocks: (B:59:0x01b3, B:61:0x01b9, B:63:0x01c5, B:64:0x01d0, B:65:0x01d4, B:69:0x01dd, B:72:0x01e7, B:74:0x01f3, B:78:0x020a, B:80:0x0212, B:82:0x0218, B:83:0x021f, B:85:0x0225, B:87:0x0236, B:89:0x024a, B:90:0x024d, B:91:0x024f), top: B:122:0x01b3 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0225 A[Catch: IllegalStateException -> 0x0253, TryCatch #3 {IllegalStateException -> 0x0253, blocks: (B:59:0x01b3, B:61:0x01b9, B:63:0x01c5, B:64:0x01d0, B:65:0x01d4, B:69:0x01dd, B:72:0x01e7, B:74:0x01f3, B:78:0x020a, B:80:0x0212, B:82:0x0218, B:83:0x021f, B:85:0x0225, B:87:0x0236, B:89:0x024a, B:90:0x024d, B:91:0x024f), top: B:122:0x01b3 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0236 A[Catch: IllegalStateException -> 0x0253, TryCatch #3 {IllegalStateException -> 0x0253, blocks: (B:59:0x01b3, B:61:0x01b9, B:63:0x01c5, B:64:0x01d0, B:65:0x01d4, B:69:0x01dd, B:72:0x01e7, B:74:0x01f3, B:78:0x020a, B:80:0x0212, B:82:0x0218, B:83:0x021f, B:85:0x0225, B:87:0x0236, B:89:0x024a, B:90:0x024d, B:91:0x024f), top: B:122:0x01b3 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0274  */
    @Override // com.google.android.gms.measurement.internal.zzg
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void mo22409z() {
        /*
            Method dump skipped, instructions count: 730
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzeq.mo22409z():void");
    }
}
