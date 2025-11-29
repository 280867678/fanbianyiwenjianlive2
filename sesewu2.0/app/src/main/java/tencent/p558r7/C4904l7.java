package tencent.p558r7;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import tencent.p279i7.C2384c;
import tencent.p279i7.C2387f;
import tencent.p465o7.C3843lb;
import tencent.p465o7.C3978ub;
import tencent.p465o7.C4009wc;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.l7 */
/* loaded from: classes.dex */
public final class C4904l7 extends AbstractC4781b4 {

    /* renamed from: c */
    public C4892k7 f19058c;

    /* renamed from: d */
    public C4967qa f19059d;

    /* renamed from: f */
    public boolean f19061f;

    /* renamed from: n */
    public final C5015ua f19069n;

    /* renamed from: e */
    public final Set f19060e = new CopyOnWriteArraySet();

    /* renamed from: h */
    public final Object f19063h = new Object();

    /* renamed from: o */
    public boolean f19070o = true;

    /* renamed from: p */
    public final AbstractC4931na f19071p = new C4771a7(this);

    /* renamed from: g */
    public final AtomicReference f19062g = new AtomicReference();

    /* renamed from: i */
    public C4860i f19064i = new C4860i(null, null);

    /* renamed from: j */
    public int f19065j = 100;

    /* renamed from: l */
    public long f19067l = -1;

    /* renamed from: m */
    public int f19068m = 100;

    /* renamed from: k */
    public final AtomicLong f19066k = new AtomicLong(0);

    public C4904l7(C4866i5 i5Var) {
        super(i5Var);
        this.f19069n = new C5015ua(i5Var);
    }

    /* renamed from: H */
    public static /* bridge */ /* synthetic */ void m4108H(C4904l7 l7Var, C4860i iVar, C4860i iVar2) {
        boolean z;
        EnumC4848h hVar = EnumC4848h.AD_STORAGE;
        EnumC4848h hVar2 = EnumC4848h.ANALYTICS_STORAGE;
        EnumC4848h[] hVarArr = {hVar2, hVar};
        int i = 0;
        while (true) {
            if (i >= 2) {
                z = false;
                break;
            }
            EnumC4848h hVar3 = hVarArr[i];
            if (!iVar2.m4186e(hVar3) && iVar.m4186e(hVar3)) {
                z = true;
                break;
            }
            i++;
        }
        boolean h = iVar.m4183h(iVar2, hVar2, hVar);
        if (z || h) {
            l7Var.f18755a.m4161q().m3947o();
        }
    }

    /* renamed from: I */
    public static void m4107I(C4904l7 l7Var, C4860i iVar, int i, long j, boolean z, boolean z2) {
        l7Var.mo4266h();
        l7Var.m4334i();
        if (j > l7Var.f19067l || !C4860i.m4185f(l7Var.f19068m, i)) {
            C4925n4 t = l7Var.f18755a.m4158t();
            C4866i5 i5Var = t.f18755a;
            t.mo4266h();
            if (t.m4045u(i)) {
                SharedPreferences.Editor edit = t.m4051o().edit();
                edit.putString("consent_settings", iVar.m4187d());
                edit.putInt("consent_source", i);
                edit.apply();
                l7Var.f19067l = j;
                l7Var.f19068m = i;
                C4773a9 y = l7Var.f18755a.m4153y();
                y.mo4266h();
                y.m4334i();
                if (z) {
                    y.m4344u();
                    y.f18755a.m4160r().m3934m();
                }
                if (y.m4350o()) {
                    y.m4345t(new RunnableC4929n8(y, y.m4348q(false)));
                }
                if (z2) {
                    l7Var.f18755a.m4153y().m4339z(new AtomicReference());
                    return;
                }
                return;
            }
            l7Var.f18755a.mo4174d().f19584l.m3908b("Lower precedence consent source ignored, proposed source", Integer.valueOf(i));
            return;
        }
        l7Var.f18755a.mo4174d().f19584l.m3908b("Dropped out-of-date consent setting, proposed settings", iVar);
    }

