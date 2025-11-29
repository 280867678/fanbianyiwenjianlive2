package com.wuhenzhizao.titlebar.statusbar;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build.VERSION;
import android.view.View;
import android.view.Window;
import androidx.annotation.ColorInt;
import com.eclipsesource.v8.Platform;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupFlag;
import java.util.UUID;

public class StatusBarUtils {
    private static final int SYSTEM_UI_FLAG_OP_STATUS_BAR_TINT = 16;

    public static boolean supportTransparentStatusBar() {
        if (!(OSUtils.isMiui() || OSUtils.isFlyme() || (OSUtils.isOppo() && VERSION.SDK_INT >= 21))) {
            if (VERSION.SDK_INT < 23) {
                return false;
            }
        }
        return true;
    }

    public static void transparentStatusBar(Window window) {
        if (!OSUtils.isMiui()) {
            if (!OSUtils.isFlyme()) {
                if (OSUtils.isOppo() && VERSION.SDK_INT >= 21) {
                    transparentStatusBarAbove21(window);
                    return;
                } else if (VERSION.SDK_INT >= 23) {
                    transparentStatusBarAbove21(window);
                    return;
                } else {
                    return;
                }
            }
        }
        int i = VERSION.SDK_INT;
        if (i >= 21) {
            transparentStatusBarAbove21(window);
        } else if (i >= 19) {
            window.addFlags(BasePopupFlag.AS_HEIGHT_AS_ANCHOR);
        }
    }

    @TargetApi(21)
    private static void transparentStatusBarAbove21(Window window) {
        window.addFlags(Integer.MIN_VALUE);
        window.clearFlags(BasePopupFlag.AS_HEIGHT_AS_ANCHOR);
        window.getDecorView().setSystemUiVisibility(1280);
        window.setStatusBarColor(0);
    }

    public static void setLightMode(Window window) {
        if (OSUtils.isMiui()) {
            setMIUIStatusBarDarkMode(window, false);
        } else if (OSUtils.isFlyme()) {
            setFlymeStatusBarDarkMode(window, false);
        } else if (OSUtils.isOppo()) {
            setOppoStatusBarDarkMode(window, false);
        } else {
            setStatusBarDarkMode(window, false);
        }
    }

    public static void setDarkMode(Window window) {
        if (OSUtils.isMiui()) {
            setMIUIStatusBarDarkMode(window, true);
        } else if (OSUtils.isFlyme()) {
            setFlymeStatusBarDarkMode(window, true);
        } else if (OSUtils.isOppo()) {
            setOppoStatusBarDarkMode(window, true);
        } else {
            setStatusBarDarkMode(window, true);
        }
    }

    private static void setStatusBarDarkMode(Window window, boolean z) {
        if (VERSION.SDK_INT < 23) {
            return;
        }
        if (z) {
            window.getDecorView().setSystemUiVisibility(true);
        } else {
            window.getDecorView().setSystemUiVisibility(true);
        }
    }

