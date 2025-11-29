package com.slzhibo.library.utils.immersionbar;

import android.text.TextUtils;

public class OSUtils {
    private static final String KEY_DISPLAY = "ro.build.display.id";
    private static final String KEY_EMUI_VERSION_NAME = "ro.build.version.emui";
    private static final String KEY_MIUI_VERSION_NAME = "ro.miui.ui.version.name";

    public static boolean isMIUI() {
        return TextUtils.isEmpty(getSystemProperty(KEY_MIUI_VERSION_NAME, "")) ^ 1;
    }

    public static boolean isMIUI6Later() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = getMIUIVersion();
        r1 = r0.isEmpty();
        r2 = 0;
        if (r1 != 0) goto L_0x001e;
    L_0x000b:
        r1 = 1;
        r0 = r0.substring(r1);	 Catch:{ NumberFormatException -> 0x001e }
        r0 = java.lang.Integer.valueOf(r0);	 Catch:{ NumberFormatException -> 0x001e }
        r0 = r0.intValue();	 Catch:{ NumberFormatException -> 0x001e }
        r3 = 6;
        if (r0 < r3) goto L_0x001c;
    L_0x001b:
        goto L_0x001d;
    L_0x001c:
        r1 = 0;
    L_0x001d:
        return r1;
    L_0x001e:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.immersionbar.OSUtils.isMIUI6Later():boolean");
    }

    public static String getMIUIVersion() {
        String str = "";
        return isMIUI() ? getSystemProperty(KEY_MIUI_VERSION_NAME, str) : str;
    }

    public static boolean isEMUI() {
        return TextUtils.isEmpty(getSystemProperty(KEY_EMUI_VERSION_NAME, "")) ^ 1;
    }

    public static String getEMUIVersion() {
        String str = "";
        return isEMUI() ? getSystemProperty(KEY_EMUI_VERSION_NAME, str) : str;
    }

    public static boolean isEMUI3_1() {
        String eMUIVersion = getEMUIVersion();
        if (!"EmotionUI 3".equals(eMUIVersion)) {
            if (!eMUIVersion.contains("EmotionUI_3.1")) {
                return false;
            }
        }
        return true;
    }

    public static boolean isEMUI3_0() {
        return getEMUIVersion().contains("EmotionUI_3.0");
    }

    public static boolean isEMUI3_x() {
        if (!isEMUI3_0()) {
            if (!isEMUI3_1()) {
                return false;
            }
        }
        return true;
    }

    public static boolean isFlymeOS() {
        return getFlymeOSFlag().toLowerCase().contains("flyme");
    }

    public static boolean isFlymeOS4Later() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = getFlymeOSVersion();
        r1 = r0.isEmpty();
        r2 = 0;
        if (r1 != 0) goto L_0x003a;
    L_0x000b:
        r1 = r0.toLowerCase();	 Catch:{ NumberFormatException -> 0x003a }
        r3 = "os";	 Catch:{ NumberFormatException -> 0x003a }
        r1 = r1.contains(r3);	 Catch:{ NumberFormatException -> 0x003a }
        if (r1 == 0) goto L_0x0028;	 Catch:{ NumberFormatException -> 0x003a }
    L_0x0017:
        r1 = 9;	 Catch:{ NumberFormatException -> 0x003a }
        r3 = 10;	 Catch:{ NumberFormatException -> 0x003a }
        r0 = r0.substring(r1, r3);	 Catch:{ NumberFormatException -> 0x003a }
        r0 = java.lang.Integer.valueOf(r0);	 Catch:{ NumberFormatException -> 0x003a }
        r0 = r0.intValue();	 Catch:{ NumberFormatException -> 0x003a }
        goto L_0x0036;	 Catch:{ NumberFormatException -> 0x003a }
    L_0x0028:
        r1 = 6;	 Catch:{ NumberFormatException -> 0x003a }
        r3 = 7;	 Catch:{ NumberFormatException -> 0x003a }
        r0 = r0.substring(r1, r3);	 Catch:{ NumberFormatException -> 0x003a }
        r0 = java.lang.Integer.valueOf(r0);	 Catch:{ NumberFormatException -> 0x003a }
        r0 = r0.intValue();	 Catch:{ NumberFormatException -> 0x003a }
    L_0x0036:
        r1 = 4;
        if (r0 < r1) goto L_0x003a;
    L_0x0039:
        r2 = 1;
    L_0x003a:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.immersionbar.OSUtils.isFlymeOS4Later():boolean");
    }

    public static boolean isFlymeOS5() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = getFlymeOSVersion();
        r1 = r0.isEmpty();
        r2 = 0;
        if (r1 != 0) goto L_0x003a;
    L_0x000b:
        r1 = r0.toLowerCase();	 Catch:{ NumberFormatException -> 0x003a }
        r3 = "os";	 Catch:{ NumberFormatException -> 0x003a }
        r1 = r1.contains(r3);	 Catch:{ NumberFormatException -> 0x003a }
        if (r1 == 0) goto L_0x0028;	 Catch:{ NumberFormatException -> 0x003a }
    L_0x0017:
        r1 = 9;	 Catch:{ NumberFormatException -> 0x003a }
        r3 = 10;	 Catch:{ NumberFormatException -> 0x003a }
        r0 = r0.substring(r1, r3);	 Catch:{ NumberFormatException -> 0x003a }
        r0 = java.lang.Integer.valueOf(r0);	 Catch:{ NumberFormatException -> 0x003a }
        r0 = r0.intValue();	 Catch:{ NumberFormatException -> 0x003a }
        goto L_0x0036;	 Catch:{ NumberFormatException -> 0x003a }
    L_0x0028:
        r1 = 6;	 Catch:{ NumberFormatException -> 0x003a }
        r3 = 7;	 Catch:{ NumberFormatException -> 0x003a }
        r0 = r0.substring(r1, r3);	 Catch:{ NumberFormatException -> 0x003a }
        r0 = java.lang.Integer.valueOf(r0);	 Catch:{ NumberFormatException -> 0x003a }
        r0 = r0.intValue();	 Catch:{ NumberFormatException -> 0x003a }
    L_0x0036:
        r1 = 5;
        if (r0 != r1) goto L_0x003a;
    L_0x0039:
        r2 = 1;
    L_0x003a:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.immersionbar.OSUtils.isFlymeOS5():boolean");
    }

    public static String getFlymeOSVersion() {
        String str = "";
        return isFlymeOS() ? getSystemProperty(KEY_DISPLAY, str) : str;
    }

    private static String getFlymeOSFlag() {
        return getSystemProperty(KEY_DISPLAY, "");
    }

    private static String getSystemProperty(String str, String str2) {
        try {
            Class cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", new Class[]{String.class, String.class}).invoke(cls, new Object[]{str, str2});
        } catch (String str3) {
            str3.printStackTrace();
            return str2;
        }
    }
}
