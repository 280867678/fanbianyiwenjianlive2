package com.slzhibo.library.utils.immersionbar;

import android.app.Activity;
import android.os.Build.VERSION;
import android.view.View;
import android.view.Window;
import android.view.WindowManager.LayoutParams;
import androidx.core.view.MotionEventCompat;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

class SpecialBarFontUtils {
    private static int SYSTEM_UI_FLAG_LIGHT_STATUS_BAR;
    private static Method mSetStatusBarColorIcon;
    private static Method mSetStatusBarDarkIcon;
    private static Field mStatusBarColorFiled;

    static int toGrey(int i) {
        return (((((i & 16711680) >> 16) * 38) + (((MotionEventCompat.ACTION_POINTER_INDEX_MASK & i) >> 8) * 75)) + ((i & 255) * 15)) >> 7;
    }

    SpecialBarFontUtils() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.immersionbar.SpecialBarFontUtils.<clinit>():void");
    }

    static boolean isBlackColor(int i, int i2) {
        return toGrey(i) < i2;
    }

    public static void setStatusBarDarkIcon(Activity activity, int i) {
        Method method = mSetStatusBarColorIcon;
        if (method != null) {
            try {
                method.invoke(activity, new Object[]{Integer.valueOf(i)});
                return;
            } catch (Activity activity2) {
                activity2.printStackTrace();
                return;
            } catch (Activity activity22) {
                activity22.printStackTrace();
                return;
            }
        }
        boolean isBlackColor = isBlackColor(i, 50);
        if (mStatusBarColorFiled != null) {
            setStatusBarDarkIcon(activity22, isBlackColor, isBlackColor);
            setStatusBarDarkIcon(activity22.getWindow(), i);
            return;
        }
        setStatusBarDarkIcon(activity22, isBlackColor);
    }

    public static void setStatusBarDarkIcon(Window window, int i) {
        try {
            setStatusBarColor(window, i);
            if (VERSION.SDK_INT > 22) {
                setStatusBarDarkIcon(window.getDecorView(), (boolean) 1);
            }
        } catch (Window window2) {
            window2.printStackTrace();
        }
    }

    public static void setStatusBarDarkIcon(Activity activity, boolean z) {
        setStatusBarDarkIcon(activity, z, true);
    }

    private static boolean changeMeizuFlag(LayoutParams layoutParams, String str, boolean z) {
        try {
            str = layoutParams.getClass().getDeclaredField(str);
            str.setAccessible(true);
            str = str.getInt(layoutParams);
            Field declaredField = layoutParams.getClass().getDeclaredField("meizuFlags");
            declaredField.setAccessible(true);
            int i = declaredField.getInt(layoutParams);
            str = z ? str | i : (str ^ -1) & i;
            if (i != str) {
                declaredField.setInt(layoutParams, str);
                return true;
            }
        } catch (LayoutParams layoutParams2) {
            layoutParams2.printStackTrace();
        } catch (LayoutParams layoutParams22) {
            layoutParams22.printStackTrace();
        } catch (LayoutParams layoutParams222) {
            layoutParams222.printStackTrace();
        } catch (LayoutParams layoutParams2222) {
            layoutParams2222.printStackTrace();
        }
        return null;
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

    private static void setStatusBarColor(Window window, int i) {
        LayoutParams attributes = window.getAttributes();
        Field field = mStatusBarColorFiled;
        if (field != null) {
            try {
                if (field.getInt(attributes) != i) {
                    mStatusBarColorFiled.set(attributes, Integer.valueOf(i));
                    window.setAttributes(attributes);
                }
            } catch (Window window2) {
                window2.printStackTrace();
            }
        }
    }

    public static void setStatusBarDarkIcon(Window window, boolean z) {
        if (VERSION.SDK_INT < 23) {
            changeMeizuFlag(window.getAttributes(), "MEIZU_FLAG_DARK_STATUS_BAR_ICON", z);
            return;
        }
        setStatusBarDarkIcon(window.getDecorView(), z);
        setStatusBarColor(window, false);
    }

    private static void setStatusBarDarkIcon(Activity activity, boolean z, boolean z2) {
        Method method = mSetStatusBarDarkIcon;
        if (method != null) {
            try {
                method.invoke(activity, new Object[]{Boolean.valueOf(z)});
            } catch (Activity activity2) {
                activity2.printStackTrace();
            } catch (Activity activity22) {
                activity22.printStackTrace();
            }
        } else if (z2) {
            setStatusBarDarkIcon(activity22.getWindow(), z);
        }
    }

    @android.annotation.SuppressLint({"PrivateApi"})
    static void setMIUIBarDark(android.view.Window r7, java.lang.String r8, boolean r9) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        if (r7 == 0) goto L_0x004c;
    L_0x0002:
        r0 = r7.getClass();
        r1 = "android.view.MiuiWindowManager$LayoutParams";	 Catch:{ Exception -> 0x004c }
        r1 = java.lang.Class.forName(r1);	 Catch:{ Exception -> 0x004c }
        r8 = r1.getField(r8);	 Catch:{ Exception -> 0x004c }
        r8 = r8.getInt(r1);	 Catch:{ Exception -> 0x004c }
        r1 = "setExtraFlags";	 Catch:{ Exception -> 0x004c }
        r2 = 2;	 Catch:{ Exception -> 0x004c }
        r3 = new java.lang.Class[r2];	 Catch:{ Exception -> 0x004c }
        r4 = java.lang.Integer.TYPE;	 Catch:{ Exception -> 0x004c }
        r5 = 0;	 Catch:{ Exception -> 0x004c }
        r3[r5] = r4;	 Catch:{ Exception -> 0x004c }
        r4 = java.lang.Integer.TYPE;	 Catch:{ Exception -> 0x004c }
        r6 = 1;	 Catch:{ Exception -> 0x004c }
        r3[r6] = r4;	 Catch:{ Exception -> 0x004c }
        r0 = r0.getMethod(r1, r3);	 Catch:{ Exception -> 0x004c }
        if (r9 == 0) goto L_0x003b;	 Catch:{ Exception -> 0x004c }
    L_0x0029:
        r9 = new java.lang.Object[r2];	 Catch:{ Exception -> 0x004c }
        r1 = java.lang.Integer.valueOf(r8);	 Catch:{ Exception -> 0x004c }
        r9[r5] = r1;	 Catch:{ Exception -> 0x004c }
        r8 = java.lang.Integer.valueOf(r8);	 Catch:{ Exception -> 0x004c }
        r9[r6] = r8;	 Catch:{ Exception -> 0x004c }
        r0.invoke(r7, r9);	 Catch:{ Exception -> 0x004c }
        goto L_0x004c;	 Catch:{ Exception -> 0x004c }
    L_0x003b:
        r9 = new java.lang.Object[r2];	 Catch:{ Exception -> 0x004c }
        r1 = java.lang.Integer.valueOf(r5);	 Catch:{ Exception -> 0x004c }
        r9[r5] = r1;	 Catch:{ Exception -> 0x004c }
        r8 = java.lang.Integer.valueOf(r8);	 Catch:{ Exception -> 0x004c }
        r9[r6] = r8;	 Catch:{ Exception -> 0x004c }
        r0.invoke(r7, r9);	 Catch:{ Exception -> 0x004c }
    L_0x004c:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.immersionbar.SpecialBarFontUtils.setMIUIBarDark(android.view.Window, java.lang.String, boolean):void");
    }
}
