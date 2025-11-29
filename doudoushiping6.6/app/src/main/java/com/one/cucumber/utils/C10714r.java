package com.one.cucumber.utils;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import com.one.cucumber.base.BaseApplication;

/* renamed from: com.one.cucumber.utils.r */
/* loaded from: classes3.dex */
public class C10714r {

    /* renamed from: a */
    public static final int f36380a = 32;

    /* renamed from: b */
    private static final Context f36381b = BaseApplication.application();

    /* renamed from: c */
    private static DisplayMetrics f36382c = f36381b.getResources().getDisplayMetrics();

    /* renamed from: d */
    private static String f36383d;

    /* renamed from: a */
    public static float m36115a() {
        return f36382c.heightPixels;
    }

    /* renamed from: b */
    public static float m36109b() {
        return f36382c.widthPixels;
    }

    /* renamed from: c */
    public static float m36104c() {
        return f36382c.density;
    }

    /* renamed from: a */
    public static float m36114a(float f) {
        return (f * f36382c.density) + 0.5f;
    }

    /* renamed from: b */
    public static float m36108b(float f) {
        return (f / f36382c.density) + 0.5f;
    }

    /* renamed from: a */
    public static int m36113a(int i) {
        return Math.round(i / m36104c());
    }

    /* renamed from: d */
    public static String m36100d() {
        if (TextUtils.isEmpty(f36383d)) {
            f36383d = ((int) m36109b()) + "*" + ((int) m36115a());
        }
        return f36383d;
    }

