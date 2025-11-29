package com.flurry.sdk;

import android.app.Activity;
import android.content.Context;
import com.flurry.android.Consent;
import com.flurry.android.FlurryEventRecordStatus;
import com.flurry.android.FlurryModule;
import com.flurry.sdk.C1222ex;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.flurry.sdk.a */
/* loaded from: classes.dex */
public final class C0941a extends C1232f {

    /* renamed from: b */
    public static AtomicBoolean f2043b = new AtomicBoolean(false);

    /* renamed from: d */
    public static C0941a f2044d = null;

    /* renamed from: a */
    public List<FlurryModule> f2045a = new ArrayList();

    public C0941a() {
        super("FlurryAgentImpl", C1222ex.m19477a(C1222ex.EnumC1224a.PUBLIC_API));
    }

    /* renamed from: a */
    public static C0941a m19910a() {
        if (f2044d == null) {
            f2044d = new C0941a();
        }
        return f2044d;
    }

    /* renamed from: b */
    public static int m19904b() {
        C1066bl.m19789a();
        return TbsListener.ErrorCode.ERROR_TBSINSTALLER_ISTBSCORELEGAL_02;
    }

    /* renamed from: c */
    public static String m19903c() {
        return C1066bl.m19789a().f2421b;
    }

    /* renamed from: d */
    public static Consent m19902d() {
        if (f2043b.get()) {
            return C1415n.m19299a().f3195l.f3220a;
        }
        C1150cy.m19595d("FlurryAgentImpl", "Invalid call to getFlurryConsent. Flurry is not initialized");
        return null;
    }

    /* renamed from: e */
    public static String m19901e() {
        if (f2043b.get()) {
            return C1415n.m19299a().f3196m.m19864a();
        }
        C1150cy.m19595d("FlurryAgentImpl", "Invalid call to getInstantAppName. Flurry is not initialized");
        return null;
    }

    /* renamed from: f */
    public static boolean m19900f() {
        if (f2043b.get()) {
            return C1415n.m19299a().f3194k.f2350d.get();
        }
        C1150cy.m19595d("FlurryAgentImpl", "Invalid call to isSessionActive. Flurry is not initialized");
        return false;
    }

    /* renamed from: g */
    public static String m19899g() {
        if (f2043b.get()) {
            return C1415n.m19299a().f3194k.m19813a();
        }
        C1150cy.m19595d("FlurryAgentImpl", "Invalid call to getSessionId. Flurry is not initialized");
        return null;
    }

    /* renamed from: h */
    public static void m19898h() {
        if (f2043b.get()) {
            C1154db.m19577c();
            C1221ej.m19480b();
            C1344hu.m19349b();
            C1415n.m19298b();
            C1237fb.m19461b();
            f2043b.set(false);
        }
    }

    /* renamed from: i */
    public static boolean m19897i() {
        return f2043b.get();
    }

    /* renamed from: a */
    public final void m19909a(Context context) {
        if (context instanceof Activity) {
            C1150cy.m19607a("FlurryAgentImpl", "Activity's session is controlled by Flurry SDK");
        } else if (!f2043b.get()) {
            C1150cy.m19595d("FlurryAgentImpl", "Invalid call to onStartSession. Flurry is not initialized");
        } else {
            runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.a.2
                @Override // com.flurry.sdk.AbstractRunnableC1204eb
                /* renamed from: a */
                public final void mo19295a() {
                    C1365im.m19343b();
                    C1415n.m19299a().f3194k.m19808a(EnumC1049bd.FOREGROUND, true);
                }
            });
        }
    }

    /* renamed from: a */
    public final void m19906a(final String str, final String str2, final Map<String, String> map) {
        if (!f2043b.get()) {
            C1150cy.m19595d("FlurryAgentImpl", "Invalid call to addOrigin. Flurry is not initialized");
        } else {
            runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.a.34
                @Override // com.flurry.sdk.AbstractRunnableC1204eb
                /* renamed from: a */
                public final void mo19295a() {
                    C1037az azVar = C1415n.m19299a().f3198o;
                    String str3 = str;
                    String str4 = str2;
                    Map<String, String> map2 = map;
                    if (map2 == null) {
                        map2 = new HashMap<>();
                    }
                    map2.put("fl.origin.attribute.version", str4);
                    azVar.f2340a.put(str3, map2);
                    azVar.notifyObservers(new C1036ay(str3, str4, map2));
                }
            });
        }
    }

    /* renamed from: a */
    public final void m19907a(final String str, final String str2, final String str3, Map<String, String> map, StackTraceElement[] stackTraceElementArr) {
        if (!f2043b.get()) {
            C1150cy.m19595d("FlurryAgentImpl", "Invalid call to onError. Flurry is not initialized");
            return;
        }
        final Throwable th = new Throwable(str2);
        th.setStackTrace(stackTraceElementArr);
        final long currentTimeMillis = System.currentTimeMillis();
        final HashMap hashMap = new HashMap();
        if (map != null) {
            hashMap.putAll(map);
        }
        runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.a.8
            @Override // com.flurry.sdk.AbstractRunnableC1204eb
            /* renamed from: a */
            public final void mo19295a() {
                C1415n.m19299a().f3189f.m19896a(str, currentTimeMillis, str2, str3, th, null, hashMap);
            }
        });
    }

    /* renamed from: a */
    public static void m19908a(Consent consent) {
        if (!f2043b.get()) {
            C1150cy.m19595d("FlurryAgentImpl", "Invalid call to updateFlurryConsent. Flurry is not initialized");
        } else {
            C1415n.m19299a().f3195l.m19291a(consent);
        }
    }

    /* renamed from: a */
    public final FlurryEventRecordStatus m19905a(final String str, Map<String, String> map, final boolean z, final boolean z2, final long j, final long j2) {
        FlurryEventRecordStatus flurryEventRecordStatus;
        if (!f2043b.get()) {
            C1150cy.m19595d("FlurryAgentImpl", "Invalid call to logEvent. Flurry is not initialized");
            return null;
        } else if (C1200dz.m19508a(str).length() == 0) {
            return FlurryEventRecordStatus.kFlurryEventFailed;
        } else {
            final HashMap hashMap = new HashMap();
            if (map != null) {
                hashMap.putAll(map);
            }
            if (hashMap.size() > 10) {
                flurryEventRecordStatus = FlurryEventRecordStatus.kFlurryEventParamsCountExceeded;
            } else {
                flurryEventRecordStatus = FlurryEventRecordStatus.kFlurryEventRecorded;
            }
            runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.a.29
                @Override // com.flurry.sdk.AbstractRunnableC1204eb
                /* renamed from: a */
                public final void mo19295a() {
                    C1304gm.m19360a(str, hashMap, z, z2, j, j2);
                }
            });
            return flurryEventRecordStatus;
        }
    }
}
