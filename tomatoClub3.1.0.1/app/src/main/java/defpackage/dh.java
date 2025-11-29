package defpackage;

import android.annotation.TargetApi;
import android.app.Activity;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: LightStatusBarUtils.java */
/* renamed from: dh  reason: default package */
/* loaded from: classes.dex */
public class dh {
    @TargetApi(11)
    private static void a(Activity activity, boolean z, boolean z2, boolean z3, boolean z4) {
        try {
            if (z3) {
                Window window = activity.getWindow();
                if (Build.VERSION.SDK_INT >= 21) {
                    if (!z || !z2) {
                        if (z || z2) {
                            if (!z && z2) {
                                if (!z4 || Build.VERSION.SDK_INT < 23) {
                                    window.getDecorView().setSystemUiVisibility(1280);
                                } else {
                                    window.getDecorView().setSystemUiVisibility(9472);
                                }
                            }
                        } else if (!z4 || Build.VERSION.SDK_INT < 23) {
                            window.getDecorView().setSystemUiVisibility(1280);
                        } else {
                            window.getDecorView().setSystemUiVisibility(9472);
                        }
                    } else if (!z4 || Build.VERSION.SDK_INT < 23) {
                        window.getDecorView().setSystemUiVisibility(256);
                    } else {
                        window.getDecorView().setSystemUiVisibility(8448);
                    }
                }
            } else {
                View decorView = activity.getWindow().getDecorView();
                if (!z4 || Build.VERSION.SDK_INT < 23) {
                    decorView.setSystemUiVisibility(0);
                } else {
                    decorView.setSystemUiVisibility(8192);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static boolean b(Activity activity, boolean z, boolean z2, boolean z3, boolean z4) {
        if (activity != null) {
            a(activity, z, z2);
            try {
                WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
                Field declaredField = WindowManager.LayoutParams.class.getDeclaredField("MEIZU_FLAG_DARK_STATUS_BAR_ICON");
                Field declaredField2 = WindowManager.LayoutParams.class.getDeclaredField("meizuFlags");
                declaredField.setAccessible(true);
                declaredField2.setAccessible(true);
                int i = declaredField.getInt(null);
                int i2 = declaredField2.getInt(attributes);
                declaredField2.setInt(attributes, z4 ? i | i2 : (~i) & i2);
                activity.getWindow().setAttributes(attributes);
                return true;
            } catch (Exception unused) {
                a(activity, z, z2, z3, z4);
            }
        }
        return false;
    }

    public static void c(Activity activity, boolean z, boolean z2, boolean z3, boolean z4) {
        int a = eh.a();
        if (a != 1) {
            if (a == 2) {
                b(activity, z, z2, z3, z4);
            } else if (a == 3) {
                a(activity, z, z2, z3, z4);
            }
        } else if (eh.b() >= 7) {
            a(activity, z, z2, z3, z4);
        } else {
            d(activity, z, z2, z3, z4);
        }
    }

    private static boolean d(Activity activity, boolean z, boolean z2, boolean z3, boolean z4) {
        a(activity, z, z2);
        Class<?> cls = activity.getWindow().getClass();
        try {
            Class<?> cls2 = Class.forName("android.view.MiuiWindowManager$LayoutParams");
            int i = cls2.getField("EXTRA_FLAG_STATUS_BAR_DARK_MODE").getInt(cls2);
            Method method = cls.getMethod("setExtraFlags", Integer.TYPE, Integer.TYPE);
            Window window = activity.getWindow();
            Object[] objArr = new Object[2];
            objArr[0] = Integer.valueOf(z4 ? i : 0);
            objArr[1] = Integer.valueOf(i);
            method.invoke(window, objArr);
            return true;
        } catch (Exception unused) {
            a(activity, z, z2, z3, z4);
            return false;
        }
    }

    private static void a(Activity activity, boolean z, boolean z2) {
        if (Build.VERSION.SDK_INT < 16) {
            return;
        }
        if (z && z2) {
            activity.getWindow().getDecorView().setSystemUiVisibility(256);
        } else if (!z && !z2) {
            activity.getWindow().getDecorView().setSystemUiVisibility(1280);
        } else if (!z && z2) {
            activity.getWindow().getDecorView().setSystemUiVisibility(1280);
        }
    }
}