    /* renamed from: A */
    public final void m4115A(Object obj) {
        Objects.requireNonNull((C2384c) this.f18755a.f18962n);
        m4114B("auto", "_ldl", obj, true, System.currentTimeMillis());
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006c  */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m4114B(java.lang.String r16, java.lang.String r17, java.lang.Object r18, boolean r19, long r20) {
        /*
            r15 = this;
            r6 = r15
            r2 = r17
            r0 = r18
            if (r16 != 0) goto La
            java.lang.String r1 = "app"
            goto Lc
        La:
            r1 = r16
        Lc:
            r3 = 6
            r4 = 0
            r5 = 24
            if (r19 == 0) goto L1e
            tencent.r7.i5 r3 = r6.f18755a
            tencent.r7.oa r3 = r3.m4178A()
            int r3 = r3.m4000l0(r2)
        L1c:
            r11 = r3
            goto L45
        L1e:
            tencent.r7.i5 r7 = r6.f18755a
            tencent.r7.oa r7 = r7.m4178A()
            java.lang.String r8 = "user property"
            boolean r9 = r7.m4022Q(r8, r2)
            if (r9 != 0) goto L2d
        L2c:
            goto L1c
        L2d:
            java.lang.String[] r9 = tencent.p558r7.C4855h6.f18887a
            r10 = 0
            boolean r9 = r7.m4026M(r8, r9, r10, r2)
            if (r9 != 0) goto L39
            r3 = 15
            goto L1c
        L39:
            tencent.r7.i5 r9 = r7.f18755a
            tencent.r7.g r9 = r9.f18955g
            boolean r7 = r7.m4027L(r8, r5, r2)
            if (r7 != 0) goto L44
            goto L2c
        L44:
            r11 = r4
        L45:
            r3 = 1
            if (r11 == 0) goto L6c
            tencent.r7.i5 r0 = r6.f18755a
            tencent.r7.oa r0 = r0.m4178A()
            tencent.r7.i5 r1 = r6.f18755a
            tencent.r7.g r1 = r1.f18955g
            java.lang.String r13 = r0.m3991r(r2, r5, r3)
            if (r2 == 0) goto L5c
            int r4 = r17.length()
        L5c:
            r14 = r4
            tencent.r7.i5 r0 = r6.f18755a
            tencent.r7.oa r8 = r0.m4178A()
            tencent.r7.na r9 = r6.f19071p
            r10 = 0
            java.lang.String r12 = "_ev"
            r8.m4038A(r9, r10, r11, r12, r13, r14)
            return
        L6c:
            if (r0 == 0) goto Lbd
            tencent.r7.i5 r7 = r6.f18755a
            tencent.r7.oa r7 = r7.m4178A()
            int r11 = r7.m4005h0(r2, r0)
            if (r11 == 0) goto La8
            tencent.r7.i5 r1 = r6.f18755a
            tencent.r7.oa r1 = r1.m4178A()
            tencent.r7.i5 r7 = r6.f18755a
            tencent.r7.g r7 = r7.f18955g
            java.lang.String r13 = r1.m3991r(r2, r5, r3)
            boolean r1 = r0 instanceof java.lang.String
            if (r1 != 0) goto L90
            boolean r1 = r0 instanceof java.lang.CharSequence
            if (r1 == 0) goto L98
        L90:
            java.lang.String r0 = r18.toString()
            int r4 = r0.length()
        L98:
            r14 = r4
            tencent.r7.i5 r0 = r6.f18755a
            tencent.r7.oa r8 = r0.m4178A()
            tencent.r7.na r9 = r6.f19071p
            r10 = 0
            java.lang.String r12 = "_ev"
            r8.m4038A(r9, r10, r11, r12, r13, r14)
            return
        La8:
            tencent.r7.i5 r3 = r6.f18755a
            tencent.r7.oa r3 = r3.m4178A()
            java.lang.Object r5 = r3.m3995p(r2, r0)
            if (r5 == 0) goto Lbc
            r0 = r15
            r2 = r17
            r3 = r20
            r0.m4096u(r1, r2, r3, r5)
        Lbc:
            return
        Lbd:
            r5 = 0
            r0 = r15
            r2 = r17
            r3 = r20
            r0.m4096u(r1, r2, r3, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p558r7.C4904l7.m4114B(java.lang.String, java.lang.String, java.lang.Object, boolean, long):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007d  */
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m4113C(java.lang.String r10, java.lang.String r11, java.lang.Object r12, long r13) {
        /*
            r9 = this;
            tencent.p681v6.C5817h0.m2436n(r10)
            tencent.p681v6.C5817h0.m2436n(r11)
            r9.mo4266h()
            r9.m4334i()
            java.lang.String r0 = "allow_personalized_ads"
            boolean r0 = r0.equals(r11)
            r1 = 1
            java.lang.String r2 = "_npa"
            if (r0 == 0) goto L65
            boolean r0 = r12 instanceof java.lang.String
            if (r0 == 0) goto L53
            r0 = r12
            java.lang.String r0 = (java.lang.String) r0
            boolean r3 = android.text.TextUtils.isEmpty(r0)
            if (r3 != 0) goto L53
            java.util.Locale r11 = java.util.Locale.ENGLISH
            java.lang.String r11 = r0.toLowerCase(r11)
            java.lang.String r12 = "false"
            boolean r11 = r12.equals(r11)
            r3 = 1
            if (r1 == r11) goto L37
            r5 = 0
            goto L38
        L37:
            r5 = r3
        L38:
            java.lang.Long r11 = java.lang.Long.valueOf(r5)
            tencent.r7.i5 r0 = r9.f18755a
            tencent.r7.n4 r0 = r0.m4158t()
            tencent.r7.m4 r0 = r0.f19221m
            long r5 = r11.longValue()
            int r3 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r3 != 0) goto L4e
            java.lang.String r12 = "true"
        L4e:
            r0.m4054b(r12)
            r7 = r11
            goto L63
        L53:
            if (r12 != 0) goto L65
            tencent.r7.i5 r11 = r9.f18755a
            tencent.r7.n4 r11 = r11.m4158t()
            tencent.r7.m4 r11 = r11.f19221m
            java.lang.String r0 = "unset"
            r11.m4054b(r0)
            r7 = r12
        L63:
            r4 = r2
            goto L67
        L65:
            r4 = r11
            r7 = r12
        L67:
            tencent.r7.i5 r11 = r9.f18755a
            boolean r11 = r11.m4171g()
            if (r11 != 0) goto L7d
            tencent.r7.i5 r10 = r9.f18755a
            tencent.r7.z3 r10 = r10.mo4174d()
            tencent.r7.x3 r10 = r10.f19586n
            java.lang.String r11 = "User property not set since app measurement is disabled"
            r10.m3909a(r11)
            return
        L7d:
            tencent.r7.i5 r11 = r9.f18755a
            boolean r11 = r11.m4169i()
            if (r11 != 0) goto L86
            return
        L86:
            tencent.r7.ka r11 = new tencent.r7.ka
            r3 = r11
            r5 = r13
            r8 = r10
            r3.<init>(r4, r5, r7, r8)
            tencent.r7.i5 r10 = r9.f18755a
            tencent.r7.a9 r10 = r10.m4153y()
            r10.mo4266h()
            r10.m4334i()
            r10.m4344u()
            tencent.r7.i5 r12 = r10.f18755a
            tencent.r7.t3 r12 = r12.m4160r()
            java.util.Objects.requireNonNull(r12)
            android.os.Parcel r13 = android.os.Parcel.obtain()
            r14 = 0
            tencent.p558r7.C4907la.m4090a(r11, r13, r14)
            byte[] r0 = r13.marshall()
            r13.recycle()
            int r13 = r0.length
            r2 = 131072(0x20000, float:1.83671E-40)
            if (r13 <= r2) goto Lc8
            tencent.r7.i5 r12 = r12.f18755a
            tencent.r7.z3 r12 = r12.mo4174d()
            tencent.r7.x3 r12 = r12.f19579g
            java.lang.String r13 = "User property too long for local database. Sending directly to service"
            r12.m3909a(r13)
            goto Lcc
        Lc8:
            boolean r14 = r12.m3932o(r1, r0)
        Lcc:
            tencent.r7.sa r12 = r10.m4348q(r1)
            tencent.r7.c8 r13 = new tencent.r7.c8
            r13.<init>(r10, r12, r14, r11)
            r10.m4345t(r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p558r7.C4904l7.m4113C(java.lang.String, java.lang.String, java.lang.Object, long):void");
    }

    /* renamed from: D */
    public final void m4112D(Bundle bundle, long j) {
        if (TextUtils.isEmpty(this.f18755a.m4161q().m3948n())) {
            m4094w(bundle, 0, j);
        } else {
            this.f18755a.mo4174d().f19583k.m3909a("Using developer consent only; google app id found");
        }
    }

    /* renamed from: E */
    public final void m4111E(Boolean bool, boolean z) {
        mo4266h();
        m4334i();
        this.f18755a.mo4174d().f19585m.m3908b("Setting app measurement enabled (FE)", bool);
        this.f18755a.m4158t().m4048r(bool);
        if (z) {
            C4925n4 t = this.f18755a.m4158t();
            C4866i5 i5Var = t.f18755a;
            t.mo4266h();
            SharedPreferences.Editor edit = t.m4051o().edit();
            if (bool != null) {
                edit.putBoolean("measurement_enabled_from_api", bool.booleanValue());
            } else {
                edit.remove("measurement_enabled_from_api");
            }
            edit.apply();
        }
        C4866i5 i5Var2 = this.f18755a;
        i5Var2.mo4177a().mo4266h();
        if (i5Var2.f18945D || (bool != null && !bool.booleanValue())) {
            m4110F();
        }
    }

    /* renamed from: F */
    public final void m4110F() {
        mo4266h();
        String a = this.f18755a.m4158t().f19221m.m4055a();
        if (a != null) {
            if ("unset".equals(a)) {
                Objects.requireNonNull((C2384c) this.f18755a.f18962n);
                m4113C("app", "_npa", null, System.currentTimeMillis());
            } else {
                Long valueOf = Long.valueOf(true != "true".equals(a) ? 0L : 1L);
                Objects.requireNonNull((C2384c) this.f18755a.f18962n);
                m4113C("app", "_npa", valueOf, System.currentTimeMillis());
            }
        }
        if (!this.f18755a.m4171g() || !this.f19070o) {
            this.f18755a.mo4174d().f19585m.m3909a("Updating Scion state (FE)");
            C4773a9 y = this.f18755a.m4153y();
            y.mo4266h();
            y.m4334i();
            y.m4345t(new RunnableC4917m8(y, y.m4348q(true)));
            return;
        }
        this.f18755a.mo4174d().f19585m.m3909a("Recording app launch after enabling measurement for the first time (FE)");
        m4106J();
        C3978ub.m5657b();
        if (this.f18755a.f18955g.m4241v(null, C4924n3.f19169f0)) {
            this.f18755a.m4152z().f19323d.m3974a();
        }
        this.f18755a.mo4177a().m4262r(new RunnableC4951p6(this));
    }

    /* renamed from: G */
    public final String m4109G() {
        return (String) this.f19062g.get();
    }

    /* renamed from: J */
    public final void m4106J() {
        mo4266h();
        m4334i();
        if (this.f18755a.m4169i()) {
            if (this.f18755a.f18955g.m4241v(null, C4924n3.f19157Z)) {
                C4836g gVar = this.f18755a.f18955g;
                C4776b bVar = gVar.f18755a.f18954f;
                Boolean t = gVar.m4243t("google_analytics_deferred_deep_link_enabled");
                if (t != null && t.booleanValue()) {
                    this.f18755a.mo4174d().f19585m.m3909a("Deferred Deep Link feature enabled.");
                    this.f18755a.mo4177a().m4262r(new Runnable() { // from class: tencent.r7.l6
                        @Override // java.lang.Runnable
                        public final void run() {
                            Pair pair;
                            NetworkInfo activeNetworkInfo;
                            C4904l7 l7Var = C4904l7.this;
                            l7Var.mo4266h();
                            if (!l7Var.f18755a.m4158t().f19226r.m4179b()) {
                                long a = l7Var.f18755a.m4158t().f19227s.m4119a();
                                l7Var.f18755a.m4158t().f19227s.m4118b(1 + a);
                                C4866i5 i5Var = l7Var.f18755a;
                                C4836g gVar2 = i5Var.f18955g;
                                if (a >= 5) {
                                    i5Var.mo4174d().f19581i.m3909a("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
                                    l7Var.f18755a.m4158t().f19226r.m4180a(true);
                                    return;
                                }
                                i5Var.mo4177a().mo4266h();
                                C4866i5.m4166l(i5Var.m4155w());
                                String m = i5Var.m4161q().m3949m();
                                C4925n4 t2 = i5Var.m4158t();
                                t2.mo4266h();
                                Objects.requireNonNull((C2384c) t2.f18755a.f18962n);
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                String str = t2.f19216h;
                                if (str == null || elapsedRealtime >= t2.f19218j) {
                                    t2.f19218j = t2.f18755a.f18955g.m4245r(m, C4924n3.f19160b) + elapsedRealtime;
                                    AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(true);
                                    try {
                                        AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(t2.f18755a.f18949a);
                                        t2.f19216h = "";
                                        String id = advertisingIdInfo.getId();
                                        if (id != null) {
                                            t2.f19216h = id;
                                        }
                                        t2.f19217i = advertisingIdInfo.isLimitAdTrackingEnabled();
                                    } catch (Exception e) {
                                        t2.f18755a.mo4174d().f19585m.m3908b("Unable to get advertising id", e);
                                        t2.f19216h = "";
                                    }
                                    AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(false);
                                    pair = new Pair(t2.f19216h, Boolean.valueOf(t2.f19217i));
                                } else {
                                    pair = new Pair(str, Boolean.valueOf(t2.f19217i));
                                }
                                if (!i5Var.f18955g.m4242u() || ((Boolean) pair.second).booleanValue() || TextUtils.isEmpty((CharSequence) pair.first)) {
                                    i5Var.mo4174d().f19585m.m3909a("ADID unavailable to retrieve Deferred Deep Link. Skipping");
                                    return;
                                }
                                C4952p7 w = i5Var.m4155w();
                                w.m4276k();
                                ConnectivityManager connectivityManager = (ConnectivityManager) w.f18755a.f18949a.getSystemService("connectivity");
                                URL url = null;
                                if (connectivityManager != null) {
                                    try {
                                        activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                                    } catch (SecurityException unused) {
                                    }
                                    if (activeNetworkInfo != null || !activeNetworkInfo.isConnected()) {
                                        i5Var.mo4174d().f19581i.m3909a("Network is not available for Deferred Deep Link request. Skipping");
                                        return;
                                    }
                                    C4943oa A = i5Var.m4178A();
                                    i5Var.m4161q().f18755a.f18955g.m4246q();
                                    String str2 = (String) pair.first;
                                    long a2 = i5Var.m4158t().f19227s.m4119a() - 1;
                                    Objects.requireNonNull(A);
                                    try {
                                        C5817h0.m2436n(str2);
                                        C5817h0.m2436n(m);
                                        String format = String.format("https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=%s&rdid=%s&bundleid=%s&retry=%s", String.format("v%s.%s", 61000L, Integer.valueOf(A.m3999m0())), str2, m, Long.valueOf(a2));
                                        if (m.equals(A.f18755a.f18955g.m4253j("debug.deferred.deeplink", ""))) {
                                            format = format.concat("&ddl_test=1");
                                        }
                                        url = new URL(format);
                                    } catch (IllegalArgumentException | MalformedURLException e2) {
                                        A.f18755a.mo4174d().f19578f.m3908b("Failed to create BOW URL for Deferred Deep Link. exception", e2.getMessage());
                                    }
                                    if (url != null) {
                                        C4952p7 w2 = i5Var.m4155w();
                                        C4842g5 g5Var = new C4842g5(i5Var);
                                        w2.mo4266h();
                                        w2.m4276k();
                                        w2.f18755a.mo4177a().m4263q(new RunnableC4940o7(w2, m, url, g5Var));
                                        return;
                                    }
                                    return;
                                }
                                activeNetworkInfo = null;
                                if (activeNetworkInfo != null) {
                                }
                                i5Var.mo4174d().f19581i.m3909a("Network is not available for Deferred Deep Link request. Skipping");
                                return;
                            }
                            l7Var.f18755a.mo4174d().f19585m.m3909a("Deferred Deep Link already retrieved. Not fetching again.");
                        }
                    });
                }
            }
            C4773a9 y = this.f18755a.m4153y();
            y.mo4266h();
            y.m4334i();
            C4991sa q = y.m4348q(true);
            y.f18755a.m4160r().m3932o(3, new byte[0]);
            y.m4345t(new RunnableC4845g8(y, q));
            this.f19070o = false;
            C4925n4 t2 = this.f18755a.m4158t();
            t2.mo4266h();
            String string = t2.m4051o().getString("previous_os_version", null);
            t2.f18755a.m4162p().m4276k();
            String str = Build.VERSION.RELEASE;
            if (!TextUtils.isEmpty(str) && !str.equals(string)) {
                SharedPreferences.Editor edit = t2.m4051o().edit();
                edit.putString("previous_os_version", str);
                edit.apply();
            }
            if (!TextUtils.isEmpty(string)) {
                this.f18755a.m4162p().m4276k();
                if (!string.equals(str)) {
                    Bundle bundle = new Bundle();
                    bundle.putString("_po", string);
                    m4101p("auto", "_ou", bundle);
                }
            }
        }
    }

    @Override // tencent.p558r7.AbstractC4781b4
    /* renamed from: k */
    public final boolean mo3936k() {
        return false;
    }

    /* renamed from: l */
    public final void m4105l(String str, String str2, Bundle bundle) {
        Objects.requireNonNull((C2384c) this.f18755a.f18962n);
        long currentTimeMillis = System.currentTimeMillis();
        C5817h0.m2436n(str);
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str);
        bundle2.putLong("creation_timestamp", currentTimeMillis);
        if (str2 != null) {
            bundle2.putString("expired_event_name", str2);
            bundle2.putBundle("expired_event_params", bundle);
        }
        this.f18755a.mo4177a().m4262r(new RunnableC5023v6(this, bundle2));
    }

    /* renamed from: m */
    public final void m4104m() {
        if ((this.f18755a.f18949a.getApplicationContext() instanceof Application) && this.f19058c != null) {
            ((Application) this.f18755a.f18949a.getApplicationContext()).unregisterActivityLifecycleCallbacks(this.f19058c);
        }
    }

    /* renamed from: n */
    public final void m4103n(String str, String str2, Bundle bundle) {
        Objects.requireNonNull((C2384c) this.f18755a.f18962n);
        m4102o(str, str2, bundle, true, true, System.currentTimeMillis());
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0054, code lost:
        if (r3 > 100) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0084, code lost:
        if (r6 > 100) goto L33;
     */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m4102o(java.lang.String r21, java.lang.String r22, android.os.Bundle r23, boolean r24, boolean r25, long r26) {
        /*
            Method dump skipped, instructions count: 358
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p558r7.C4904l7.m4102o(java.lang.String, java.lang.String, android.os.Bundle, boolean, boolean, long):void");
    }

    /* renamed from: p */
    public final void m4101p(String str, String str2, Bundle bundle) {
        mo4266h();
        Objects.requireNonNull((C2384c) this.f18755a.f18962n);
        m4100q(str, str2, System.currentTimeMillis(), bundle);
    }

    /* renamed from: q */
    public final void m4100q(String str, String str2, long j, Bundle bundle) {
        mo4266h();
        boolean z = true;
        if (this.f19059d != null && !C4943oa.m4017V(str2)) {
            z = false;
        }
        m4099r(str, str2, j, bundle, true, z, true, null);
    }

    /* JADX WARN: Type inference failed for: r14v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* renamed from: r */
    public final void m4099r(String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3, String str3) {
        ?? r14;
        boolean z4;
        ArrayList arrayList;
        long j2;
        boolean z5;
        boolean z6;
        Bundle[] bundleArr;
        Class<?> cls;
        C5817h0.m2436n(str);
        Objects.requireNonNull(bundle, "null reference");
        mo4266h();
        m4334i();
        if (this.f18755a.m4171g()) {
            List list = this.f18755a.m4161q().f19348i;
            if (list == null || list.contains(str2)) {
                if (!this.f19061f) {
                    this.f19061f = true;
                    try {
                        C4866i5 i5Var = this.f18755a;
                        if (!i5Var.f18953e) {
                            cls = Class.forName("com.google.android.gms.tagmanager.TagManagerService", true, i5Var.f18949a.getClassLoader());
                        } else {
                            cls = Class.forName("com.google.android.gms.tagmanager.TagManagerService");
                        }
                        try {
                            cls.getDeclaredMethod("initialize", Context.class).invoke(null, this.f18755a.f18949a);
                        } catch (Exception e) {
                            this.f18755a.mo4174d().f19581i.m3908b("Failed to invoke Tag Manager's initialize() method", e);
                        }
                    } catch (ClassNotFoundException unused) {
                        this.f18755a.mo4174d().f19584l.m3909a("Tag Manager is not found and thus will not be used");
                    }
                }
                if (!"_cmp".equals(str2) || !bundle.containsKey("gclid")) {
                    r14 = 0;
                } else {
                    C4776b bVar = this.f18755a.f18954f;
                    String string = bundle.getString("gclid");
                    Objects.requireNonNull((C2384c) this.f18755a.f18962n);
                    r14 = 0;
                    m4113C("auto", "_lgclid", string, System.currentTimeMillis());
                }
                C4776b bVar2 = this.f18755a.f18954f;
                if (z && (!C4943oa.f19276h[r14].equals(str2))) {
                    this.f18755a.m4178A().m3981y(bundle, this.f18755a.m4158t().f19231w.m4151a());
                }
                if (!z3) {
                    C4776b bVar3 = this.f18755a.f18954f;
                    if (!"_iap".equals(str2)) {
                        C4943oa A = this.f18755a.m4178A();
                        int i = 2;
                        if (A.m4022Q("event", str2)) {
                            if (!A.m4026M("event", C4831f6.f18838a, C4831f6.f18839b, str2)) {
                                i = 13;
                            } else {
                                C4836g gVar = A.f18755a.f18955g;
                                if (A.m4027L("event", 40, str2)) {
                                    i = r14;
                                }
                            }
                        }
                        if (i != 0) {
                            this.f18755a.mo4174d().f19580h.m3908b("Invalid public event name. Event will not be logged (FE)", this.f18755a.f18961m.m3923d(str2));
                            C4943oa A2 = this.f18755a.m4178A();
                            C4836g gVar2 = this.f18755a.f18955g;
                            String r = A2.m3991r(str2, 40, true);
                            int i2 = r14;
                            if (str2 != null) {
                                i2 = str2.length();
                            }
                            this.f18755a.m4178A().m4038A(this.f19071p, null, i, "_ev", r, i2);
                            return;
                        }
                    }
                }
                C4009wc.m5589b();
                if (this.f18755a.f18955g.m4241v(null, C4924n3.f19193r0)) {
                    C4866i5 i5Var2 = this.f18755a;
                    C4776b bVar4 = i5Var2.f18954f;
                    C4988s7 o = i5Var2.m4154x().m4358o(r14);
                    if (o != null && !bundle.containsKey("_sc")) {
                        o.f19393d = true;
                    }
                    C4943oa.m3982x(o, bundle, (!z || z3) ? r14 : true);
                } else {
                    C4866i5 i5Var3 = this.f18755a;
                    C4776b bVar5 = i5Var3.f18954f;
                    C4988s7 o2 = i5Var3.m4154x().m4358o(r14);
                    if (o2 != null && !bundle.containsKey("_sc")) {
                        o2.f19393d = true;
                    }
                    C4943oa.m3982x(o2, bundle, (!z || z3) ? r14 : true);
                }
                boolean equals = "am".equals(str);
                boolean V = C4943oa.m4017V(str2);
                if (!z || this.f19059d == null || V) {
                    z4 = equals;
                } else if (equals) {
                    z4 = true;
                } else {
                    this.f18755a.mo4174d().f19585m.m3907c("Passing event to registered event handler (FE)", this.f18755a.f18961m.m3923d(str2), this.f18755a.f18961m.m3925b(bundle));
                    Objects.requireNonNull(this.f19059d, "null reference");
                    C4967qa qaVar = this.f19059d;
                    Objects.requireNonNull(qaVar);
                    try {
                        qaVar.f19326a.mo6238i(str, str2, bundle, j);
                        return;
                    } catch (RemoteException e2) {
                        C4866i5 i5Var4 = qaVar.f19327b.f1935a;
                        if (i5Var4 != null) {
                            i5Var4.mo4174d().f19581i.m3908b("Event interceptor threw exception", e2);
                            return;
                        }
                        return;
                    }
                }
                if (this.f18755a.m4169i()) {
                    int i0 = this.f18755a.m4178A().m4003i0(str2);
                    if (i0 != 0) {
                        this.f18755a.mo4174d().f19580h.m3908b("Invalid event name. Event will not be logged (FE)", this.f18755a.f18961m.m3923d(str2));
                        C4943oa A3 = this.f18755a.m4178A();
                        C4836g gVar3 = this.f18755a.f18955g;
                        String r2 = A3.m3991r(str2, 40, true);
                        int i3 = r14;
                        if (str2 != null) {
                            i3 = str2.length();
                        }
                        this.f18755a.m4178A().m4038A(this.f19071p, str3, i0, "_ev", r2, i3);
                        return;
                    }
                    String str4 = "_o";
                    Bundle s0 = this.f18755a.m4178A().m3988s0(str3, str2, bundle, Collections.unmodifiableList(Arrays.asList(str4, "_sn", "_sc", "_si")), z3);
                    Objects.requireNonNull(s0, "null reference");
                    C4866i5 i5Var5 = this.f18755a;
                    C4776b bVar6 = i5Var5.f18954f;
                    if (i5Var5.m4154x().m4358o(r14) != null && "_ae".equals(str2)) {
                        C4942o9 o9Var = this.f18755a.m4152z().f19324e;
                        Objects.requireNonNull((C2384c) o9Var.f19274d.f18755a.f18962n);
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        long j3 = elapsedRealtime - o9Var.f19272b;
                        o9Var.f19272b = elapsedRealtime;
                        if (j3 > 0) {
                            this.f18755a.m4178A().m3984v(s0, j3);
                        }
                    }
                    C3843lb.m5987b();
                    if (this.f18755a.f18955g.m4241v(null, C4924n3.f19167e0)) {
                        if (!"auto".equals(str) && "_ssr".equals(str2)) {
                            C4943oa A4 = this.f18755a.m4178A();
                            String string2 = s0.getString("_ffr");
                            if (C2387f.m8129a(string2)) {
                                string2 = null;
                            } else if (string2 != null) {
                                string2 = string2.trim();
                            }
                            if (!C4943oa.m4013Z(string2, A4.f18755a.m4158t().f19228t.m4055a())) {
                                A4.f18755a.m4158t().f19228t.m4054b(string2);
                            } else {
                                A4.f18755a.mo4174d().f19585m.m3909a("Not logging duplicate session_start_with_rollout event");
                                return;
                            }
                        } else if ("_ae".equals(str2)) {
                            String a = this.f18755a.m4178A().f18755a.m4158t().f19228t.m4055a();
                            if (!TextUtils.isEmpty(a)) {
                                s0.putString("_ffr", a);
                            }
                        }
                    }
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(s0);
                    if (this.f18755a.m4158t().f19223o.m4119a() <= 0 || !this.f18755a.m4158t().m4046t(j) || !this.f18755a.m4158t().f19225q.m4179b()) {
                        arrayList = arrayList2;
                        j2 = 0;
                    } else {
                        this.f18755a.mo4174d().f19586n.m3909a("Current session is expired, remove the session number, ID, and engagement time");
                        Objects.requireNonNull((C2384c) this.f18755a.f18962n);
                        arrayList = arrayList2;
                        j2 = 0;
                        m4113C("auto", "_sid", null, System.currentTimeMillis());
                        Objects.requireNonNull((C2384c) this.f18755a.f18962n);
                        m4113C("auto", "_sno", null, System.currentTimeMillis());
                        Objects.requireNonNull((C2384c) this.f18755a.f18962n);
                        m4113C("auto", "_se", null, System.currentTimeMillis());
                    }
                    if (s0.getLong("extend_session", j2) == 1) {
                        this.f18755a.mo4174d().f19586n.m3909a("EXTEND_SESSION param attached: initiate a new session or extend the current active session");
                        this.f18755a.m4152z().f19323d.m3973b(j, true);
                    }
                    ArrayList arrayList3 = new ArrayList(s0.keySet());
                    Collections.sort(arrayList3);
                    int size = arrayList3.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        String str5 = (String) arrayList3.get(i4);
                        if (str5 != null) {
                            this.f18755a.m4178A();
                            Object obj = s0.get(str5);
                            if (obj instanceof Bundle) {
                                bundleArr = new Bundle[]{(Bundle) obj};
                            } else if (obj instanceof Parcelable[]) {
                                Parcelable[] parcelableArr = (Parcelable[]) obj;
                                bundleArr = (Bundle[]) Arrays.copyOf(parcelableArr, parcelableArr.length, Bundle[].class);
                            } else if (obj instanceof ArrayList) {
                                ArrayList arrayList4 = (ArrayList) obj;
                                bundleArr = (Bundle[]) arrayList4.toArray(new Bundle[arrayList4.size()]);
                            } else {
                                bundleArr = null;
                            }
                            if (bundleArr != null) {
                                s0.putParcelableArray(str5, bundleArr);
                            }
                        }
                    }
                    int i5 = 0;
                    while (i5 < arrayList.size()) {
                        ArrayList arrayList5 = arrayList;
                        Bundle bundle2 = (Bundle) arrayList5.get(i5);
                        String str6 = i5 != 0 ? "_ep" : str2;
                        bundle2.putString(str4, str);
                        if (z2) {
                            bundle2 = this.f18755a.m4178A().m3990r0(bundle2);
                        }
                        Bundle bundle3 = bundle2;
                        str4 = str4;
                        C5016v vVar = new C5016v(str6, new C4992t(bundle3), str, j);
                        C4773a9 y = this.f18755a.m4153y();
                        Objects.requireNonNull(y);
                        y.mo4266h();
                        y.m4334i();
                        y.m4344u();
                        C4996t3 r3 = y.f18755a.m4160r();
                        Objects.requireNonNull(r3);
                        Parcel obtain = Parcel.obtain();
                        C5028w.m3911a(vVar, obtain, 0);
                        byte[] marshall = obtain.marshall();
                        obtain.recycle();
                        if (marshall.length > 131072) {
                            r3.f18755a.mo4174d().f19579g.m3909a("Event is too long for local database. Sending event directly to service");
                            z6 = true;
                            z5 = false;
                        } else {
                            z5 = r3.m3932o(0, marshall);
                            z6 = true;
                        }
                        y.m4345t(new RunnableC4941o8(y, y.m4348q(z6), z5, vVar, str3));
                        if (!z4) {
                            for (AbstractC4867i6 i6Var : this.f19060e) {
                                i6Var.mo3944a(str, str2, new Bundle(bundle3), j);
                            }
                        }
                        i5++;
                        arrayList = arrayList5;
                    }
                    C4866i5 i5Var6 = this.f18755a;
                    C4776b bVar7 = i5Var6.f18954f;
                    if (i5Var6.m4154x().m4358o(false) != null && "_ae".equals(str2)) {
                        C4966q9 z7 = this.f18755a.m4152z();
                        Objects.requireNonNull((C2384c) this.f18755a.f18962n);
                        z7.f19324e.m4039a(true, true, SystemClock.elapsedRealtime());
                        return;
                    }
                    return;
                }
                return;
            }
            this.f18755a.mo4174d().f19585m.m3907c("Dropping non-safelisted event. event name, origin", str2, str);
            return;
        }
        this.f18755a.mo4174d().f19585m.m3909a("Event not sent since app measurement is disabled");
    }

    /* renamed from: s */
    public final void m4098s(long j, boolean z) {
        mo4266h();
        m4334i();
        this.f18755a.mo4174d().f19585m.m3909a("Resetting analytics data (FE)");
        C4966q9 z2 = this.f18755a.m4152z();
        z2.mo4266h();
        C4942o9 o9Var = z2.f19324e;
        o9Var.f19273c.m4043a();
        o9Var.f19271a = 0L;
        o9Var.f19272b = 0L;
        boolean g = this.f18755a.m4171g();
        C4925n4 t = this.f18755a.m4158t();
        t.f19213e.m4118b(j);
        if (!TextUtils.isEmpty(t.f18755a.m4158t().f19228t.m4055a())) {
            t.f19228t.m4054b(null);
        }
        C3978ub.m5657b();
        C4836g gVar = t.f18755a.f18955g;
        C4912m3 m3Var = C4924n3.f19169f0;
        if (gVar.m4241v(null, m3Var)) {
            t.f19223o.m4118b(0L);
        }
        if (!t.f18755a.f18955g.m4238y()) {
            t.m4047s(!g);
        }
        t.f19229u.m4054b(null);
        t.f19230v.m4118b(0L);
        t.f19231w.m4150b(null);
        if (z) {
            C4773a9 y = this.f18755a.m4153y();
            y.mo4266h();
            y.m4334i();
            C4991sa q = y.m4348q(false);
            y.m4344u();
            y.f18755a.m4160r().m3934m();
            y.m4345t(new RunnableC4809d8(y, q));
        }
        C3978ub.m5657b();
        if (this.f18755a.f18955g.m4241v(null, m3Var)) {
            this.f18755a.m4152z().f19323d.m3974a();
        }
        this.f19070o = !g;
    }

    /* renamed from: t */
    public final void m4097t(String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3, String str3) {
        Bundle bundle2 = new Bundle(bundle);
        for (String str4 : bundle2.keySet()) {
            Object obj = bundle2.get(str4);
            if (obj instanceof Bundle) {
                bundle2.putBundle(str4, new Bundle((Bundle) obj));
            } else {
                int i = 0;
                if (obj instanceof Parcelable[]) {
                    Parcelable[] parcelableArr = (Parcelable[]) obj;
                    while (i < parcelableArr.length) {
                        Parcelable parcelable = parcelableArr[i];
                        if (parcelable instanceof Bundle) {
                            parcelableArr[i] = new Bundle((Bundle) parcelable);
                        }
                        i++;
                    }
                } else if (obj instanceof List) {
                    List list = (List) obj;
                    while (i < list.size()) {
                        Object obj2 = list.get(i);
                        if (obj2 instanceof Bundle) {
                            list.set(i, new Bundle((Bundle) obj2));
                        }
                        i++;
                    }
                }
            }
        }
        this.f18755a.mo4177a().m4262r(new RunnableC4975r6(this, str, str2, j, bundle2, z, z2, z3, null));
    }

    /* renamed from: u */
    public final void m4096u(String str, String str2, long j, Object obj) {
        this.f18755a.mo4177a().m4262r(new RunnableC4987s6(this, str, str2, obj, j));
    }

    /* renamed from: v */
    public final void m4095v(Bundle bundle, long j) {
        Objects.requireNonNull(bundle, "null reference");
        Bundle bundle2 = new Bundle(bundle);
        if (!TextUtils.isEmpty(bundle2.getString("app_id"))) {
            this.f18755a.mo4174d().f19581i.m3909a("Package name should be null when calling setConditionalUserProperty");
        }
        bundle2.remove("app_id");
        C5817h0.m2415w0(bundle2, "app_id", String.class, null);
        C5817h0.m2415w0(bundle2, "origin", String.class, null);
        C5817h0.m2415w0(bundle2, "name", String.class, null);
        C5817h0.m2415w0(bundle2, "value", Object.class, null);
        C5817h0.m2415w0(bundle2, "trigger_event_name", String.class, null);
        C5817h0.m2415w0(bundle2, "trigger_timeout", Long.class, 0L);
        C5817h0.m2415w0(bundle2, "timed_out_event_name", String.class, null);
        C5817h0.m2415w0(bundle2, "timed_out_event_params", Bundle.class, null);
        C5817h0.m2415w0(bundle2, "triggered_event_name", String.class, null);
        C5817h0.m2415w0(bundle2, "triggered_event_params", Bundle.class, null);
        C5817h0.m2415w0(bundle2, "time_to_live", Long.class, 0L);
        C5817h0.m2415w0(bundle2, "expired_event_name", String.class, null);
        C5817h0.m2415w0(bundle2, "expired_event_params", Bundle.class, null);
        C5817h0.m2436n(bundle2.getString("name"));
        C5817h0.m2436n(bundle2.getString("origin"));
        Objects.requireNonNull(bundle2.get("value"), "null reference");
        bundle2.putLong("creation_timestamp", j);
        String string = bundle2.getString("name");
        Object obj = bundle2.get("value");
        if (this.f18755a.m4178A().m4000l0(string) != 0) {
            this.f18755a.mo4174d().f19578f.m3908b("Invalid conditional user property name", this.f18755a.f18961m.m3921f(string));
        } else if (this.f18755a.m4178A().m4005h0(string, obj) == 0) {
            Object p = this.f18755a.m4178A().m3995p(string, obj);
            if (p == null) {
                this.f18755a.mo4174d().f19578f.m3907c("Unable to normalize conditional user property value", this.f18755a.f18961m.m3921f(string), obj);
                return;
            }
            C5817h0.m2510I0(bundle2, p);
            long j2 = bundle2.getLong("trigger_timeout");
            if (!TextUtils.isEmpty(bundle2.getString("trigger_event_name"))) {
                C4866i5 i5Var = this.f18755a;
                C4836g gVar = i5Var.f18955g;
                if (j2 > 15552000000L || j2 < 1) {
                    i5Var.mo4174d().f19578f.m3907c("Invalid conditional user property timeout", this.f18755a.f18961m.m3921f(string), Long.valueOf(j2));
                    return;
                }
            }
            long j3 = bundle2.getLong("time_to_live");
            C4866i5 i5Var2 = this.f18755a;
            C4836g gVar2 = i5Var2.f18955g;
            if (j3 > 15552000000L || j3 < 1) {
                i5Var2.mo4174d().f19578f.m3907c("Invalid conditional user property time to live", this.f18755a.f18961m.m3921f(string), Long.valueOf(j3));
            } else {
                i5Var2.mo4177a().m4262r(new RunnableC5011u6(this, bundle2));
            }
        } else {
            this.f18755a.mo4174d().f19578f.m3907c("Invalid conditional user property value", this.f18755a.f18961m.m3921f(string), obj);
        }
    }

    /* renamed from: w */
    public final void m4094w(Bundle bundle, int i, long j) {
        String str;
        m4334i();
        C4860i iVar = C4860i.f18930b;
        EnumC4848h[] values = EnumC4848h.values();
        int i2 = 0;
        while (true) {
            if (i2 >= 2) {
                str = null;
                break;
            }
            EnumC4848h hVar = values[i2];
            if (bundle.containsKey(hVar.zzd) && (str = bundle.getString(hVar.zzd)) != null && C4860i.m4181j(str) == null) {
                break;
            }
            i2++;
        }
        if (str != null) {
            this.f18755a.mo4174d().f19583k.m3908b("Ignoring invalid consent setting", str);
            this.f18755a.mo4174d().f19583k.m3909a("Valid consent values are 'granted', 'denied'");
        }
        m4093x(C4860i.m4190a(bundle), i, j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: x */
    public final void m4093x(C4860i iVar, int i, long j) {
        C4860i iVar2;
        boolean z;
        int i2;
        C4860i iVar3;
        boolean z2;
        EnumC4848h hVar = EnumC4848h.ANALYTICS_STORAGE;
        m4334i();
        if (i != -10 && ((Boolean) iVar.f18931a.get(EnumC4848h.AD_STORAGE)) == null && ((Boolean) iVar.f18931a.get(hVar)) == null) {
            this.f18755a.mo4174d().f19583k.m3909a("Discarding empty consent settings");
            return;
        }
        synchronized (this.f19063h) {
            try {
                iVar2 = this.f19064i;
                z = true;
                i2 = 0;
                if (C4860i.m4185f(i, this.f19065j)) {
                    boolean g = iVar.m4184g(this.f19064i);
                    boolean z3 = iVar.m4186e(hVar) && !this.f19064i.m4186e(hVar);
                    C4860i iVar4 = this.f19064i;
                    EnumMap enumMap = new EnumMap(EnumC4848h.class);
                    EnumC4848h[] values = EnumC4848h.values();
                    while (i2 < 2) {
                        EnumC4848h hVar2 = values[i2];
                        Boolean bool = (Boolean) iVar.f18931a.get(hVar2);
                        if (bool == null) {
                            bool = (Boolean) iVar4.f18931a.get(hVar2);
                        }
                        enumMap.put((EnumMap) hVar2, (EnumC4848h) bool);
                        i2++;
                    }
                    C4860i iVar5 = new C4860i(enumMap);
                    this.f19064i = iVar5;
                    this.f19065j = i;
                    i2 = g;
                    iVar3 = iVar5;
                    z2 = z3;
                } else {
                    iVar3 = iVar;
                    z2 = false;
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z) {
            this.f18755a.mo4174d().f19584l.m3908b("Ignoring lower-priority consent settings, proposed settings", iVar3);
            return;
        }
        long andIncrement = this.f19066k.getAndIncrement();
        if (i2 != 0) {
            this.f19062g.set(null);
            this.f18755a.mo4177a().m4261s(new RunnableC4844g7(this, iVar3, j, i, andIncrement, z2, iVar2));
            return;
        }
        RunnableC4856h7 h7Var = new RunnableC4856h7(this, iVar3, i, andIncrement, z2, iVar2);
        if (i == 30 || i == -10) {
            this.f18755a.mo4177a().m4261s(h7Var);
        } else {
            this.f18755a.mo4177a().m4262r(h7Var);
        }
    }

    /* renamed from: y */
    public final void m4092y(C4967qa qaVar) {
        C4967qa qaVar2;
        mo4266h();
        m4334i();
        if (!(qaVar == null || qaVar == (qaVar2 = this.f19059d))) {
            C5817h0.m2420u(qaVar2 == null, "EventInterceptor already set.");
        }
        this.f19059d = qaVar;
    }

    /* renamed from: z */
    public final void m4091z(C4860i iVar) {
        mo4266h();
        boolean z = (iVar.m4186e(EnumC4848h.ANALYTICS_STORAGE) && iVar.m4186e(EnumC4848h.AD_STORAGE)) || this.f18755a.m4153y().m4350o();
        C4866i5 i5Var = this.f18755a;
        i5Var.mo4177a().mo4266h();
        if (z != i5Var.f18945D) {
            C4866i5 i5Var2 = this.f18755a;
            i5Var2.mo4177a().mo4266h();
            i5Var2.f18945D = z;
            C4925n4 t = this.f18755a.m4158t();
            C4866i5 i5Var3 = t.f18755a;
            t.mo4266h();
            Boolean valueOf = t.m4051o().contains("measurement_enabled_from_api") ? Boolean.valueOf(t.m4051o().getBoolean("measurement_enabled_from_api", true)) : null;
            if (!z || valueOf == null || valueOf.booleanValue()) {
                m4111E(Boolean.valueOf(z), false);
            }
        }
    }
}