    /* renamed from: a */
    public static int m36110a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: b */
    public static int m36105b(Context context, float f) {
        return (int) ((f / context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: c */
    public static int m36101c(Context context, float f) {
        return (int) ((f / context.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    /* renamed from: d */
    public static int m36097d(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    /* renamed from: a */
    public static int m36111a(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null) {
            return 0;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        int i3 = displayMetrics.densityDpi;
        float f = displayMetrics.density;
        float f2 = displayMetrics.scaledDensity;
        return i2;
    }

    /* renamed from: a */
    public static int m36112a(Activity activity) {
        return activity.getWindowManager().getDefaultDisplay().getHeight();
    }

    /* renamed from: e */
    private static int m36095e(Activity activity) {
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        try {
            Class.forName("android.view.Display").getMethod("getRealMetrics", DisplayMetrics.class).invoke(defaultDisplay, displayMetrics);
            return displayMetrics.heightPixels;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    /* renamed from: b */
    public static int m36107b(Activity activity) {
        return m36095e(activity) - m36112a(activity);
    }

    /* renamed from: b */
    public static boolean m36106b(Context context) {
        try {
            try {
                try {
                    Class<?> loadClass = context.getClassLoader().loadClass("com.huawei.android.util.HwNotchSizeUtil");
                    return ((Boolean) loadClass.getMethod("hasNotchInScreen", new Class[0]).invoke(loadClass, new Object[0])).booleanValue();
                } catch (Exception unused) {
                    C10624ag.m36653d("test", "hasNotchInScreen Exception");
                    return false;
                }
            } catch (ClassNotFoundException unused2) {
                C10624ag.m36653d("test", "hasNotchInScreen ClassNotFoundException");
                return false;
            } catch (NoSuchMethodException unused3) {
                C10624ag.m36653d("test", "hasNotchInScreen NoSuchMethodException");
                return false;
            }
        } catch (Throwable unused4) {
            return false;
        }
    }

    /* renamed from: c */
    public static int m36102c(Context context) {
        if (m36098d(context)) {
            return 0;
        }
        return m36103c((Activity) context);
    }

    /* renamed from: d */
    public static boolean m36098d(Context context) {
        return Settings.Global.getInt(context.getContentResolver(), m36096e(), 0) != 0;
    }

    /* renamed from: e */
    public static String m36096e() {
        String str = Build.BRAND;
        return (!TextUtils.isEmpty(str) && !str.equalsIgnoreCase("HUAWEI")) ? str.equalsIgnoreCase("XIAOMI") ? "force_fsg_nav_bar" : (!str.equalsIgnoreCase("VIVO") && !str.equalsIgnoreCase("OPPO")) ? "navigationbar_is_min" : "navigation_gesture_on" : "navigationbar_is_min";
    }

    /* renamed from: c */
    public static int m36103c(Activity activity) {
        if (m36099d(activity)) {
            return m36094e((Context) activity);
        }
        return 0;
    }

    /* renamed from: d */
    public static boolean m36099d(Activity activity) {
        int visibility;
        View findViewById = activity.findViewById(16908336);
        return (findViewById == null || (visibility = findViewById.getVisibility()) == 8 || visibility == 4) ? false : true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0052, code lost:
        if (r2.equals("HUAWEI") != false) goto L27;
     */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int m36094e(android.content.Context r12) {
        /*
            android.content.res.Resources r0 = r12.getResources()
            java.lang.String r1 = "navigation_bar_height"
            java.lang.String r2 = "dimen"
            java.lang.String r3 = "android"
            int r0 = r0.getIdentifier(r1, r2, r3)
            r1 = 0
            if (r0 <= 0) goto Lec
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = com.one.cucumber.utils.C10680c.m36287i()
            r2.append(r3)
            java.lang.String r3 = ""
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "jinmu"
            com.one.cucumber.utils.C10624ag.m36660a(r3, r2)
            java.lang.String r2 = android.os.Build.BRAND
            android.content.res.Resources r3 = r12.getResources()
            int r3 = r3.getDimensionPixelSize(r0)
            java.lang.String r4 = "MI"
            boolean r5 = r2.contains(r4)
            if (r5 == 0) goto L3e
            r2 = r4
        L3e:
            r5 = -1
            int r6 = r2.hashCode()
            r7 = 5
            r8 = 4
            r9 = 3
            r10 = 2
            r11 = 1
            switch(r6) {
                case -1706170181: goto L7b;
                case 2460: goto L73;
                case 2432928: goto L69;
                case 2634924: goto L5f;
                case 68924490: goto L55;
                case 2141820391: goto L4c;
                default: goto L4b;
            }
        L4b:
            goto L85
        L4c:
            java.lang.String r4 = "HUAWEI"
            boolean r2 = r2.equals(r4)
            if (r2 == 0) goto L85
            goto L86
        L55:
            java.lang.String r1 = "HONOR"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L85
            r1 = 1
            goto L86
        L5f:
            java.lang.String r1 = "VIVO"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L85
            r1 = 4
            goto L86
        L69:
            java.lang.String r1 = "OPPO"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L85
            r1 = 5
            goto L86
        L73:
            boolean r1 = r2.equals(r4)
            if (r1 == 0) goto L85
            r1 = 2
            goto L86
        L7b:
            java.lang.String r1 = "XIAOMI"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L85
            r1 = 3
            goto L86
        L85:
            r1 = -1
        L86:
            if (r1 == 0) goto Ldc
            if (r1 == r11) goto Lcd
            if (r1 == r10) goto Lc0
            if (r1 == r9) goto Lbe
            r2 = 1104674816(0x41d80000, float:27.0)
            if (r1 == r8) goto La8
            if (r1 == r7) goto L95
            goto Lbe
        L95:
            boolean r1 = m36089j(r12)
            if (r1 == 0) goto Lbe
            android.content.res.Resources r12 = r12.getResources()
            int r12 = r12.getDimensionPixelSize(r0)
            float r0 = m36114a(r2)
            goto Lba
        La8:
            boolean r1 = m36090i(r12)
            if (r1 == 0) goto Lbe
            android.content.res.Resources r12 = r12.getResources()
            int r12 = r12.getDimensionPixelSize(r0)
            float r0 = m36114a(r2)
        Lba:
            int r0 = (int) r0
            int r1 = r12 + r0
            goto Lec
        Lbe:
            r1 = r3
            goto Lec
        Lc0:
            android.content.res.Resources r1 = r12.getResources()
            int r0 = r1.getDimensionPixelSize(r0)
            int r12 = m36092g(r12)
            goto Lea
        Lcd:
            android.content.res.Resources r1 = r12.getResources()
            int r0 = r1.getDimensionPixelSize(r0)
            int[] r12 = m36091h(r12)
            r12 = r12[r11]
            goto Lea
        Ldc:
            android.content.res.Resources r1 = r12.getResources()
            int r0 = r1.getDimensionPixelSize(r0)
            int[] r12 = m36091h(r12)
            r12 = r12[r11]
        Lea:
            int r1 = r0 + r12
        Lec:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.one.cucumber.utils.C10714r.m36094e(android.content.Context):int");
    }

    /* renamed from: f */
    public static boolean m36093f(Context context) {
        try {
            try {
                try {
                    Class<?> loadClass = context.getClassLoader().loadClass("com.huawei.android.util.HwNotchSizeUtil");
                    return ((Boolean) loadClass.getMethod("hasNotchInScreen", new Class[0]).invoke(loadClass, new Object[0])).booleanValue();
                } catch (Exception unused) {
                    C10624ag.m36653d("Notch", "hasNotchAtHuawei Exception");
                    return false;
                }
            } catch (ClassNotFoundException unused2) {
                C10624ag.m36653d("Notch", "hasNotchAtHuawei ClassNotFoundException");
                return false;
            } catch (NoSuchMethodException unused3) {
                C10624ag.m36653d("Notch", "hasNotchAtHuawei NoSuchMethodException");
                return false;
            }
        } catch (Throwable unused4) {
            return false;
        }
    }

    /* renamed from: g */
    public static int m36092g(Context context) {
        int identifier = context.getResources().getIdentifier("notch_height", "dimen", "android");
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    /* renamed from: h */
    public static int[] m36091h(Context context) {
        int[] iArr = {0, 0};
        try {
            try {
                try {
                    Class<?> loadClass = context.getClassLoader().loadClass("com.huawei.android.util.HwNotchSizeUtil");
                    return (int[]) loadClass.getMethod("getNotchSize", new Class[0]).invoke(loadClass, new Object[0]);
                } catch (Exception unused) {
                    C10624ag.m36653d("Notch", "getNotchSizeAtHuawei Exception");
                    return iArr;
                }
            } catch (ClassNotFoundException unused2) {
                C10624ag.m36653d("Notch", "getNotchSizeAtHuawei ClassNotFoundException");
                return iArr;
            } catch (NoSuchMethodException unused3) {
                C10624ag.m36653d("Notch", "getNotchSizeAtHuawei NoSuchMethodException");
                return iArr;
            }
        } catch (Throwable unused4) {
            return iArr;
        }
    }

    /* renamed from: i */
    public static boolean m36090i(Context context) {
        try {
            try {
                try {
                    try {
                        Class<?> loadClass = context.getClassLoader().loadClass("android.util.FtFeature");
                        return ((Boolean) loadClass.getMethod("isFeatureSupport", Integer.TYPE).invoke(loadClass, 32)).booleanValue();
                    } catch (Exception unused) {
                        C10624ag.m36653d("Notch", "hasNotchAtVivo Exception");
                        return false;
                    }
                } catch (NoSuchMethodException unused2) {
                    C10624ag.m36653d("Notch", "hasNotchAtVivo NoSuchMethodException");
                    return false;
                }
            } catch (ClassNotFoundException unused3) {
                C10624ag.m36653d("Notch", "hasNotchAtVivo ClassNotFoundException");
                return false;
            }
        } catch (Throwable unused4) {
            return false;
        }
    }

    /* renamed from: j */
    public static boolean m36089j(Context context) {
        return context.getPackageManager().hasSystemFeature("com.oppo.feature.screen.heteromorphism");
    }
}
