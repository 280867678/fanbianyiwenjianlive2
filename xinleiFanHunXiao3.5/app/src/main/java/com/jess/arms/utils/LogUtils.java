package com.jess.arms.utils;

import android.text.TextUtils;
import timber.log.Timber;

/* loaded from: classes7.dex */
public class LogUtils {
    private static final String DEFAULT_TAG = "MVPArms";
    private static boolean isLog = true;

    private LogUtils() {
        throw new IllegalStateException("you can't instantiate me!");
    }

    public static boolean isLog() {
        return isLog;
    }

    public static void setLog(boolean z) {
        isLog = z;
    }

    public static void debugInfo(String str, String str2) {
        if (isLog && !TextUtils.isEmpty(str2)) {
            Timber.tag(str).mo18i(str2, new Object[0]);
        }
    }

    public static void debugInfo(String str) {
        debugInfo(DEFAULT_TAG, str);
    }

    public static void warnInfo(String str, String str2) {
        if (isLog && !TextUtils.isEmpty(str2)) {
            Timber.tag(str).mo12w(str2, new Object[0]);
        }
    }

    public static void warnInfo(String str) {
        warnInfo(DEFAULT_TAG, str);
    }

    public static void debugLongInfo(String str, String str2) {
        String str3;
        if (isLog && !TextUtils.isEmpty(str2)) {
            String trim = str2.trim();
            int i = 0;
            while (i < trim.length()) {
                int i2 = i + 3500;
                if (trim.length() <= i2) {
                    str3 = trim.substring(i);
                } else {
                    str3 = trim.substring(i, i2);
                }
                Timber.tag(str).mo18i(str3.trim(), new Object[0]);
                i = i2;
            }
        }
    }

    public static void debugLongInfo(String str) {
        debugLongInfo(DEFAULT_TAG, str);
    }
}
