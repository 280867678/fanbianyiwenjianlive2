package com.flurry.sdk;

import android.app.Activity;
import android.content.Context;
import com.flurry.android.Consent;
import com.flurry.android.FlurryEventRecordStatus;
import com.flurry.android.FlurryModule;
import com.flurry.sdk.ex;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class a extends f {

    /* renamed from: b  reason: collision with root package name */
    public static AtomicBoolean f1287b = new AtomicBoolean(false);

    /* renamed from: d  reason: collision with root package name */
    public static a f1288d = null;

    /* renamed from: a  reason: collision with root package name */
    public List<FlurryModule> f1289a = new ArrayList();

    public a() {
        super("FlurryAgentImpl", ex.a(ex.a.PUBLIC_API));
    }

    public static a a() {
        if (f1288d == null) {
            f1288d = new a();
        }
        return f1288d;
    }

    public static int b() {
        bl.a();
        return TbsListener.ErrorCode.ERROR_TBSINSTALLER_ISTBSCORELEGAL_02;
    }

    public static String c() {
        return bl.a().f1649b;
    }

    public static Consent d() {
        if (f1287b.get()) {
            return n.a().l.f2352a;
        }
        cy.d("FlurryAgentImpl", "Invalid call to getFlurryConsent. Flurry is not initialized");
        return null;
    }

    public static String e() {
        if (f1287b.get()) {
            return n.a().m.a();
        }
        cy.d("FlurryAgentImpl", "Invalid call to getInstantAppName. Flurry is not initialized");
        return null;
    }

    public static boolean f() {
        if (f1287b.get()) {
            return n.a().k.f1582d.get();
        }
        cy.d("FlurryAgentImpl", "Invalid call to isSessionActive. Flurry is not initialized");
        return false;
    }

    public static String g() {
        if (f1287b.get()) {
            return n.a().k.a();
        }
        cy.d("FlurryAgentImpl", "Invalid call to getSessionId. Flurry is not initialized");
        return null;
    }

    public static void h() {
        if (f1287b.get()) {
            db.c();
            ej.b();
            hu.b();
            n.b();
            fb.b();
            f1287b.set(false);
        }
    }

    public static boolean i() {
        return f1287b.get();
    }

    public final void a(Context context) {
        if (context instanceof Activity) {
            cy.a("FlurryAgentImpl", "Activity's session is controlled by Flurry SDK");
        } else if (!f1287b.get()) {
            cy.d("FlurryAgentImpl", "Invalid call to onStartSession. Flurry is not initialized");
        } else {
            runAsync(new eb() { // from class: com.flurry.sdk.a.2
                @Override // com.flurry.sdk.eb
                public final void a() {
                    im.b();
                    n.a().k.a(bd.FOREGROUND, true);
                }
            });
        }
    }

    public final void a(final String str, final String str2, final Map<String, String> map) {
        if (!f1287b.get()) {
            cy.d("FlurryAgentImpl", "Invalid call to addOrigin. Flurry is not initialized");
        } else {
            runAsync(new eb() { // from class: com.flurry.sdk.a.34
                @Override // com.flurry.sdk.eb
                public final void a() {
                    az azVar = n.a().o;
                    String str3 = str;
                    String str4 = str2;
                    Map<String, String> map2 = map;
                    if (map2 == null) {
                        map2 = new HashMap<>();
                    }
                    map2.put("fl.origin.attribute.version", str4);
                    azVar.f1572a.put(str3, map2);
                    azVar.notifyObservers(new ay(str3, str4, map2));
                }
            });
        }
    }

    public final void a(final String str, final String str2, final String str3, Map<String, String> map, StackTraceElement[] stackTraceElementArr) {
        if (!f1287b.get()) {
            cy.d("FlurryAgentImpl", "Invalid call to onError. Flurry is not initialized");
            return;
        }
        final Throwable th = new Throwable(str2);
        th.setStackTrace(stackTraceElementArr);
        final long currentTimeMillis = System.currentTimeMillis();
        final HashMap hashMap = new HashMap();
        if (map != null) {
            hashMap.putAll(map);
        }
        runAsync(new eb() { // from class: com.flurry.sdk.a.8
            @Override // com.flurry.sdk.eb
            public final void a() {
                n.a().f2328f.a(str, currentTimeMillis, str2, str3, th, null, hashMap);
            }
        });
    }

    public static void a(Consent consent) {
        if (!f1287b.get()) {
            cy.d("FlurryAgentImpl", "Invalid call to updateFlurryConsent. Flurry is not initialized");
        } else {
            n.a().l.a(consent);
        }
    }

    public final FlurryEventRecordStatus a(final String str, Map<String, String> map, final boolean z, final boolean z2, final long j, final long j2) {
        FlurryEventRecordStatus flurryEventRecordStatus;
        if (!f1287b.get()) {
            cy.d("FlurryAgentImpl", "Invalid call to logEvent. Flurry is not initialized");
            return null;
        } else if (dz.a(str).length() == 0) {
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
            runAsync(new eb() { // from class: com.flurry.sdk.a.29
                @Override // com.flurry.sdk.eb
                public final void a() {
                    gm.a(str, hashMap, z, z2, j, j2);
                }
            });
            return flurryEventRecordStatus;
        }
    }
}
