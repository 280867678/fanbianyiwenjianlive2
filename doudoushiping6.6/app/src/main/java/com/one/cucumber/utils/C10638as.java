package com.one.cucumber.utils;

import android.content.Context;
import android.os.Build;
import android.support.p019v4.view.ViewCompat;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import com.youdao.sdk.app.C17324e;

/* renamed from: com.one.cucumber.utils.as */
/* loaded from: classes4.dex */
public class C10638as {
    /* renamed from: a */
    public static int m36537a(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.widthPixels;
    }

    /* renamed from: b */
    public static int m36532b(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    /* renamed from: a */
    public static void m36535a(View view) {
        view.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.one.cucumber.utils.as.1
            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view2, boolean z) {
                if (Build.VERSION.SDK_INT <= 21) {
                    return;
                }
                if (z) {
                    ViewCompat.animate(view2).scaleX(1.05f).scaleY(1.05f).translationZ(1.0f).start();
                } else {
                    ViewCompat.animate(view2).scaleX(1.0f).scaleY(1.0f).translationZ(0.0f).start();
                }
            }
        });
    }

    /* renamed from: b */
    public static void m36531b(View view) {
        ViewCompat.animate(view).scaleX(1.0f).scaleY(1.0f).translationZ(0.0f).start();
    }

    /* renamed from: a */
    public static void m36534a(View view, final float f, final float f2) {
        view.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.one.cucumber.utils.as.2
            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view2, boolean z) {
                if (Build.VERSION.SDK_INT <= 21) {
                    return;
                }
                if (z) {
                    ViewCompat.animate(view2).scaleX(f).scaleY(f2).translationZ(1.0f).start();
                } else {
                    ViewCompat.animate(view2).scaleX(1.0f).scaleY(1.0f).translationZ(0.0f).start();
                }
            }
        });
    }

    /* renamed from: c */
    public static boolean m36530c(Context context) {
        try {
            Class<?> loadClass = context.getClassLoader().loadClass("com.huawei.android.util.HwNotchSizeUtil");
            return ((Boolean) loadClass.getMethod("hasNotchInScreen", new Class[0]).invoke(loadClass, new Object[0])).booleanValue();
        } catch (ClassNotFoundException unused) {
            C10624ag.m36653d("AskSky", "hasNotchInScreen ClassNotFoundException");
            return false;
        } catch (NoSuchMethodException unused2) {
            C10624ag.m36653d("AskSky", "hasNotchInScreen NoSuchMethodException");
            return false;
        } catch (Exception unused3) {
            C10624ag.m36653d("AskSky", "hasNotchInScreen Exception");
            return false;
        }
    }

    @Deprecated
    /* renamed from: d */
    public static boolean m36529d(Context context) {
        String lowerCase = Build.BRAND.toLowerCase();
        C10624ag.m36660a("TCTT", "phoneManufacturer=============" + lowerCase);
        if (C10699g.m36207e()) {
            boolean c = m36530c(context);
            C10624ag.m36660a("TCTT", "haveInScreenHUAWEI=============" + c);
            return c;
        }
        if (C10699g.m36210b()) {
            boolean z = true;
            if (m36533a("ro.miui.notch", 0) != 1) {
                z = false;
            }
            C10624ag.m36660a("TCTT", "haveInScreenMIUI=============" + z);
        } else if (C10699g.m36202j()) {
            boolean hasSystemFeature = context.getPackageManager().hasSystemFeature("com.oppo.feature.screen.heteromorphism");
            C10624ag.m36660a("TCTT", "haveInScreenOPPO=============" + hasSystemFeature);
            return hasSystemFeature;
        } else if (C10699g.m36203i()) {
            boolean h = m36525h(context);
            C10624ag.m36660a("TCTT", "haveInScreenVIVO=============" + h);
            return h;
        }
        return false;
    }

    /* renamed from: e */
    public static float m36528e(Context context) {
        String lowerCase = Build.BRAND.toLowerCase();
        C10624ag.m36660a("TCTT", "phoneManufacturer=============" + lowerCase);
        boolean z = true;
        int i = 0;
        if ("huawei".equals(lowerCase) || "honor".equals(lowerCase)) {
            boolean f = m36527f(context);
            C10624ag.m36660a("TCTT", "haveInScreenHUAWEI=============" + f);
            if (!f) {
                return 0.0f;
            }
            new int[1][0] = 0;
            m36526g(context);
            return 0;
        } else if ("xiaomi".equals(lowerCase)) {
            if (m36533a("ro.miui.notch", 0) != 1) {
                z = false;
            }
            if (!z) {
                return 0.0f;
            }
            int identifier = context.getResources().getIdentifier("notch_height", "dimen", "android");
            if (identifier > 0) {
                i = context.getResources().getDimensionPixelSize(identifier);
            }
            return i;
        } else if (!"vivo".equals(lowerCase)) {
            return (!C17324e.f55076a.equals(lowerCase) || !context.getPackageManager().hasSystemFeature("com.oppo.feature.screen.heteromorphism")) ? 0.0f : 80.0f;
        } else {
            if (m36525h(context)) {
                return m36536a(context, 27.0f);
            }
            return 0.0f;
        }
    }

    /* renamed from: f */
    public static boolean m36527f(Context context) {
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

    /* renamed from: g */
    public static int[] m36526g(Context context) {
        int[] iArr = {0, 0};
        try {
            try {
                try {
                    Class<?> loadClass = context.getClassLoader().loadClass("com.huawei.android.util.HwNotchSizeUtil");
                    return (int[]) loadClass.getMethod("getNotchSize", new Class[0]).invoke(loadClass, new Object[0]);
                } catch (Exception unused) {
                    C10624ag.m36653d("test", "getNotchSize Exception");
                    return iArr;
                }
            } catch (ClassNotFoundException unused2) {
                C10624ag.m36653d("test", "getNotchSize ClassNotFoundException");
                return iArr;
            } catch (NoSuchMethodException unused3) {
                C10624ag.m36653d("test", "getNotchSize NoSuchMethodException");
                return iArr;
            }
        } catch (Throwable unused4) {
            return iArr;
        }
    }

    /* renamed from: a */
    public static int m36533a(String str, int i) {
        try {
            return ((Integer) Class.forName("android.os.SystemProperties").getMethod("getInt", String.class, Integer.TYPE).invoke(null, str, Integer.valueOf(i))).intValue();
        } catch (Exception e) {
            C10624ag.m36653d("MainActivity", "Platform error: " + e.toString());
            return i;
        }
    }

    /* renamed from: h */
    public static boolean m36525h(Context context) {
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

    /* renamed from: a */
    private static int m36536a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
