package com.google.android.exoplayer2.util;

import android.content.Context;
import android.os.Build;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.util.ua */
/* loaded from: classes6.dex */
public final class C1922ua {
    public static List<C1814ra> OooO0OO;
    public static List<String> OooO0o0;
    public static List<AbstractC1958va> OooO00o = new ArrayList();
    public static final Map<Class<? extends AbstractC1958va>, C1814ra> OooO0O0 = new LinkedHashMap();
    public static final Map<Class<? extends AbstractC1958va>, AbstractC1958va> OooO0Oo = new LinkedHashMap();

    static {
        ArrayList arrayList = new ArrayList();
        OooO0o0 = arrayList;
        arrayList.add("com.flurry.android.marketing.core.FlurryMarketingCoreModule");
        OooO0o0.add("com.flurry.android.marketing.FlurryMarketingModule");
        OooO0o0.add("com.flurry.android.config.killswitch.FlurryKillSwitchModule");
        OooO0o0.add("com.flurry.android.nativecrash.FlurryNativeCrashModule");
        OooO0o0.add("com.flurry.android.nativecrash.internal.FlurryNativeCrashModuleStreamingImpl");
        OooO0o0.add("com.flurry.android.FlurryAdModule");
        OooO0o0.add("com.flurry.android.ymadlite.YahooAdModule");
    }

    public static void OooO00o(Context context) {
        ArrayList<C1814ra> arrayList;
        C1779qa.OooO0OO(3, "FlurryModuleManager", "Init Ads");
        synchronized (OooO0O0) {
            arrayList = new ArrayList(OooO0O0.values());
            OooO0OO = arrayList;
        }
        for (C1814ra raVar : arrayList) {
            C1779qa.OooO0OO(5, "FlurryModuleManager", "registration ".concat(String.valueOf(raVar)));
            try {
                if (raVar.OooO00o != null && Build.VERSION.SDK_INT >= raVar.OooO0O0) {
                    AbstractC1958va newInstance = raVar.OooO00o.newInstance();
                    newInstance.OooO00o(context);
                    OooO0Oo.put(raVar.OooO00o, newInstance);
                }
            } catch (Exception e) {
                C1779qa.OooO0Oo(5, "FlurryModuleManager", "Flurry Module for class " + raVar.OooO00o + " is not available:", e);
            }
        }
    }

    public static void OooO0O0(AbstractC1958va vaVar) {
        C1779qa.OooO0OO(3, "FlurryModuleManager", "Register Add-On ".concat(String.valueOf(vaVar)));
        if (vaVar != null) {
            boolean z = false;
            Iterator<AbstractC1958va> it = OooO00o.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (it.next().getClass().getSimpleName().equals(vaVar.getClass().getSimpleName())) {
                        z = true;
                        break;
                    }
                } else {
                    break;
                }
            }
            if (!z) {
                OooO00o.add(vaVar);
                return;
            }
            C1779qa.OooO0OO(3, "FlurryModuleManager", vaVar + " has been register already as addOn module");
            return;
        }
        C1779qa.OooO0OO(5, "FlurryModuleManager", "Module is null, cannot register it");
    }

    public static void OooO0OO(Class<? extends AbstractC1958va> cls) {
        C1779qa.OooO0OO(3, "FlurryModuleManager", "Register Ads ".concat(String.valueOf(cls)));
        if (cls != null) {
            synchronized (OooO0O0) {
                OooO0O0.put(cls, new C1814ra(cls));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void OooO0Oo(Context context) {
        C1779qa.OooO0OO(2, "FlurryModuleManager", "Init Add on modules");
        synchronized (OooO0Oo) {
            for (AbstractC1958va vaVar : OooO00o) {
                try {
                    C1779qa.OooO0OO(2, "FlurryModuleManager", "Module list: ".concat(String.valueOf(vaVar)));
                    if (OooO0Oo.containsKey(vaVar.getClass())) {
                        C1779qa.OooO0OO(5, "FlurryModuleManager", vaVar.getClass() + " has been initialized");
                    } else {
                        vaVar.OooO00o(context);
                        OooO0Oo.put(vaVar.getClass(), vaVar);
                        C1779qa.OooO0OO(3, "FlurryModuleManager", "Initialized modules: " + vaVar.getClass());
                    }
                } catch (C1850sa e) {
                    C1779qa.OooO("FlurryModuleManager", e.getMessage());
                }
            }
        }
    }
}
