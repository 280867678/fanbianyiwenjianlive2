package com.slzhibo.library.utils.immersionbar;

import android.app.Activity;
import android.content.Context;
import android.os.Build.VERSION;
import android.util.TypedValue;
import android.view.DisplayCutout;
import android.view.View;
import com.eclipsesource.v8.Platform;

public class NotchUtils {
    private static final String NOTCH_HUA_WEI = "com.huawei.android.util.HwNotchSizeUtil";
    private static final String NOTCH_OPPO = "com.oppo.feature.screen.heteromorphism";
    private static final String NOTCH_VIVO = "android.util.FtFeature";
    private static final String NOTCH_XIAO_MI = "ro.miui.notch";
    private static final String SYSTEM_PROPERTIES = "android.os.SystemProperties";

    public static boolean hasNotchScreen(Activity activity) {
        return (activity == null || !(hasNotchAtXiaoMi(activity) || hasNotchAtHuaWei(activity) || hasNotchAtOPPO(activity) || hasNotchAtVIVO(activity) || hasNotchAtAndroidP(activity) != null)) ? null : true;
    }

    public static boolean hasNotchScreen(View view) {
        return (view == null || !(hasNotchAtXiaoMi(view.getContext()) || hasNotchAtHuaWei(view.getContext()) || hasNotchAtOPPO(view.getContext()) || hasNotchAtVIVO(view.getContext()) || hasNotchAtAndroidP(view) != null)) ? null : true;
    }

    private static boolean hasNotchAtAndroidP(View view) {
        return getDisplayCutout(view) != null ? true : null;
    }

    private static boolean hasNotchAtAndroidP(Activity activity) {
        return getDisplayCutout(activity) != null ? true : null;
    }

    private static DisplayCutout getDisplayCutout(Activity activity) {
        if (VERSION.SDK_INT >= 28 && activity != null) {
            activity = activity.getWindow();
            if (activity != null) {
                activity = activity.getDecorView().getRootWindowInsets();
                if (activity != null) {
                    return activity.getDisplayCutout();
                }
            }
        }
        return null;
    }

    private static DisplayCutout getDisplayCutout(View view) {
        if (VERSION.SDK_INT >= 28 && view != null) {
            view = view.getRootWindowInsets();
            if (view != null) {
                return view.getDisplayCutout();
            }
        }
        return null;
    }

