package com.huawei.multimedia.audiokit.utils;

import android.util.Log;
import java.util.IllegalFormatException;
import java.util.Locale;
import java.util.regex.PatternSyntaxException;

/* loaded from: classes3.dex */
public class LogUtils {
    public static void error(String str, String str2) {
        Log.e(str, str2);
    }

    public static <T> void error(String str, String str2, T... tArr) {
        if (str2 != null) {
            Log.e(str, getMessageString(str2, tArr));
        }
    }

    public static void info(String str, String str2) {
        Log.i(str, str2);
    }

    public static <T> void info(String str, String str2, T... tArr) {
        if (str2 != null) {
            Log.i(str, getMessageString(str2, tArr));
        }
    }

    private static <T> String getMessageString(String str, T[] tArr) {
        try {
            return String.format(Locale.ENGLISH, str.replaceAll("\\{\\}", "%s"), tArr);
        } catch (IllegalFormatException | PatternSyntaxException e) {
            return "log message error : " + e.getMessage();
        }
    }
}
