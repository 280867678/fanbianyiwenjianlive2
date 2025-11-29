package tencent.p740x3;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: tencent.x3.n1 */
/* loaded from: classes.dex */
public final class C6505n1 {

    /* renamed from: c */
    public static List<C6492m1> f24437c;

    /* renamed from: e */
    public static List<String> f24439e;

    /* renamed from: a */
    public static List<AbstractC6525o1> f24435a = new ArrayList();

    /* renamed from: b */
    public static final Map<Class<? extends AbstractC6525o1>, C6492m1> f24436b = new LinkedHashMap();

    /* renamed from: d */
    public static final Map<Class<? extends AbstractC6525o1>, AbstractC6525o1> f24438d = new LinkedHashMap();

    static {
        ArrayList arrayList = new ArrayList();
        f24439e = arrayList;
        arrayList.add("com.flurry.android.marketing.core.FlurryMarketingCoreModule");
        f24439e.add("com.flurry.android.marketing.FlurryMarketingModule");
        f24439e.add("com.flurry.android.config.killswitch.FlurryKillSwitchModule");
        f24439e.add("com.flurry.android.nativecrash.FlurryNativeCrashModule");
        f24439e.add("com.flurry.android.nativecrash.internal.FlurryNativeCrashModuleStreamingImpl");
        f24439e.add("com.flurry.android.FlurryAdModule");
        f24439e.add("com.flurry.android.ymadlite.YahooAdModule");
    }

    /* renamed from: a */
    public static void m1568a(AbstractC6525o1 o1Var) {
        "Register Add-On ".concat(String.valueOf(o1Var));
        if (o1Var != null) {
            boolean z = false;
            Iterator<AbstractC6525o1> it = f24435a.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (it.next().getClass().getSimpleName().equals(o1Var.getClass().getSimpleName())) {
                        z = true;
                        break;
                    }
                } else {
                    break;
                }
            }
            if (!z) {
                f24435a.add(o1Var);
                return;
            }
            String str = o1Var + " has been register already as addOn module";
        }
    }

    /* renamed from: b */
    public static void m1567b(Class<? extends AbstractC6525o1> cls) {
        "Register Ads ".concat(String.valueOf(cls));
        Map<Class<? extends AbstractC6525o1>, C6492m1> map = f24436b;
        synchronized (map) {
            map.put(cls, new C6492m1(cls));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static void m1566c(Context context) {
        synchronized (f24438d) {
            for (AbstractC6525o1 o1Var : f24435a) {
                "Module list: ".concat(String.valueOf(o1Var));
                Map<Class<? extends AbstractC6525o1>, AbstractC6525o1> map = f24438d;
                if (map.containsKey(o1Var.getClass())) {
                    String str = o1Var.getClass() + " has been initialized";
                } else {
                    o1Var.m1547a(context);
                    map.put(o1Var.getClass(), o1Var);
                    String str2 = "Initialized modules: " + o1Var.getClass();
                }
            }
        }
    }
}