    private static boolean hasNotchAtXiaoMi(android.content.Context r6) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = android.os.Build.MANUFACTURER;
        r1 = "Xiaomi";
        r0 = r1.equals(r0);
        r1 = 1;
        r2 = 0;
        if (r0 == 0) goto L_0x003e;
    L_0x000c:
        r6 = r6.getClassLoader();	 Catch:{ NoSuchMethodException -> 0x003e, NoSuchMethodException -> 0x003e, NoSuchMethodException -> 0x003e, NoSuchMethodException -> 0x003e }
        r0 = "android.os.SystemProperties";	 Catch:{ NoSuchMethodException -> 0x003e, NoSuchMethodException -> 0x003e, NoSuchMethodException -> 0x003e, NoSuchMethodException -> 0x003e }
        r6 = r6.loadClass(r0);	 Catch:{ NoSuchMethodException -> 0x003e, NoSuchMethodException -> 0x003e, NoSuchMethodException -> 0x003e, NoSuchMethodException -> 0x003e }
        r0 = "getInt";	 Catch:{ NoSuchMethodException -> 0x003e, NoSuchMethodException -> 0x003e, NoSuchMethodException -> 0x003e, NoSuchMethodException -> 0x003e }
        r3 = 2;	 Catch:{ NoSuchMethodException -> 0x003e, NoSuchMethodException -> 0x003e, NoSuchMethodException -> 0x003e, NoSuchMethodException -> 0x003e }
        r4 = new java.lang.Class[r3];	 Catch:{ NoSuchMethodException -> 0x003e, NoSuchMethodException -> 0x003e, NoSuchMethodException -> 0x003e, NoSuchMethodException -> 0x003e }
        r5 = java.lang.String.class;	 Catch:{ NoSuchMethodException -> 0x003e, NoSuchMethodException -> 0x003e, NoSuchMethodException -> 0x003e, NoSuchMethodException -> 0x003e }
        r4[r2] = r5;	 Catch:{ NoSuchMethodException -> 0x003e, NoSuchMethodException -> 0x003e, NoSuchMethodException -> 0x003e, NoSuchMethodException -> 0x003e }
        r5 = java.lang.Integer.TYPE;	 Catch:{ NoSuchMethodException -> 0x003e, NoSuchMethodException -> 0x003e, NoSuchMethodException -> 0x003e, NoSuchMethodException -> 0x003e }
        r4[r1] = r5;	 Catch:{ NoSuchMethodException -> 0x003e, NoSuchMethodException -> 0x003e, NoSuchMethodException -> 0x003e, NoSuchMethodException -> 0x003e }
        r0 = r6.getMethod(r0, r4);	 Catch:{ NoSuchMethodException -> 0x003e, NoSuchMethodException -> 0x003e, NoSuchMethodException -> 0x003e, NoSuchMethodException -> 0x003e }
        r3 = new java.lang.Object[r3];	 Catch:{ NoSuchMethodException -> 0x003e, NoSuchMethodException -> 0x003e, NoSuchMethodException -> 0x003e, NoSuchMethodException -> 0x003e }
        r4 = "ro.miui.notch";	 Catch:{ NoSuchMethodException -> 0x003e, NoSuchMethodException -> 0x003e, NoSuchMethodException -> 0x003e, NoSuchMethodException -> 0x003e }
        r3[r2] = r4;	 Catch:{ NoSuchMethodException -> 0x003e, NoSuchMethodException -> 0x003e, NoSuchMethodException -> 0x003e, NoSuchMethodException -> 0x003e }
        r4 = java.lang.Integer.valueOf(r2);	 Catch:{ NoSuchMethodException -> 0x003e, NoSuchMethodException -> 0x003e, NoSuchMethodException -> 0x003e, NoSuchMethodException -> 0x003e }
        r3[r1] = r4;	 Catch:{ NoSuchMethodException -> 0x003e, NoSuchMethodException -> 0x003e, NoSuchMethodException -> 0x003e, NoSuchMethodException -> 0x003e }
        r6 = r0.invoke(r6, r3);	 Catch:{ NoSuchMethodException -> 0x003e, NoSuchMethodException -> 0x003e, NoSuchMethodException -> 0x003e, NoSuchMethodException -> 0x003e }
        r6 = (java.lang.Integer) r6;	 Catch:{ NoSuchMethodException -> 0x003e, NoSuchMethodException -> 0x003e, NoSuchMethodException -> 0x003e, NoSuchMethodException -> 0x003e }
        r6 = r6.intValue();	 Catch:{ NoSuchMethodException -> 0x003e, NoSuchMethodException -> 0x003e, NoSuchMethodException -> 0x003e, NoSuchMethodException -> 0x003e }
        goto L_0x003f;
    L_0x003e:
        r6 = 0;
    L_0x003f:
        if (r6 != r1) goto L_0x0042;
    L_0x0041:
        goto L_0x0043;
    L_0x0042:
        r1 = 0;
    L_0x0043:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.immersionbar.NotchUtils.hasNotchAtXiaoMi(android.content.Context):boolean");
    }

    private static boolean hasNotchAtHuaWei(android.content.Context r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = 0;
        r3 = r3.getClassLoader();	 Catch:{ ClassNotFoundException -> 0x001f, ClassNotFoundException -> 0x001f, ClassNotFoundException -> 0x001f }
        r1 = "com.huawei.android.util.HwNotchSizeUtil";	 Catch:{ ClassNotFoundException -> 0x001f, ClassNotFoundException -> 0x001f, ClassNotFoundException -> 0x001f }
        r3 = r3.loadClass(r1);	 Catch:{ ClassNotFoundException -> 0x001f, ClassNotFoundException -> 0x001f, ClassNotFoundException -> 0x001f }
        r1 = "hasNotchInScreen";	 Catch:{ ClassNotFoundException -> 0x001f, ClassNotFoundException -> 0x001f, ClassNotFoundException -> 0x001f }
        r2 = new java.lang.Class[r0];	 Catch:{ ClassNotFoundException -> 0x001f, ClassNotFoundException -> 0x001f, ClassNotFoundException -> 0x001f }
        r1 = r3.getMethod(r1, r2);	 Catch:{ ClassNotFoundException -> 0x001f, ClassNotFoundException -> 0x001f, ClassNotFoundException -> 0x001f }
        r2 = new java.lang.Object[r0];	 Catch:{ ClassNotFoundException -> 0x001f, ClassNotFoundException -> 0x001f, ClassNotFoundException -> 0x001f }
        r3 = r1.invoke(r3, r2);	 Catch:{ ClassNotFoundException -> 0x001f, ClassNotFoundException -> 0x001f, ClassNotFoundException -> 0x001f }
        r3 = (java.lang.Boolean) r3;	 Catch:{ ClassNotFoundException -> 0x001f, ClassNotFoundException -> 0x001f, ClassNotFoundException -> 0x001f }
        r0 = r3.booleanValue();	 Catch:{ ClassNotFoundException -> 0x001f, ClassNotFoundException -> 0x001f, ClassNotFoundException -> 0x001f }
    L_0x001f:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.immersionbar.NotchUtils.hasNotchAtHuaWei(android.content.Context):boolean");
    }

    private static boolean hasNotchAtVIVO(android.content.Context r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = 0;
        r5 = r5.getClassLoader();	 Catch:{ ClassNotFoundException -> 0x002c, ClassNotFoundException -> 0x002c, ClassNotFoundException -> 0x002c }
        r1 = "android.util.FtFeature";	 Catch:{ ClassNotFoundException -> 0x002c, ClassNotFoundException -> 0x002c, ClassNotFoundException -> 0x002c }
        r5 = r5.loadClass(r1);	 Catch:{ ClassNotFoundException -> 0x002c, ClassNotFoundException -> 0x002c, ClassNotFoundException -> 0x002c }
        r1 = "isFeatureSupport";	 Catch:{ ClassNotFoundException -> 0x002c, ClassNotFoundException -> 0x002c, ClassNotFoundException -> 0x002c }
        r2 = 1;	 Catch:{ ClassNotFoundException -> 0x002c, ClassNotFoundException -> 0x002c, ClassNotFoundException -> 0x002c }
        r3 = new java.lang.Class[r2];	 Catch:{ ClassNotFoundException -> 0x002c, ClassNotFoundException -> 0x002c, ClassNotFoundException -> 0x002c }
        r4 = java.lang.Integer.TYPE;	 Catch:{ ClassNotFoundException -> 0x002c, ClassNotFoundException -> 0x002c, ClassNotFoundException -> 0x002c }
        r3[r0] = r4;	 Catch:{ ClassNotFoundException -> 0x002c, ClassNotFoundException -> 0x002c, ClassNotFoundException -> 0x002c }
        r1 = r5.getMethod(r1, r3);	 Catch:{ ClassNotFoundException -> 0x002c, ClassNotFoundException -> 0x002c, ClassNotFoundException -> 0x002c }
        r2 = new java.lang.Object[r2];	 Catch:{ ClassNotFoundException -> 0x002c, ClassNotFoundException -> 0x002c, ClassNotFoundException -> 0x002c }
        r3 = 32;	 Catch:{ ClassNotFoundException -> 0x002c, ClassNotFoundException -> 0x002c, ClassNotFoundException -> 0x002c }
        r3 = java.lang.Integer.valueOf(r3);	 Catch:{ ClassNotFoundException -> 0x002c, ClassNotFoundException -> 0x002c, ClassNotFoundException -> 0x002c }
        r2[r0] = r3;	 Catch:{ ClassNotFoundException -> 0x002c, ClassNotFoundException -> 0x002c, ClassNotFoundException -> 0x002c }
        r5 = r1.invoke(r5, r2);	 Catch:{ ClassNotFoundException -> 0x002c, ClassNotFoundException -> 0x002c, ClassNotFoundException -> 0x002c }
        r5 = (java.lang.Boolean) r5;	 Catch:{ ClassNotFoundException -> 0x002c, ClassNotFoundException -> 0x002c, ClassNotFoundException -> 0x002c }
        r0 = r5.booleanValue();	 Catch:{ ClassNotFoundException -> 0x002c, ClassNotFoundException -> 0x002c, ClassNotFoundException -> 0x002c }
    L_0x002c:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.immersionbar.NotchUtils.hasNotchAtVIVO(android.content.Context):boolean");
    }

    private static boolean hasNotchAtOPPO(android.content.Context r1) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = r1.getPackageManager();	 Catch:{ Exception -> 0x000b }
        r0 = "com.oppo.feature.screen.heteromorphism";	 Catch:{ Exception -> 0x000b }
        r1 = r1.hasSystemFeature(r0);	 Catch:{ Exception -> 0x000b }
        return r1;
    L_0x000b:
        r1 = 0;
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.immersionbar.NotchUtils.hasNotchAtOPPO(android.content.Context):boolean");
    }

    public static int getNotchHeight(Activity activity) {
        int statusBarHeight = ImmersionBar.getStatusBarHeight(activity);
        DisplayCutout displayCutout = getDisplayCutout(activity);
        if (VERSION.SDK_INT < 28 || displayCutout == null) {
            int xiaoMiNotchHeight = hasNotchAtXiaoMi(activity) ? getXiaoMiNotchHeight(activity) : 0;
            if (hasNotchAtHuaWei(activity)) {
                xiaoMiNotchHeight = getHuaWeiNotchSize(activity)[1];
            }
            if (hasNotchAtVIVO(activity)) {
                xiaoMiNotchHeight = dp2px(activity, 32);
                if (xiaoMiNotchHeight < statusBarHeight) {
                    xiaoMiNotchHeight = statusBarHeight;
                }
            }
            if (hasNotchAtOPPO(activity) != null) {
                return 80 < statusBarHeight ? statusBarHeight : 80;
            } else {
                return xiaoMiNotchHeight;
            }
        } else if (activity.getResources().getConfiguration().orientation == 1) {
            return displayCutout.getSafeInsetTop();
        } else {
            if (displayCutout.getSafeInsetLeft() == null) {
                return displayCutout.getSafeInsetRight();
            }
            return displayCutout.getSafeInsetLeft();
        }
    }

    private static int getXiaoMiNotchHeight(Context context) {
        int identifier = context.getResources().getIdentifier("notch_height", "dimen", Platform.ANDROID);
        return identifier > 0 ? context.getResources().getDimensionPixelSize(identifier) : null;
    }

    private static int[] getHuaWeiNotchSize(android.content.Context r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = 2;
        r0 = new int[r0];
        r0 = {0, 0};
        r4 = r4.getClassLoader();	 Catch:{ ClassNotFoundException -> 0x0022, ClassNotFoundException -> 0x0022, ClassNotFoundException -> 0x0022 }
        r1 = "com.huawei.android.util.HwNotchSizeUtil";	 Catch:{ ClassNotFoundException -> 0x0022, ClassNotFoundException -> 0x0022, ClassNotFoundException -> 0x0022 }
        r4 = r4.loadClass(r1);	 Catch:{ ClassNotFoundException -> 0x0022, ClassNotFoundException -> 0x0022, ClassNotFoundException -> 0x0022 }
        r1 = "getNotchSize";	 Catch:{ ClassNotFoundException -> 0x0022, ClassNotFoundException -> 0x0022, ClassNotFoundException -> 0x0022 }
        r2 = 0;	 Catch:{ ClassNotFoundException -> 0x0022, ClassNotFoundException -> 0x0022, ClassNotFoundException -> 0x0022 }
        r3 = new java.lang.Class[r2];	 Catch:{ ClassNotFoundException -> 0x0022, ClassNotFoundException -> 0x0022, ClassNotFoundException -> 0x0022 }
        r1 = r4.getMethod(r1, r3);	 Catch:{ ClassNotFoundException -> 0x0022, ClassNotFoundException -> 0x0022, ClassNotFoundException -> 0x0022 }
        r2 = new java.lang.Object[r2];	 Catch:{ ClassNotFoundException -> 0x0022, ClassNotFoundException -> 0x0022, ClassNotFoundException -> 0x0022 }
        r4 = r1.invoke(r4, r2);	 Catch:{ ClassNotFoundException -> 0x0022, ClassNotFoundException -> 0x0022, ClassNotFoundException -> 0x0022 }
        r4 = (int[]) r4;	 Catch:{ ClassNotFoundException -> 0x0022, ClassNotFoundException -> 0x0022, ClassNotFoundException -> 0x0022 }
        return r4;
    L_0x0022:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.immersionbar.NotchUtils.getHuaWeiNotchSize(android.content.Context):int[]");
    }

    private static int dp2px(Context context, int i) {
        return (int) TypedValue.applyDimension(1, (float) i, context.getResources().getDisplayMetrics());
    }
}
