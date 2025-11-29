package com.flurry.android;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.SystemClock;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import com.flurry.android.FlurryPerformance;
import com.flurry.android.FlurryPrivacySession;
import com.flurry.sdk.AbstractRunnableC1204eb;
import com.flurry.sdk.C0941a;
import com.flurry.sdk.C1038b;
import com.flurry.sdk.C1063bi;
import com.flurry.sdk.C1150cy;
import com.flurry.sdk.C1154db;
import com.flurry.sdk.C1200dz;
import com.flurry.sdk.C1237fb;
import com.flurry.sdk.C1344hu;
import com.flurry.sdk.C1415n;
import com.flurry.sdk.C1423s;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes.dex */
public final class FlurryAgent {
    public static String VERSION_STRING = "!SDK-VERSION-STRING!:com.flurry.android:analytics:12.11.0";

    /* renamed from: a */
    public static String f2018a;

    /* loaded from: classes.dex */
    public static class Builder {

        /* renamed from: j */
        public Consent f2028j;

        /* renamed from: a */
        public FlurryAgentListener f2019a = null;

        /* renamed from: b */
        public boolean f2020b = false;

        /* renamed from: c */
        public int f2021c = 5;

        /* renamed from: d */
        public long f2022d = 10000;

        /* renamed from: e */
        public boolean f2023e = true;

        /* renamed from: f */
        public boolean f2024f = true;

        /* renamed from: g */
        public boolean f2025g = false;

        /* renamed from: h */
        public int f2026h = FlurryPerformance.NONE;

        /* renamed from: i */
        public List<FlurryModule> f2027i = new ArrayList();

        /* renamed from: k */
        public boolean f2029k = false;

        /* renamed from: l */
        public boolean f2030l = false;

