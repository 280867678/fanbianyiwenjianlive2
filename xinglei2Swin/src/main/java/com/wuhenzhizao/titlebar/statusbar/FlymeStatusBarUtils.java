package com.wuhenzhizao.titlebar.statusbar;

import android.app.Activity;
import android.os.Build.VERSION;
import android.view.View;
import android.view.Window;
import androidx.core.view.MotionEventCompat;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class FlymeStatusBarUtils {
    private static int SYSTEM_UI_FLAG_LIGHT_STATUS_BAR;
    private static Method mSetStatusBarColorIcon;
    private static Method mSetStatusBarDarkIcon;
    private static Field mStatusBarColorFiled;

    public static int toGrey(int i) {
        return (((((i & 16711680) >> 16) * 38) + (((MotionEventCompat.ACTION_POINTER_INDEX_MASK & i) >> 8) * 75)) + ((i & 255) * 15)) >> 7;
    }

    static {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = "setStatusBarDarkIcon";
        r1 = 0;
        r2 = 1;
        r3 = android.app.Activity.class;	 Catch:{ NoSuchMethodException -> 0x0012 }
        r4 = new java.lang.Class[r2];	 Catch:{ NoSuchMethodException -> 0x0012 }
        r5 = java.lang.Integer.TYPE;	 Catch:{ NoSuchMethodException -> 0x0012 }
        r4[r1] = r5;	 Catch:{ NoSuchMethodException -> 0x0012 }
        r3 = r3.getMethod(r0, r4);	 Catch:{ NoSuchMethodException -> 0x0012 }
        mSetStatusBarColorIcon = r3;	 Catch:{ NoSuchMethodException -> 0x0012 }
    L_0x0012:
        r3 = android.app.Activity.class;	 Catch:{ NoSuchMethodException -> 0x0020 }
        r2 = new java.lang.Class[r2];	 Catch:{ NoSuchMethodException -> 0x0020 }
        r4 = java.lang.Boolean.TYPE;	 Catch:{ NoSuchMethodException -> 0x0020 }
        r2[r1] = r4;	 Catch:{ NoSuchMethodException -> 0x0020 }
        r0 = r3.getMethod(r0, r2);	 Catch:{ NoSuchMethodException -> 0x0020 }
        mSetStatusBarDarkIcon = r0;	 Catch:{ NoSuchMethodException -> 0x0020 }
    L_0x0020:
        r0 = android.view.WindowManager.LayoutParams.class;	 Catch:{ NoSuchFieldException -> 0x002a }
        r1 = "statusBarColor";	 Catch:{ NoSuchFieldException -> 0x002a }
        r0 = r0.getField(r1);	 Catch:{ NoSuchFieldException -> 0x002a }
        mStatusBarColorFiled = r0;	 Catch:{ NoSuchFieldException -> 0x002a }
    L_0x002a:
        r0 = android.view.View.class;	 Catch:{ NoSuchFieldException -> 0x0039, NoSuchFieldException -> 0x0039 }
        r1 = "SYSTEM_UI_FLAG_LIGHT_STATUS_BAR";	 Catch:{ NoSuchFieldException -> 0x0039, NoSuchFieldException -> 0x0039 }
        r0 = r0.getField(r1);	 Catch:{ NoSuchFieldException -> 0x0039, NoSuchFieldException -> 0x0039 }
        r1 = 0;	 Catch:{ NoSuchFieldException -> 0x0039, NoSuchFieldException -> 0x0039 }
        r0 = r0.getInt(r1);	 Catch:{ NoSuchFieldException -> 0x0039, NoSuchFieldException -> 0x0039 }
        SYSTEM_UI_FLAG_LIGHT_STATUS_BAR = r0;	 Catch:{ NoSuchFieldException -> 0x0039, NoSuchFieldException -> 0x0039 }
    L_0x0039:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wuhenzhizao.titlebar.statusbar.FlymeStatusBarUtils.<clinit>():void");
    }

    public static boolean isBlackColor(int i, int i2) {
        return toGrey(i) < i2;
    }

    public static void setStatusBarDarkIcon(android.app.Activity r3, int r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = mSetStatusBarColorIcon;
        if (r0 == 0) goto L_0x0012;
    L_0x0004:
        r1 = 1;
        r1 = new java.lang.Object[r1];	 Catch:{ IllegalAccessException -> 0x002a, IllegalAccessException -> 0x002a }
        r2 = 0;	 Catch:{ IllegalAccessException -> 0x002a, IllegalAccessException -> 0x002a }
        r4 = java.lang.Integer.valueOf(r4);	 Catch:{ IllegalAccessException -> 0x002a, IllegalAccessException -> 0x002a }
        r1[r2] = r4;	 Catch:{ IllegalAccessException -> 0x002a, IllegalAccessException -> 0x002a }
        r0.invoke(r3, r1);	 Catch:{ IllegalAccessException -> 0x002a, IllegalAccessException -> 0x002a }
        goto L_0x002a;
    L_0x0012:
        r0 = 50;
        r0 = isBlackColor(r4, r0);
        r1 = mStatusBarColorFiled;
        if (r1 == 0) goto L_0x0027;
    L_0x001c:
        setStatusBarDarkIcon(r3, r0, r0);
        r3 = r3.getWindow();
        setStatusBarDarkIcon(r3, r4);
        goto L_0x002a;
    L_0x0027:
        setStatusBarDarkIcon(r3, r0);
    L_0x002a:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wuhenzhizao.titlebar.statusbar.FlymeStatusBarUtils.setStatusBarDarkIcon(android.app.Activity, int):void");
    }

    public static void setStatusBarDarkIcon(android.view.Window r1, int r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        setStatusBarColor(r1, r2);	 Catch:{ Exception -> 0x0011 }
        r2 = android.os.Build.VERSION.SDK_INT;	 Catch:{ Exception -> 0x0011 }
        r0 = 22;	 Catch:{ Exception -> 0x0011 }
        if (r2 <= r0) goto L_0x0011;	 Catch:{ Exception -> 0x0011 }
    L_0x0009:
        r1 = r1.getDecorView();	 Catch:{ Exception -> 0x0011 }
        r2 = 1;	 Catch:{ Exception -> 0x0011 }
        setStatusBarDarkIcon(r1, r2);	 Catch:{ Exception -> 0x0011 }
    L_0x0011:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wuhenzhizao.titlebar.statusbar.FlymeStatusBarUtils.setStatusBarDarkIcon(android.view.Window, int):void");
    }

    public static void setStatusBarDarkIcon(Activity activity, boolean z) {
        setStatusBarDarkIcon(activity, z, true);
    }

    private static boolean changeMeizuFlag(android.view.WindowManager.LayoutParams r3, java.lang.String r4, boolean r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = r3.getClass();	 Catch:{ NoSuchFieldException -> 0x002e, NoSuchFieldException -> 0x002e, NoSuchFieldException -> 0x002e, NoSuchFieldException -> 0x002e }
        r4 = r0.getDeclaredField(r4);	 Catch:{ NoSuchFieldException -> 0x002e, NoSuchFieldException -> 0x002e, NoSuchFieldException -> 0x002e, NoSuchFieldException -> 0x002e }
        r0 = 1;	 Catch:{ NoSuchFieldException -> 0x002e, NoSuchFieldException -> 0x002e, NoSuchFieldException -> 0x002e, NoSuchFieldException -> 0x002e }
        r4.setAccessible(r0);	 Catch:{ NoSuchFieldException -> 0x002e, NoSuchFieldException -> 0x002e, NoSuchFieldException -> 0x002e, NoSuchFieldException -> 0x002e }
        r4 = r4.getInt(r3);	 Catch:{ NoSuchFieldException -> 0x002e, NoSuchFieldException -> 0x002e, NoSuchFieldException -> 0x002e, NoSuchFieldException -> 0x002e }
        r1 = r3.getClass();	 Catch:{ NoSuchFieldException -> 0x002e, NoSuchFieldException -> 0x002e, NoSuchFieldException -> 0x002e, NoSuchFieldException -> 0x002e }
        r2 = "meizuFlags";	 Catch:{ NoSuchFieldException -> 0x002e, NoSuchFieldException -> 0x002e, NoSuchFieldException -> 0x002e, NoSuchFieldException -> 0x002e }
        r1 = r1.getDeclaredField(r2);	 Catch:{ NoSuchFieldException -> 0x002e, NoSuchFieldException -> 0x002e, NoSuchFieldException -> 0x002e, NoSuchFieldException -> 0x002e }
        r1.setAccessible(r0);	 Catch:{ NoSuchFieldException -> 0x002e, NoSuchFieldException -> 0x002e, NoSuchFieldException -> 0x002e, NoSuchFieldException -> 0x002e }
        r2 = r1.getInt(r3);	 Catch:{ NoSuchFieldException -> 0x002e, NoSuchFieldException -> 0x002e, NoSuchFieldException -> 0x002e, NoSuchFieldException -> 0x002e }
        if (r5 == 0) goto L_0x0025;	 Catch:{ NoSuchFieldException -> 0x002e, NoSuchFieldException -> 0x002e, NoSuchFieldException -> 0x002e, NoSuchFieldException -> 0x002e }
    L_0x0023:
        r4 = r4 | r2;	 Catch:{ NoSuchFieldException -> 0x002e, NoSuchFieldException -> 0x002e, NoSuchFieldException -> 0x002e, NoSuchFieldException -> 0x002e }
        goto L_0x0028;	 Catch:{ NoSuchFieldException -> 0x002e, NoSuchFieldException -> 0x002e, NoSuchFieldException -> 0x002e, NoSuchFieldException -> 0x002e }
    L_0x0025:
        r4 = r4 ^ -1;	 Catch:{ NoSuchFieldException -> 0x002e, NoSuchFieldException -> 0x002e, NoSuchFieldException -> 0x002e, NoSuchFieldException -> 0x002e }
        r4 = r4 & r2;	 Catch:{ NoSuchFieldException -> 0x002e, NoSuchFieldException -> 0x002e, NoSuchFieldException -> 0x002e, NoSuchFieldException -> 0x002e }
    L_0x0028:
        if (r2 == r4) goto L_0x002e;	 Catch:{ NoSuchFieldException -> 0x002e, NoSuchFieldException -> 0x002e, NoSuchFieldException -> 0x002e, NoSuchFieldException -> 0x002e }
    L_0x002a:
        r1.setInt(r3, r4);	 Catch:{ NoSuchFieldException -> 0x002e, NoSuchFieldException -> 0x002e, NoSuchFieldException -> 0x002e, NoSuchFieldException -> 0x002e }
        return r0;
    L_0x002e:
        r3 = 0;
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wuhenzhizao.titlebar.statusbar.FlymeStatusBarUtils.changeMeizuFlag(android.view.WindowManager$LayoutParams, java.lang.String, boolean):boolean");
    }

    private static void setStatusBarDarkIcon(View view, boolean z) {
        boolean systemUiVisibility = view.getSystemUiVisibility();
        if (z) {
            z = SYSTEM_UI_FLAG_LIGHT_STATUS_BAR | systemUiVisibility;
        } else {
            z = (SYSTEM_UI_FLAG_LIGHT_STATUS_BAR ^ -1) & systemUiVisibility;
        }
        if (z != systemUiVisibility) {
            view.setSystemUiVisibility(z);
        }
    }

    private static void setStatusBarColor(android.view.Window r2, int r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = r2.getAttributes();
        r1 = mStatusBarColorFiled;
        if (r1 == 0) goto L_0x001a;
    L_0x0008:
        r1 = r1.getInt(r0);	 Catch:{ IllegalAccessException -> 0x001a }
        if (r1 == r3) goto L_0x001a;	 Catch:{ IllegalAccessException -> 0x001a }
    L_0x000e:
        r1 = mStatusBarColorFiled;	 Catch:{ IllegalAccessException -> 0x001a }
        r3 = java.lang.Integer.valueOf(r3);	 Catch:{ IllegalAccessException -> 0x001a }
        r1.set(r0, r3);	 Catch:{ IllegalAccessException -> 0x001a }
        r2.setAttributes(r0);	 Catch:{ IllegalAccessException -> 0x001a }
    L_0x001a:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wuhenzhizao.titlebar.statusbar.FlymeStatusBarUtils.setStatusBarColor(android.view.Window, int):void");
    }

    public static void setStatusBarDarkIcon(Window window, boolean z) {
        if (VERSION.SDK_INT < 23) {
            changeMeizuFlag(window.getAttributes(), "MEIZU_FLAG_DARK_STATUS_BAR_ICON", z);
            return;
        }
        View decorView = window.getDecorView();
        if (decorView != null) {
            setStatusBarDarkIcon(decorView, z);
            setStatusBarColor(window, false);
        }
    }

    private static void setStatusBarDarkIcon(android.app.Activity r2, boolean r3, boolean r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = mSetStatusBarDarkIcon;
        if (r0 == 0) goto L_0x0012;
    L_0x0004:
        r4 = 1;
        r4 = new java.lang.Object[r4];	 Catch:{ IllegalAccessException -> 0x001b, IllegalAccessException -> 0x001b }
        r1 = 0;	 Catch:{ IllegalAccessException -> 0x001b, IllegalAccessException -> 0x001b }
        r3 = java.lang.Boolean.valueOf(r3);	 Catch:{ IllegalAccessException -> 0x001b, IllegalAccessException -> 0x001b }
        r4[r1] = r3;	 Catch:{ IllegalAccessException -> 0x001b, IllegalAccessException -> 0x001b }
        r0.invoke(r2, r4);	 Catch:{ IllegalAccessException -> 0x001b, IllegalAccessException -> 0x001b }
        goto L_0x001b;
    L_0x0012:
        if (r4 == 0) goto L_0x001b;
    L_0x0014:
        r2 = r2.getWindow();
        setStatusBarDarkIcon(r2, r3);
    L_0x001b:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wuhenzhizao.titlebar.statusbar.FlymeStatusBarUtils.setStatusBarDarkIcon(android.app.Activity, boolean, boolean):void");
    }
}
