package com.flurry.sdk;

import android.app.ActivityManager;
import android.content.Context;
import android.support.v7.widget.ActivityChooserModel;
import com.flurry.android.FlurryConfig;
import com.flurry.android.FlurryConfigListener;
import com.flurry.android.FlurryPerformance;
import java.util.Locale;

/* loaded from: classes.dex */
public final class dl {

    /* renamed from: c  reason: collision with root package name */
    public static int f1918c = 4;

    /* renamed from: d  reason: collision with root package name */
    public static int f1919d = 8;

    /* renamed from: f  reason: collision with root package name */
    public static int[] f1921f = null;

    /* renamed from: g  reason: collision with root package name */
    public static boolean f1922g = false;

    /* renamed from: h  reason: collision with root package name */
    public static boolean f1923h = false;

    /* renamed from: i  reason: collision with root package name */
    public static int f1924i;
    public static FlurryConfig j;
    public static FlurryConfigListener k;

    /* renamed from: a  reason: collision with root package name */
    public static String f1916a = "resource";

    /* renamed from: b  reason: collision with root package name */
    public static String f1917b = "http";

    /* renamed from: e  reason: collision with root package name */
    public static String[] f1920e = {f1916a, f1917b};

    static {
        int i2 = f1918c;
        int i3 = f1919d;
        f1921f = new int[]{i2, i3};
        f1924i = i2 | i3;
    }

    public static boolean b() {
        a();
        int i2 = f1924i;
        int i3 = f1919d;
        return (i2 & i3) == i3;
    }

    public static boolean c() {
        a();
        int i2 = f1924i;
        int i3 = f1918c;
        return (i2 & i3) == i3;
    }

    public static ActivityManager.MemoryInfo a(Context context) {
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService(ActivityChooserModel.ATTRIBUTE_ACTIVITY)).getMemoryInfo(memoryInfo);
        return memoryInfo;
    }

    public static void a() {
        if (!f1922g) {
            cy.a(3, "PerformanceUtils", "Initialize Flurry Config for Performance metrics flags.");
            f1922g = true;
            j = FlurryConfig.getInstance();
            k = new FlurryConfigListener() { // from class: com.flurry.sdk.dl.1
                public static void a() {
                    String[] split = dl.j.getString(FlurryPerformance.PERFORMANCE_CONFIG_FLAGS, "resource|http").toLowerCase(Locale.ENGLISH).split("\\W+");
                    int unused = dl.f1924i = 0;
                    for (String str : split) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= dl.f1920e.length) {
                                break;
                            } else if (dl.f1920e[i2].equals(str)) {
                                dl.f1924i |= dl.f1921f[i2];
                                break;
                            } else {
                                i2++;
                            }
                        }
                    }
                    cy.a(3, "PerformanceUtils", "Performance metrics flags: " + dl.f1924i);
                }

                @Override // com.flurry.android.FlurryConfigListener
                public final void onActivateComplete(boolean z) {
                    a();
                    if (!z) {
                        boolean unused = dl.f1923h = true;
                    }
                }

                @Override // com.flurry.android.FlurryConfigListener
                public final void onFetchError(boolean z) {
                    a();
                }

                @Override // com.flurry.android.FlurryConfigListener
                public final void onFetchNoChange() {
                    a();
                    boolean unused = dl.f1923h = true;
                }

                @Override // com.flurry.android.FlurryConfigListener
                public final void onFetchSuccess() {
                    dl.j.activateConfig();
                }
            };
            j.registerListener(k);
            j.fetchConfig();
        }
    }
}
