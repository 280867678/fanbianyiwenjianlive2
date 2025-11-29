package com.flurry.sdk;

import android.content.Context;
import android.os.Build;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class db {

    /* renamed from: c  reason: collision with root package name */
    public static List<cz> f1849c;

    /* renamed from: e  reason: collision with root package name */
    public static List<String> f1851e;

    /* renamed from: a  reason: collision with root package name */
    public static List<dc> f1847a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    public static final Map<Class<? extends dc>, cz> f1848b = new LinkedHashMap();

    /* renamed from: d  reason: collision with root package name */
    public static final Map<Class<? extends dc>, dc> f1850d = new LinkedHashMap();

    static {
        ArrayList arrayList = new ArrayList();
        f1851e = arrayList;
        arrayList.add("com.flurry.android.marketing.core.FlurryMarketingCoreModule");
        f1851e.add("com.flurry.android.marketing.FlurryMarketingModule");
        f1851e.add("com.flurry.android.config.killswitch.FlurryKillSwitchModule");
        f1851e.add("com.flurry.android.nativecrash.FlurryNativeCrashModule");
        f1851e.add("com.flurry.android.nativecrash.internal.FlurryNativeCrashModuleStreamingImpl");
        f1851e.add("com.flurry.android.FlurryAdModule");
        f1851e.add("com.flurry.android.ymadlite.YahooAdModule");
    }

    public static void a(Class<? extends dc> cls) {
        cy.a(3, "FlurryModuleManager", "Register Ads ".concat(String.valueOf(cls)));
        if (cls != null) {
            synchronized (f1848b) {
                f1848b.put(cls, new cz(cls));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void b(Context context) {
        cy.a(2, "FlurryModuleManager", "Init Add on modules");
        synchronized (f1850d) {
            for (dc dcVar : f1847a) {
                try {
                    cy.a(2, "FlurryModuleManager", "Module list: ".concat(String.valueOf(dcVar)));
                    if (f1850d.containsKey(dcVar.getClass())) {
                        cy.a(5, "FlurryModuleManager", dcVar.getClass() + " has been initialized");
                    } else {
                        dcVar.init(context);
                        f1850d.put(dcVar.getClass(), dcVar);
                        cy.a(3, "FlurryModuleManager", "Initialized modules: " + dcVar.getClass());
                    }
                } catch (da e2) {
                    cy.b("FlurryModuleManager", e2.getMessage());
                }
            }
        }
    }

    public static synchronized void c() {
        synchronized (db.class) {
            cy.a(3, "FlurryModuleManager", "Destroy Streaming");
            List<dc> d2 = d();
            for (int size = d2.size() - 1; size >= 0; size--) {
                try {
                    f1850d.remove(d2.get(size).getClass()).destroy();
                } catch (Exception e2) {
                    cy.a(5, "FlurryModuleManager", "Error destroying module:", e2);
                }
            }
        }
    }

    public static List<dc> d() {
        ArrayList arrayList;
        cy.a(3, "FlurryModuleManager", "Get Streaming module list");
        synchronized (f1850d) {
            arrayList = new ArrayList(f1850d.values());
        }
        return arrayList;
    }

    public static void a(dc dcVar) {
        cy.a(3, "FlurryModuleManager", "Register Add-On ".concat(String.valueOf(dcVar)));
        if (dcVar != null) {
            boolean z = false;
            Iterator<dc> it = f1847a.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (it.next().getClass().getSimpleName().equals(dcVar.getClass().getSimpleName())) {
                        z = true;
                        break;
                    }
                } else {
                    break;
                }
            }
            if (!z) {
                f1847a.add(dcVar);
                return;
            }
            cy.a(3, "FlurryModuleManager", dcVar + " has been register already as addOn module");
            return;
        }
        cy.a(5, "FlurryModuleManager", "Module is null, cannot register it");
    }

    public static void a(Context context) {
        cy.a(3, "FlurryModuleManager", "Init Ads");
        synchronized (f1848b) {
            f1849c = new ArrayList(f1848b.values());
        }
        for (cz czVar : f1849c) {
            cy.a(5, "FlurryModuleManager", "registration ".concat(String.valueOf(czVar)));
            try {
                if (czVar.f1840a != null && Build.VERSION.SDK_INT >= czVar.f1841b) {
                    dc dcVar = (dc) czVar.f1840a.newInstance();
                    dcVar.init(context);
                    f1850d.put(czVar.f1840a, dcVar);
                }
            } catch (Exception e2) {
                cy.a(5, "FlurryModuleManager", "Flurry Module for class " + czVar.f1840a + " is not available:", e2);
            }
        }
    }

    public static void b() {
        cy.a(3, "FlurryModuleManager", "Unregister Add On");
        synchronized (f1847a) {
            f1847a.clear();
        }
    }

    public static void a() {
        cy.a(3, "FlurryModuleManager", "Unregister Ads");
        synchronized (f1848b) {
            f1848b.clear();
        }
    }

    public static boolean a(String str) {
        return f1851e.contains(str);
    }
}