        public void build(@NonNull final Context context, @NonNull String str) {
            final boolean z;
            if (FlurryAgent.m19911b()) {
                if (!TextUtils.isEmpty(str)) {
                    C1038b.m19814a(context);
                    C1063bi.m19795a().f2416b = str;
                    final C0941a a = C0941a.m19910a();
                    final FlurryAgentListener flurryAgentListener = this.f2019a;
                    boolean z2 = this.f2020b;
                    int i = this.f2021c;
                    final long j = this.f2022d;
                    boolean z3 = this.f2023e;
                    final boolean z4 = this.f2024f;
                    final boolean z5 = this.f2025g;
                    final int i2 = this.f2026h;
                    final List<FlurryModule> list = this.f2027i;
                    Consent consent = this.f2028j;
                    boolean z6 = this.f2029k;
                    boolean z7 = this.f2030l;
                    if (C0941a.f2043b.get()) {
                        C1150cy.m19595d("FlurryAgentImpl", "Invalid call to Init. Flurry is already initialized");
                        return;
                    }
                    C1150cy.m19595d("FlurryAgentImpl", "Initializing Flurry SDK");
                    if (C0941a.f2043b.get()) {
                        C1150cy.m19595d("FlurryAgentImpl", "Invalid call to register. Flurry is already initialized");
                    } else {
                        a.f2045a = list;
                    }
                    C1237fb.m19463a();
                    a.runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.a.1
                        @Override // com.flurry.sdk.AbstractRunnableC1204eb
                        /* renamed from: a */
                        public final void mo19295a() throws Exception {
                            C1237fb a2 = C1237fb.m19463a();
                            a2.f2810d.mo19318a();
                            a2.f2808b.f2822a.m19427a();
                            final C1402jv jvVar = a2.f2809c;
                            File[] listFiles = new File(C1242ff.m19446b()).listFiles();
                            if (listFiles != null) {
                                for (int i3 = 0; i3 < listFiles.length; i3++) {
                                    if (listFiles[i3].isFile()) {
                                        C1150cy.m19609a(3, "StreamingFileUtil", "File " + listFiles[i3].getName());
                                    } else if (listFiles[i3].isDirectory()) {
                                        C1150cy.m19609a(3, "StreamingFileUtil", "Directory " + listFiles[i3].getName());
                                    }
                                }
                            }
                            System.out.println();
                            C1150cy.m19609a(2, "VNodeFileProcessor", "Number of files already pending: in startWatching " + listFiles.length);
                            jvVar.m19308a(Arrays.asList(listFiles));
                            jvVar.runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.jv.1
                                @Override // com.flurry.sdk.AbstractRunnableC1204eb
                                /* renamed from: a */
                                public final void mo19295a() throws Exception {
                                    jvVar.f3158a = new FileObserverC1405jw(C1242ff.m19446b(), jvVar);
                                    jvVar.f3158a.startWatching();
                                }
                            });
                            C1221ej.m19483a();
                            C1154db.m19583a(context);
                            C1221ej.m19481a(list);
                            C1221ej.m19482a(context);
                        }
                    });
                    C1344hu a2 = C1344hu.m19350a();
                    C1415n a3 = C1415n.m19299a();
                    if (a3 != null) {
                        z = z6;
                        a3.f3184a.subscribe(a2.f3035h);
                        a3.f3185b.subscribe(a2.f3036i);
                        a3.f3186c.subscribe(a2.f3033f);
                        a3.f3187d.subscribe(a2.f3034g);
                        a3.f3188e.subscribe(a2.f3039l);
                        a3.f3189f.subscribe(a2.f3031d);
                        a3.f3190g.subscribe(a2.f3032e);
                        a3.f3191h.subscribe(a2.f3038k);
                        a3.f3192i.subscribe(a2.f3029b);
                        a3.f3193j.subscribe(a2.f3037j);
                        a3.f3194k.subscribe(a2.f3030c);
                        a3.f3195l.subscribe(a2.f3040m);
                        a3.f3197n.subscribe(a2.f3041n);
                        a3.f3198o.subscribe(a2.f3042o);
                        a3.f3199p.subscribe(a2.f3043p);
                    } else {
                        z = z6;
                    }
                    C1063bi.m19795a().m19793c();
                    C1415n.m19299a().f3189f.f2167b = z3;
                    if (consent != null) {
                        C1415n.m19299a().f3195l.m19291a(consent);
                    }
                    if (z2) {
                        C1150cy.m19604b();
                    } else {
                        C1150cy.m19611a();
                    }
                    C1150cy.m19610a(i);
                    a.runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.a.12
                        @Override // com.flurry.sdk.AbstractRunnableC1204eb
                        /* renamed from: a */
                        public final void mo19295a() {
                            C1415n.m19299a().f3194k.f2351e = j;
                            C1415n.m19299a().f3194k.m19811a(flurryAgentListener);
                        }
                    });
                    a.runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.a.31
                        @Override // com.flurry.sdk.AbstractRunnableC1204eb
                        /* renamed from: a */
                        public final void mo19295a() {
                            int identifier;
                            final C0979ac acVar = C1415n.m19299a().f3191h;
                            String b = C1063bi.m19795a().m19794b();
                            boolean z8 = z4;
                            boolean z9 = z5;
                            acVar.f2168a = b;
                            acVar.f2170d = z8;
                            acVar.f2171e = z9;
                            acVar.runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.ac.3
                                @Override // com.flurry.sdk.AbstractRunnableC1204eb
                                /* renamed from: a */
                                public final void mo19295a() throws Exception {
                                    C0979ac.m19889d(acVar);
                                    C0979ac.m19894a(acVar);
                                }
                            });
                            String property = System.getProperty("os.arch");
                            String str2 = "";
                            if (TextUtils.isEmpty(property)) {
                                property = str2;
                            }
                            HashMap hashMap = new HashMap();
                            hashMap.put("device.model", Build.MODEL);
                            hashMap.put("build.brand", Build.BRAND);
                            hashMap.put("build.id", Build.ID);
                            hashMap.put("version.release", Build.VERSION.RELEASE);
                            hashMap.put("build.device", Build.DEVICE);
                            hashMap.put("build.product", Build.PRODUCT);
                            C1064bj.m19791a();
                            Context a4 = C1038b.m19815a();
                            if (!(a4 == null || (identifier = a4.getResources().getIdentifier("com.flurry.crash.map_id", "string", a4.getPackageName())) == 0)) {
                                str2 = a4.getResources().getString(identifier);
                            }
                            hashMap.put("proguard.build.uuid", str2);
                            hashMap.put("device.arch", property);
                            C1237fb.m19463a().m19462a(new C1363ik(new C1364il(hashMap)));
                            C1353ia.m19347b();
                            C1365im.m19343b();
                            Map<String, List<String>> a5 = new C1100bu().m19747a();
                            if (a5.size() > 0) {
                                C1237fb.m19463a().m19462a(new C1382jc(new C1383jd(a5)));
                            }
                            C1355ic.m19345a(C1415n.m19299a().f3186c.f2267a);
                        }
                    });
                    a.runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.a.23
                        @Override // com.flurry.sdk.AbstractRunnableC1204eb
                        /* renamed from: a */
                        public final void mo19295a() {
                            if (i2 != FlurryPerformance.NONE) {
                                C1175dk.m19546a().m19545a(context, null);
                            }
                            int i3 = i2;
                            int i4 = FlurryPerformance.COLD_START;
                            if ((i3 & i4) == i4) {
                                C1168di a4 = C1168di.m19558a();
                                a4.f2689a = true;
                                if (a4.f2690b) {
                                    a4.m19553b();
                                }
                            }
                            int i5 = i2;
                            int i6 = FlurryPerformance.SCREEN_TIME;
                            if ((i5 & i6) == i6) {
                                C1181dn.m19532a().f2732c = true;
                            }
                        }
                    });
                    a.runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.a.30
                        @Override // com.flurry.sdk.AbstractRunnableC1204eb
                        /* renamed from: a */
                        public final void mo19295a() throws Exception {
                            C1415n.m19299a().f3199p.m19292a(z);
                        }
                    });
                    C0941a.f2043b.set(true);
                    if (z7) {
                        C1150cy.m19595d("FlurryAgentImpl", "Force start session");
                        a.m19909a(context.getApplicationContext());
                        return;
                    }
                    return;
                }
                throw new IllegalArgumentException("API key not specified");
            }
        }

        public Builder withCaptureUncaughtExceptions(boolean z) {
            this.f2023e = z;
            return this;
        }

        public Builder withConsent(@NonNull Consent consent) {
            this.f2028j = consent;
            return this;
        }

        public Builder withContinueSessionMillis(long j) {
            if (j >= 5000) {
                this.f2022d = j;
            }
            return this;
        }

        public Builder withDataSaleOptOut(boolean z) {
            this.f2029k = z;
            return this;
        }

        public Builder withIncludeBackgroundSessionsInMetrics(boolean z) {
            this.f2024f = z;
            return this;
        }

        public Builder withListener(@NonNull FlurryAgentListener flurryAgentListener) {
            this.f2019a = flurryAgentListener;
            return this;
        }

        public Builder withLogEnabled(boolean z) {
            this.f2020b = z;
            return this;
        }

        public Builder withLogLevel(int i) {
            this.f2021c = i;
            return this;
        }

        public Builder withModule(@NonNull FlurryModule flurryModule) throws IllegalArgumentException {
            if (C1154db.m19580a(flurryModule.getClass().getCanonicalName())) {
                this.f2027i.add(flurryModule);
                return this;
            }
            throw new IllegalArgumentException("The Flurry module you have registered is invalid: " + flurryModule.getClass().getCanonicalName());
        }

        public Builder withPerformanceMetrics(int i) {
            this.f2026h = i;
            return this;
        }

        @Deprecated
        public Builder withPulseEnabled(boolean z) {
            return this;
        }

        public Builder withSessionForceStart(boolean z) {
            this.f2030l = z;
            return this;
        }

        public Builder withSslPinningEnabled(boolean z) {
            this.f2025g = z;
            return this;
        }
    }

    public static void addOrigin(@NonNull String str, @NonNull String str2) {
        C0941a.m19910a().m19906a(str, str2, null);
    }

    public static void addSessionProperty(@NonNull final String str, @Nullable final String str2) {
        if (m19911b()) {
            if (TextUtils.isEmpty(str)) {
                C1150cy.m19601b("FlurryAgent", "Session property name was empty");
                return;
            }
            final C0941a a = C0941a.m19910a();
            if (!C0941a.f2043b.get()) {
                C1150cy.m19595d("FlurryAgentImpl", "Invalid call to addSessionProperty. Flurry is not initialized");
            } else {
                a.runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.a.16
                    @Override // com.flurry.sdk.AbstractRunnableC1204eb
                    /* renamed from: a */
                    public final void mo19295a() {
                        C1237fb.m19463a().m19462a(new C1325hc(new C1326hd(str, str2)));
                    }
                });
            }
        }
    }

    /* renamed from: b */
    public static boolean m19911b() {
        if (C1200dz.m19512a(16)) {
            return true;
        }
        C1150cy.m19601b("FlurryAgent", String.format(Locale.getDefault(), "Device SDK Version older than %d", 16));
        return false;
    }

    public static void deleteData() {
        if (m19911b()) {
            final C0941a a = C0941a.m19910a();
            if (!C0941a.f2043b.get()) {
                C1150cy.m19595d("FlurryAgentImpl", "Invalid call to deleteData. Flurry is not initialized");
            } else {
                a.runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.a.27
                    @Override // com.flurry.sdk.AbstractRunnableC1204eb
                    /* renamed from: a */
                    public final void mo19295a() throws Exception {
                        C1415n.m19299a().f3199p.notifyObservers(new C1423s(C1423s.EnumC1424a.f3218c));
                    }
                });
            }
        }
    }

    public static void endTimedEvent(@NonNull final String str) {
        if (m19911b()) {
            final C0941a a = C0941a.m19910a();
            if (!C0941a.f2043b.get()) {
                C1150cy.m19595d("FlurryAgentImpl", "Invalid call to endTimedEvent. Flurry is not initialized");
                return;
            }
            final long currentTimeMillis = System.currentTimeMillis();
            final long elapsedRealtime = SystemClock.elapsedRealtime();
            a.runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.a.6
                @Override // com.flurry.sdk.AbstractRunnableC1204eb
                /* renamed from: a */
                public final void mo19295a() {
                    C1304gm.m19360a(str, (Map<String, String>) Collections.emptyMap(), true, false, currentTimeMillis, elapsedRealtime);
                }
            });
        }
    }

    @NonNull
    public static List<FlurryModule> getAddOnModules() {
        return C0941a.m19910a().f2045a;
    }

    public static int getAgentVersion() {
        C0941a.m19910a();
        return C0941a.m19904b();
    }

    public static synchronized Consent getFlurryConsent() {
        Consent d;
        synchronized (FlurryAgent.class) {
            C0941a.m19910a();
            d = C0941a.m19902d();
        }
        return d;
    }

    public static String getInstantAppName() {
        C0941a.m19910a();
        return C0941a.m19901e();
    }

    public static String getReleaseVersion() {
        C0941a.m19910a();
        return C0941a.m19903c();
    }

    public static String getSessionId() {
        if (!m19911b()) {
            return null;
        }
        C0941a.m19910a();
        return C0941a.m19899g();
    }

    public static boolean isSessionActive() {
        if (!m19911b()) {
            return false;
        }
        C0941a.m19910a();
        return C0941a.m19900f();
    }

    public static void logBreadcrumb(@NonNull final String str) {
        if (m19911b()) {
            if (TextUtils.isEmpty(str)) {
                C1150cy.m19601b("FlurryAgent", "Crash breadcrumb cannot be empty.");
                return;
            }
            final C0941a a = C0941a.m19910a();
            if (!C0941a.f2043b.get()) {
                C1150cy.m19595d("FlurryAgentImpl", "Invalid call to logBreadcrumb. Flurry is not initialized");
            } else {
                a.runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.a.10
                    @Override // com.flurry.sdk.AbstractRunnableC1204eb
                    /* renamed from: a */
                    public final void mo19295a() {
                        C0978ab abVar = C1415n.m19299a().f3189f;
                        C1427v vVar = new C1427v(str, System.currentTimeMillis());
                        C1428w wVar = abVar.f2166a;
                        if (wVar != null) {
                            wVar.m19288a(vVar);
                        }
                    }
                });
            }
        }
    }

    @NonNull
    public static FlurryEventRecordStatus logEvent(@NonNull String str) {
        FlurryEventRecordStatus flurryEventRecordStatus = FlurryEventRecordStatus.kFlurryEventFailed;
        if (!m19911b()) {
            return flurryEventRecordStatus;
        }
        return C0941a.m19910a().m19905a(str, Collections.emptyMap(), false, false, System.currentTimeMillis(), SystemClock.elapsedRealtime());
    }

    public static void logPayment(final int i, final Intent intent, @Nullable Map<String, String> map) {
        if (m19911b()) {
            final C0941a a = C0941a.m19910a();
            final long currentTimeMillis = System.currentTimeMillis();
            final long elapsedRealtime = SystemClock.elapsedRealtime();
            final HashMap hashMap = new HashMap();
            if (map != null) {
                hashMap.putAll(map);
            }
            a.runAsync(new Runnable() { // from class: com.flurry.sdk.a.4
                @Override // java.lang.Runnable
                public final void run() {
                    C1304gm.m19363a(i, intent, hashMap, currentTimeMillis, elapsedRealtime);
                }
            });
        }
    }

    public static void onEndSession(@NonNull Context context) {
        if (m19911b()) {
            final C0941a a = C0941a.m19910a();
            if (context instanceof Activity) {
                C1150cy.m19607a("FlurryAgentImpl", "Activity's session is controlled by Flurry SDK");
            } else if (!C0941a.f2043b.get()) {
                C1150cy.m19595d("FlurryAgentImpl", "Invalid call to onStartSession. Flurry is not initialized");
            } else {
                a.runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.a.3
                    @Override // com.flurry.sdk.AbstractRunnableC1204eb
                    /* renamed from: a */
                    public final void mo19295a() {
                        C1415n.m19299a().f3194k.m19807b(EnumC1049bd.FOREGROUND, false);
                    }
                });
            }
        }
    }

    public static void onError(@NonNull String str, @NonNull String str2, @NonNull String str3) {
        StackTraceElement[] stackTraceElementArr;
        if (m19911b()) {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            if (stackTrace == null || stackTrace.length <= 4) {
                stackTraceElementArr = stackTrace;
            } else {
                StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[stackTrace.length - 4];
                System.arraycopy(stackTrace, 4, stackTraceElementArr2, 0, stackTraceElementArr2.length);
                stackTraceElementArr = stackTraceElementArr2;
            }
            C0941a.m19910a().m19907a(str, str2, str3, null, stackTraceElementArr);
        }
    }

    public static void onStartSession(@NonNull Context context) {
        if (m19911b()) {
            C0941a.m19910a().m19909a(context);
        }
    }

    public static void openPrivacyDashboard(@NonNull final FlurryPrivacySession.Request request) {
        if (m19911b()) {
            final C0941a a = C0941a.m19910a();
            a.runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.a.17
                @Override // com.flurry.sdk.AbstractRunnableC1204eb
                /* renamed from: a */
                public final void mo19295a() throws Exception {
                    C1210eg.m19494a(request);
                }
            });
        }
    }

    public static void setAge(final int i) {
        if (m19911b()) {
            final C0941a a = C0941a.m19910a();
            if (!C0941a.f2043b.get()) {
                C1150cy.m19595d("FlurryAgentImpl", "Invalid call to setAge. Flurry is not initialized");
            } else {
                a.runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.a.11
                    @Override // com.flurry.sdk.AbstractRunnableC1204eb
                    /* renamed from: a */
                    public final void mo19295a() {
                        int i2 = i;
                        if (i2 > 0 && i2 < 110) {
                            long time = new Date(new Date(System.currentTimeMillis() - (i * 31449600000L)).getYear(), 1, 1).getTime();
                            if (time <= 0) {
                                C1150cy.m19595d("BirthdateFrame", "Birth date is invalid, do not send the frame.");
                                return;
                            }
                            C1237fb.m19463a().m19462a(new C1293ge(new C1294gf(Long.valueOf(time))));
                        }
                    }
                });
            }
        }
    }

    public static void setDataSaleOptOut(final boolean z) {
        if (m19911b()) {
            final C0941a a = C0941a.m19910a();
            if (!C0941a.f2043b.get()) {
                C1150cy.m19595d("FlurryAgentImpl", "Invalid call to setDataSaleOptOut. Flurry is not initialized");
            } else {
                a.runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.a.26
                    @Override // com.flurry.sdk.AbstractRunnableC1204eb
                    /* renamed from: a */
                    public final void mo19295a() throws Exception {
                        C1415n.m19299a().f3199p.m19292a(z);
                    }
                });
            }
        }
    }

    public static void setGender(final byte b) {
        if (m19911b()) {
            final C0941a a = C0941a.m19910a();
            if (!C0941a.f2043b.get()) {
                C1150cy.m19595d("FlurryAgentImpl", "Invalid call to setGender. Flurry is not initialized");
                return;
            }
            boolean z = true;
            if (!(b == 0 || b == 1 || b == -1)) {
                z = false;
            }
            if (z) {
                a.runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.a.13
                    @Override // com.flurry.sdk.AbstractRunnableC1204eb
                    /* renamed from: a */
                    public final void mo19295a() {
                        C1237fb.m19463a().m19462a(new C1310gq(new C1311gr(b)));
                    }
                });
            }
        }
    }

    public static void setInstantAppName(@NonNull final String str) {
        final C0941a a = C0941a.m19910a();
        if (!C0941a.f2043b.get()) {
            C1150cy.m19595d("FlurryAgentImpl", "Invalid call to addOrigin. Flurry is not initialized");
        } else {
            a.runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.a.35
                @Override // com.flurry.sdk.AbstractRunnableC1204eb
                /* renamed from: a */
                public final void mo19295a() throws Exception {
                    C1006an anVar = C1415n.m19299a().f3196m;
                    anVar.f2244a = str;
                    anVar.m19859b();
                }
            });
        }
    }

    public static void setReportLocation(final boolean z) {
        if (m19911b()) {
            final C0941a a = C0941a.m19910a();
            if (!C0941a.f2043b.get()) {
                C1150cy.m19595d("FlurryAgentImpl", "Invalid call to setReportLocation. Flurry is not initialized");
            } else {
                a.runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.a.33
                    @Override // com.flurry.sdk.AbstractRunnableC1204eb
                    /* renamed from: a */
                    public final void mo19295a() {
                        C1018at atVar = C1415n.m19299a().f3184a;
                        atVar.f2279a = z;
                        atVar.refresh();
                    }
                });
            }
        }
    }

    public static void setSessionOrigin(@NonNull final String str, @Nullable final String str2) {
        if (m19911b()) {
            if (TextUtils.isEmpty(str)) {
                C1150cy.m19601b("FlurryAgent", "String originName passed to setSessionOrigin was empty.");
                return;
            }
            final C0941a a = C0941a.m19910a();
            if (!C0941a.f2043b.get()) {
                C1150cy.m19595d("FlurryAgentImpl", "Invalid call to setSessionOrigin. Flurry is not initialized");
            } else {
                a.runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.a.15
                    @Override // com.flurry.sdk.AbstractRunnableC1204eb
                    /* renamed from: a */
                    public final void mo19295a() {
                        C1237fb.m19463a().m19462a(new C1323ha(new C1324hb(str, str2)));
                    }
                });
            }
        }
    }

    public static void setUserId(@NonNull final String str) {
        if (m19911b()) {
            final C0941a a = C0941a.m19910a();
            if (!C0941a.f2043b.get()) {
                C1150cy.m19595d("FlurryAgentImpl", "Invalid call to setUserId. Flurry is not initialized");
            } else {
                a.runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.a.14
                    @Override // com.flurry.sdk.AbstractRunnableC1204eb
                    /* renamed from: a */
                    public final void mo19295a() {
                        C0979ac acVar = C1415n.m19299a().f3191h;
                        String str2 = str;
                        acVar.f2169b = str2;
                        C1237fb.m19463a().m19462a(new C1331hi(new C1332hj(str2)));
                    }
                });
            }
        }
    }

    public static void setVersionName(@NonNull final String str) {
        if (m19911b()) {
            final C0941a a = C0941a.m19910a();
            if (!C0941a.f2043b.get()) {
                C1150cy.m19595d("FlurryAgentImpl", "Invalid call to setVersionName. Flurry is not initialized");
            } else {
                a.runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.a.32
                    @Override // com.flurry.sdk.AbstractRunnableC1204eb
                    /* renamed from: a */
                    public final void mo19295a() {
                        C1066bl.m19789a().f2420a = str;
                        C1353ia.m19347b();
                    }
                });
            }
        }
    }

    public static synchronized boolean updateFlurryConsent(@NonNull Consent consent) {
        synchronized (FlurryAgent.class) {
            if (!m19911b()) {
                return false;
            }
            C0941a.m19910a();
            C0941a.m19908a(consent);
            return true;
        }
    }

    public static void addOrigin(@NonNull String str, @NonNull String str2, Map<String, String> map) {
        if (m19911b()) {
            C0941a.m19910a().m19906a(str, str2, map);
        }
    }

    /* loaded from: classes.dex */
    public static class UserProperties {
        public static final String PROPERTY_CURRENCY_PREFERENCE = "Flurry.CurrencyPreference";
        public static final String PROPERTY_PURCHASER = "Flurry.Purchaser";
        public static final String PROPERTY_REGISTERED_USER = "Flurry.RegisteredUser";
        public static final String PROPERTY_SUBSCRIBER = "Flurry.Subscriber";

        public static void add(@NonNull final String str, @NonNull final String str2) {
            if (FlurryAgent.m19911b()) {
                final C0941a a = C0941a.m19910a();
                if (!C0941a.f2043b.get()) {
                    C1150cy.m19595d("FlurryAgentImpl", "Invalid call to UserProperties.add. Flurry is not initialized");
                } else {
                    a.runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.a.20
                        @Override // com.flurry.sdk.AbstractRunnableC1204eb
                        /* renamed from: a */
                        public final void mo19295a() {
                            C1390jk.m19332b(str, str2);
                        }
                    });
                }
            }
        }

        public static void flag(@NonNull final String str) {
            if (FlurryAgent.m19911b()) {
                final C0941a a = C0941a.m19910a();
                if (!C0941a.f2043b.get()) {
                    C1150cy.m19595d("FlurryAgentImpl", "Invalid call to UserProperties.flag. Flurry is not initialized");
                } else {
                    a.runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.a.28
                        @Override // com.flurry.sdk.AbstractRunnableC1204eb
                        /* renamed from: a */
                        public final void mo19295a() {
                            C1390jk.m19333b(str);
                        }
                    });
                }
            }
        }

        public static void remove(@NonNull final String str, @NonNull final String str2) {
            if (FlurryAgent.m19911b()) {
                final C0941a a = C0941a.m19910a();
                if (!C0941a.f2043b.get()) {
                    C1150cy.m19595d("FlurryAgentImpl", "Invalid call to UserProperties.remove. Flurry is not initialized");
                } else {
                    a.runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.a.22
                        @Override // com.flurry.sdk.AbstractRunnableC1204eb
                        /* renamed from: a */
                        public final void mo19295a() {
                            C1390jk.m19330c(str, str2);
                        }
                    });
                }
            }
        }

        public static void set(@NonNull final String str, @Nullable final String str2) {
            if (FlurryAgent.m19911b()) {
                final C0941a a = C0941a.m19910a();
                if (!C0941a.f2043b.get()) {
                    C1150cy.m19595d("FlurryAgentImpl", "Invalid call to UserProperties.set. Flurry is not initialized");
                } else {
                    a.runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.a.18
                        @Override // com.flurry.sdk.AbstractRunnableC1204eb
                        /* renamed from: a */
                        public final void mo19295a() {
                            C1390jk.m19337a(str, str2);
                        }
                    });
                }
            }
        }

        public static void add(@NonNull final String str, @NonNull final List<String> list) {
            if (FlurryAgent.m19911b()) {
                final C0941a a = C0941a.m19910a();
                if (!C0941a.f2043b.get()) {
                    C1150cy.m19595d("FlurryAgentImpl", "Invalid call to UserProperties.add. Flurry is not initialized");
                } else {
                    a.runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.a.21
                        @Override // com.flurry.sdk.AbstractRunnableC1204eb
                        /* renamed from: a */
                        public final void mo19295a() {
                            C1390jk.m19331b(str, list);
                        }
                    });
                }
            }
        }

        public static void remove(@NonNull final String str, @NonNull final List<String> list) {
            if (FlurryAgent.m19911b()) {
                final C0941a a = C0941a.m19910a();
                if (!C0941a.f2043b.get()) {
                    C1150cy.m19595d("FlurryAgentImpl", "Invalid call to UserProperties.remove. Flurry is not initialized");
                } else {
                    a.runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.a.24
                        @Override // com.flurry.sdk.AbstractRunnableC1204eb
                        /* renamed from: a */
                        public final void mo19295a() {
                            C1390jk.m19329c(str, list);
                        }
                    });
                }
            }
        }

        public static void set(@NonNull final String str, @Nullable final List<String> list) {
            if (FlurryAgent.m19911b()) {
                final C0941a a = C0941a.m19910a();
                if (!C0941a.f2043b.get()) {
                    C1150cy.m19595d("FlurryAgentImpl", "Invalid call to UserProperties.set. Flurry is not initialized");
                } else {
                    a.runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.a.19
                        @Override // com.flurry.sdk.AbstractRunnableC1204eb
                        /* renamed from: a */
                        public final void mo19295a() {
                            C1390jk.m19335a(str, list);
                        }
                    });
                }
            }
        }

        public static void remove(@NonNull final String str) {
            if (FlurryAgent.m19911b()) {
                final C0941a a = C0941a.m19910a();
                if (!C0941a.f2043b.get()) {
                    C1150cy.m19595d("FlurryAgentImpl", "Invalid call to UserProperties.remove. Flurry is not initialized");
                } else {
                    a.runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.a.25
                        @Override // com.flurry.sdk.AbstractRunnableC1204eb
                        /* renamed from: a */
                        public final void mo19295a() {
                            C1390jk.m19338a(str);
                        }
                    });
                }
            }
        }
    }

    @NonNull
    public static FlurryEventRecordStatus logEvent(@NonNull String str, @NonNull Map<String, String> map) {
        FlurryEventRecordStatus flurryEventRecordStatus = FlurryEventRecordStatus.kFlurryEventFailed;
        if (!m19911b()) {
            return flurryEventRecordStatus;
        }
        if (str == null) {
            C1150cy.m19601b("FlurryAgent", "String eventId passed to logEvent was null.");
            return flurryEventRecordStatus;
        }
        if (map == null) {
            C1150cy.m19597c("FlurryAgent", "String parameters passed to logEvent was null.");
        }
        return C0941a.m19910a().m19905a(str, map, false, false, System.currentTimeMillis(), SystemClock.elapsedRealtime());
    }

    public static void onError(@NonNull String str, @NonNull String str2, @NonNull String str3, @Nullable Map<String, String> map) {
        StackTraceElement[] stackTraceElementArr;
        if (m19911b()) {
            if (TextUtils.isEmpty(str)) {
                C1150cy.m19601b("FlurryAgent", "String errorId passed to onError was empty.");
            } else if (TextUtils.isEmpty(str2)) {
                C1150cy.m19601b("FlurryAgent", "String message passed to onError was empty.");
            } else if (TextUtils.isEmpty(str3)) {
                C1150cy.m19601b("FlurryAgent", "String errorClass passed to onError was empty.");
            } else {
                StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
                if (stackTrace == null || stackTrace.length <= 4) {
                    stackTraceElementArr = stackTrace;
                } else {
                    StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[stackTrace.length - 4];
                    System.arraycopy(stackTrace, 4, stackTraceElementArr2, 0, stackTraceElementArr2.length);
                    stackTraceElementArr = stackTraceElementArr2;
                }
                C0941a.m19910a().m19907a(str, str2, str3, map, stackTraceElementArr);
            }
        }
    }

    public static void endTimedEvent(@NonNull final String str, @NonNull Map<String, String> map) {
        if (m19911b()) {
            final C0941a a = C0941a.m19910a();
            if (!C0941a.f2043b.get()) {
                C1150cy.m19595d("FlurryAgentImpl", "Invalid call to endTimedEvent. Flurry is not initialized");
                return;
            }
            final long currentTimeMillis = System.currentTimeMillis();
            final long elapsedRealtime = SystemClock.elapsedRealtime();
            final HashMap hashMap = new HashMap();
            if (map != null) {
                hashMap.putAll(map);
            }
            a.runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.a.7
                @Override // com.flurry.sdk.AbstractRunnableC1204eb
                /* renamed from: a */
                public final void mo19295a() {
                    C1304gm.m19360a(str, (Map<String, String>) hashMap, true, false, currentTimeMillis, elapsedRealtime);
                }
            });
        }
    }

    @NonNull
    public static FlurryEventRecordStatus logPayment(@NonNull final String str, @NonNull final String str2, final int i, final double d, @NonNull final String str3, @NonNull final String str4, @Nullable Map<String, String> map) {
        FlurryEventRecordStatus flurryEventRecordStatus = FlurryEventRecordStatus.kFlurryEventFailed;
        if (!m19911b()) {
            return flurryEventRecordStatus;
        }
        final C0941a a = C0941a.m19910a();
        final long currentTimeMillis = System.currentTimeMillis();
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        final HashMap hashMap = new HashMap();
        if (map != null) {
            hashMap.putAll(map);
        }
        a.runAsync(new Runnable() { // from class: com.flurry.sdk.a.5
            @Override // java.lang.Runnable
            public final void run() {
                C1304gm.m19361a(str, str2, i, d, str3, str4, hashMap, currentTimeMillis, elapsedRealtime);
            }
        });
        return FlurryEventRecordStatus.kFlurryEventRecorded;
    }

    @NonNull
    public static FlurryEventRecordStatus logEvent(@NonNull String str, boolean z) {
        FlurryEventRecordStatus flurryEventRecordStatus = FlurryEventRecordStatus.kFlurryEventFailed;
        if (!m19911b()) {
            return flurryEventRecordStatus;
        }
        return C0941a.m19910a().m19905a(str, Collections.emptyMap(), z, true, System.currentTimeMillis(), SystemClock.elapsedRealtime());
    }

    public static void onError(@NonNull String str, @NonNull String str2, @NonNull Throwable th) {
        onError(str, str2, th, (Map<String, String>) null);
    }

    public static void onError(@NonNull final String str, @NonNull final String str2, @NonNull final Throwable th, @Nullable Map<String, String> map) {
        if (m19911b()) {
            final C0941a a = C0941a.m19910a();
            if (!C0941a.f2043b.get()) {
                C1150cy.m19595d("FlurryAgentImpl", "Invalid call to onError. Flurry is not initialized");
                return;
            }
            final long currentTimeMillis = System.currentTimeMillis();
            final HashMap hashMap = new HashMap();
            if (map != null) {
                hashMap.putAll(map);
            }
            a.runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.a.9
                @Override // com.flurry.sdk.AbstractRunnableC1204eb
                /* renamed from: a */
                public final void mo19295a() {
                    C1415n.m19299a().f3189f.m19896a(str, currentTimeMillis, str2, th.getClass().getName(), th, C1429x.m19286a(), hashMap);
                }
            });
        }
    }

    @NonNull
    public static FlurryEventRecordStatus logEvent(@NonNull String str, @NonNull Map<String, String> map, boolean z) {
        FlurryEventRecordStatus flurryEventRecordStatus = FlurryEventRecordStatus.kFlurryEventFailed;
        if (!m19911b()) {
            return flurryEventRecordStatus;
        }
        if (str == null) {
            C1150cy.m19601b("FlurryAgent", "String eventId passed to logEvent was null.");
            return flurryEventRecordStatus;
        }
        if (map == null) {
            C1150cy.m19597c("FlurryAgent", "String parameters passed to logEvent was null.");
        }
        return C0941a.m19910a().m19905a(str, map, z, true, System.currentTimeMillis(), SystemClock.elapsedRealtime());
    }
}
