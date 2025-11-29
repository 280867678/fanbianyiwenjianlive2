package com.flurry.sdk;

import android.content.Context;
import android.os.Build;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.flurry.sdk.db */
/* loaded from: classes.dex */
public final class C1154db {

    /* renamed from: c */
    public static List<C1151cz> f2631c;

    /* renamed from: e */
    public static List<String> f2633e;

    /* renamed from: a */
    public static List<AbstractC1155dc> f2629a = new ArrayList();

    /* renamed from: b */
    public static final Map<Class<? extends AbstractC1155dc>, C1151cz> f2630b = new LinkedHashMap();

    /* renamed from: d */
    public static final Map<Class<? extends AbstractC1155dc>, AbstractC1155dc> f2632d = new LinkedHashMap();

    static {
        ArrayList arrayList = new ArrayList();
        f2633e = arrayList;
        arrayList.add("com.flurry.android.marketing.core.FlurryMarketingCoreModule");
        f2633e.add("com.flurry.android.marketing.FlurryMarketingModule");
        f2633e.add("com.flurry.android.config.killswitch.FlurryKillSwitchModule");
        f2633e.add("com.flurry.android.nativecrash.FlurryNativeCrashModule");
        f2633e.add("com.flurry.android.nativecrash.internal.FlurryNativeCrashModuleStreamingImpl");
        f2633e.add("com.flurry.android.FlurryAdModule");
        f2633e.add("com.flurry.android.ymadlite.YahooAdModule");
    }

    /* renamed from: a */
    public static void m19581a(Class<? extends AbstractC1155dc> cls) {
        C1150cy.m19609a(3, "FlurryModuleManager", "Register Ads ".concat(String.valueOf(cls)));
        if (cls != null) {
            synchronized (f2630b) {
                f2630b.put(cls, new C1151cz(cls));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static void m19578b(Context context) {
        C1150cy.m19609a(2, "FlurryModuleManager", "Init Add on modules");
        synchronized (f2632d) {
            for (AbstractC1155dc dcVar : f2629a) {
                try {
                    C1150cy.m19609a(2, "FlurryModuleManager", "Module list: ".concat(String.valueOf(dcVar)));
                    if (f2632d.containsKey(dcVar.getClass())) {
                        C1150cy.m19609a(5, "FlurryModuleManager", dcVar.getClass() + " has been initialized");
                    } else {
                        dcVar.init(context);
                        f2632d.put(dcVar.getClass(), dcVar);
                        C1150cy.m19609a(3, "FlurryModuleManager", "Initialized modules: " + dcVar.getClass());
                    }
                } catch (C1153da e) {
                    C1150cy.m19601b("FlurryModuleManager", e.getMessage());
                }
            }
        }
    }

    /* renamed from: c */
    public static synchronized void m19577c() {
        synchronized (C1154db.class) {
            C1150cy.m19609a(3, "FlurryModuleManager", "Destroy Streaming");
            List<AbstractC1155dc> d = m19576d();
            for (int size = d.size() - 1; size >= 0; size--) {
                try {
                    f2632d.remove(d.get(size).getClass()).destroy();
                } catch (Exception e) {
                    C1150cy.m19608a(5, "FlurryModuleManager", "Error destroying module:", e);
                }
            }
        }
    }

    /* renamed from: d */
    public static List<AbstractC1155dc> m19576d() {
        ArrayList arrayList;
        C1150cy.m19609a(3, "FlurryModuleManager", "Get Streaming module list");
        synchronized (f2632d) {
            arrayList = new ArrayList(f2632d.values());
        }
        return arrayList;
    }

    /* renamed from: a */
    public static void m19582a(AbstractC1155dc dcVar) {
        C1150cy.m19609a(3, "FlurryModuleManager", "Register Add-On ".concat(String.valueOf(dcVar)));
        if (dcVar != null) {
            boolean z = false;
            Iterator<AbstractC1155dc> it = f2629a.iterator();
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
                f2629a.add(dcVar);
                return;
            }
            C1150cy.m19609a(3, "FlurryModuleManager", dcVar + " has been register already as addOn module");
            return;
        }
        C1150cy.m19609a(5, "FlurryModuleManager", "Module is null, cannot register it");
    }

    /* renamed from: a */
    public static void m19583a(Context context) {
        C1150cy.m19609a(3, "FlurryModuleManager", "Init Ads");
        synchronized (f2630b) {
            f2631c = new ArrayList(f2630b.values());
        }
        for (C1151cz czVar : f2631c) {
            C1150cy.m19609a(5, "FlurryModuleManager", "registration ".concat(String.valueOf(czVar)));
            try {
                if (czVar.f2622a != null && Build.VERSION.SDK_INT >= czVar.f2623b) {
                    AbstractC1155dc dcVar = (AbstractC1155dc) czVar.f2622a.newInstance();
                    dcVar.init(context);
                    f2632d.put(czVar.f2622a, dcVar);
                }
            } catch (Exception e) {
                C1150cy.m19608a(5, "FlurryModuleManager", "Flurry Module for class " + czVar.f2622a + " is not available:", e);
            }
        }
    }

    /* renamed from: b */
    public static void m19579b() {
        C1150cy.m19609a(3, "FlurryModuleManager", "Unregister Add On");
        synchronized (f2629a) {
            f2629a.clear();
        }
    }

    /* renamed from: a */
    public static void m19584a() {
        C1150cy.m19609a(3, "FlurryModuleManager", "Unregister Ads");
        synchronized (f2630b) {
            f2630b.clear();
        }
    }

    /* renamed from: a */
    public static boolean m19580a(String str) {
        return f2633e.contains(str);
    }
}
