package com.flurry.sdk;

import android.app.ActivityManager;
import android.content.Context;
import android.support.p004v7.widget.ActivityChooserModel;
import com.flurry.android.FlurryConfig;
import com.flurry.android.FlurryConfigListener;
import com.flurry.android.FlurryPerformance;
import java.util.Locale;

/* renamed from: com.flurry.sdk.dl */
/* loaded from: classes.dex */
public final class C1178dl {

    /* renamed from: c */
    public static int f2717c = 4;

    /* renamed from: d */
    public static int f2718d = 8;

    /* renamed from: f */
    public static int[] f2720f = null;

    /* renamed from: g */
    public static boolean f2721g = false;

    /* renamed from: h */
    public static boolean f2722h = false;

    /* renamed from: i */
    public static int f2723i;

    /* renamed from: j */
    public static FlurryConfig f2724j;

    /* renamed from: k */
    public static FlurryConfigListener f2725k;

    /* renamed from: a */
    public static String f2715a = "resource";

    /* renamed from: b */
    public static String f2716b = "http";

    /* renamed from: e */
    public static String[] f2719e = {f2715a, f2716b};

    static {
        int i = f2717c;
        int i2 = f2718d;
        f2720f = new int[]{i, i2};
        f2723i = i | i2;
    }

    /* renamed from: b */
    public static boolean m19540b() {
        m19543a();
        int i = f2723i;
        int i2 = f2718d;
        return (i & i2) == i2;
    }

    /* renamed from: c */
    public static boolean m19539c() {
        m19543a();
        int i = f2723i;
        int i2 = f2717c;
        return (i & i2) == i2;
    }

    /* renamed from: a */
    public static ActivityManager.MemoryInfo m19541a(Context context) {
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService(ActivityChooserModel.ATTRIBUTE_ACTIVITY)).getMemoryInfo(memoryInfo);
        return memoryInfo;
    }

    /* renamed from: a */
    public static void m19543a() {
        if (!f2721g) {
            C1150cy.m19609a(3, "PerformanceUtils", "Initialize Flurry Config for Performance metrics flags.");
            f2721g = true;
            f2724j = FlurryConfig.getInstance();
            f2725k = new FlurryConfigListener() { // from class: com.flurry.sdk.dl.1
                /* renamed from: a */
                public static void m19533a() {
                    String[] split = C1178dl.f2724j.getString(FlurryPerformance.PERFORMANCE_CONFIG_FLAGS, "resource|http").toLowerCase(Locale.ENGLISH).split("\\W+");
                    int unused = C1178dl.f2723i = 0;
                    for (String str : split) {
                        int i = 0;
                        while (true) {
                            if (i >= C1178dl.f2719e.length) {
                                break;
                            } else if (C1178dl.f2719e[i].equals(str)) {
                                C1178dl.f2723i |= C1178dl.f2720f[i];
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                    C1150cy.m19609a(3, "PerformanceUtils", "Performance metrics flags: " + C1178dl.f2723i);
                }

                @Override // com.flurry.android.FlurryConfigListener
                public final void onActivateComplete(boolean z) {
                    m19533a();
                    if (!z) {
                        boolean unused = C1178dl.f2722h = true;
                    }
                }

                @Override // com.flurry.android.FlurryConfigListener
                public final void onFetchError(boolean z) {
                    m19533a();
                }

                @Override // com.flurry.android.FlurryConfigListener
                public final void onFetchNoChange() {
                    m19533a();
                    boolean unused = C1178dl.f2722h = true;
                }

                @Override // com.flurry.android.FlurryConfigListener
                public final void onFetchSuccess() {
                    C1178dl.f2724j.activateConfig();
                }
            };
            f2724j.registerListener(f2725k);
            f2724j.fetchConfig();
        }
    }
}