    private static void setMIUIStatusBarDarkMode(android.view.Window r8, boolean r9) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = android.os.Build.VERSION.SDK_INT;
        r1 = 23;
        if (r0 >= r1) goto L_0x0043;
    L_0x0006:
        r0 = r8.getClass();
        r1 = "android.view.MiuiWindowManager$LayoutParams";	 Catch:{ Exception -> 0x0043 }
        r1 = java.lang.Class.forName(r1);	 Catch:{ Exception -> 0x0043 }
        r2 = "EXTRA_FLAG_STATUS_BAR_DARK_MODE";	 Catch:{ Exception -> 0x0043 }
        r2 = r1.getField(r2);	 Catch:{ Exception -> 0x0043 }
        r1 = r2.getInt(r1);	 Catch:{ Exception -> 0x0043 }
        r2 = "setExtraFlags";	 Catch:{ Exception -> 0x0043 }
        r3 = 2;	 Catch:{ Exception -> 0x0043 }
        r4 = new java.lang.Class[r3];	 Catch:{ Exception -> 0x0043 }
        r5 = java.lang.Integer.TYPE;	 Catch:{ Exception -> 0x0043 }
        r6 = 0;	 Catch:{ Exception -> 0x0043 }
        r4[r6] = r5;	 Catch:{ Exception -> 0x0043 }
        r5 = java.lang.Integer.TYPE;	 Catch:{ Exception -> 0x0043 }
        r7 = 1;	 Catch:{ Exception -> 0x0043 }
        r4[r7] = r5;	 Catch:{ Exception -> 0x0043 }
        r0 = r0.getMethod(r2, r4);	 Catch:{ Exception -> 0x0043 }
        r2 = new java.lang.Object[r3];	 Catch:{ Exception -> 0x0043 }
        if (r9 == 0) goto L_0x0033;	 Catch:{ Exception -> 0x0043 }
    L_0x0031:
        r3 = r1;	 Catch:{ Exception -> 0x0043 }
        goto L_0x0034;	 Catch:{ Exception -> 0x0043 }
    L_0x0033:
        r3 = 0;	 Catch:{ Exception -> 0x0043 }
    L_0x0034:
        r3 = java.lang.Integer.valueOf(r3);	 Catch:{ Exception -> 0x0043 }
        r2[r6] = r3;	 Catch:{ Exception -> 0x0043 }
        r1 = java.lang.Integer.valueOf(r1);	 Catch:{ Exception -> 0x0043 }
        r2[r7] = r1;	 Catch:{ Exception -> 0x0043 }
        r0.invoke(r8, r2);	 Catch:{ Exception -> 0x0043 }
    L_0x0043:
        setStatusBarDarkMode(r8, r9);
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wuhenzhizao.titlebar.statusbar.StatusBarUtils.setMIUIStatusBarDarkMode(android.view.Window, boolean):void");
    }

    private static void setFlymeStatusBarDarkMode(Window window, boolean z) {
        FlymeStatusBarUtils.setStatusBarDarkIcon(window, z);
    }

    private static void setOppoStatusBarDarkMode(Window window, boolean z) {
        int systemUiVisibility = window.getDecorView().getSystemUiVisibility();
        int i = VERSION.SDK_INT;
        if (i >= 23) {
            systemUiVisibility = z ? systemUiVisibility | 8192 : systemUiVisibility & -8193;
        } else if (i >= 21) {
            systemUiVisibility = z ? systemUiVisibility | 16 : systemUiVisibility & -17;
        }
        window.getDecorView().setSystemUiVisibility(systemUiVisibility);
    }

    public static void setStatusBarColor(Window window, @ColorInt int i, int i2) {
        if (VERSION.SDK_INT >= 21) {
            window.setStatusBarColor(calculateStatusColor(i, i2));
        }
    }

    private static int calculateStatusColor(@ColorInt int i, int i2) {
        if (i2 == 0) {
            return i;
        }
        float f = 1.0f - (((float) i2) / 1132396544);
        int i3 = (i >> 8) & 255;
        i &= 255;
        double d = (double) (((float) ((i >> 16) & 255)) * f);
        Double.isNaN(d);
        i2 = (int) (d + 0.5d);
        double d2 = (double) (((float) i3) * f);
        Double.isNaN(d2);
        i3 = (int) (d2 + 0.5d);
        d = (double) (((float) i) * f);
        Double.isNaN(d);
        return ((int) (d + 0.5d)) | (((i2 << 16) | -16777216) | (i3 << 8));
    }

    public static int getStatusBarHeight(Context context) {
        return context.getResources().getDimensionPixelSize(context.getResources().getIdentifier("status_bar_height", "dimen", Platform.ANDROID));
    }

    public static int getNavigationBarHeight(Context context) {
        return context.getResources().getDimensionPixelSize(context.getResources().getIdentifier("navigation_bar_height", "dimen", Platform.ANDROID));
    }

    public static boolean checkDeviceHasNavigationBar(Context context) {
        context = context.getResources();
        int identifier = context.getIdentifier("config_showNavigationBar", "bool", Platform.ANDROID);
        context = identifier > 0 ? context.getBoolean(identifier) : null;
        try {
            Class cls = Class.forName("android.os.SystemProperties");
            String str = (String) cls.getMethod("get", new Class[]{String.class}).invoke(cls, new Object[]{"qemu.hw.mainkeys"});
            if ("1".equals(str)) {
                return null;
            }
            if ("0".equals(str)) {
                return true;
            }
            return context;
        } catch (Exception e) {
            e.printStackTrace();
            return context;
        }
    }

    public static int generateViewId() {
        if (VERSION.SDK_INT >= 17) {
            return View.generateViewId();
        }
        return UUID.randomUUID().hashCode();
    }
}
