package com.amap.api.p213a.p214a;

import android.text.TextUtils;
import java.util.regex.Pattern;

/* renamed from: com.amap.api.a.a.if */
/* loaded from: classes.dex */
public final class VersionUtil {

    /* renamed from: a */
    private static Pattern f10163a;

    /* renamed from: a */
    public static int m14560a(String str, String str2) {
        try {
            String[] split = str.split("\\.");
            String[] split2 = str2.split("\\.");
            int min = Math.min(split.length, split2.length);
            int i = 0;
            for (int i2 = 0; i2 < min; i2++) {
                i = split[i2].length() - split2[i2].length();
                if (!(i == 0 && (i = split[i2].compareTo(split2[i2])) == 0)) {
                    break;
                }
            }
            return i != 0 ? i : split.length - split2.length;
        } catch (Throwable th) {
            BasicLogHandler.m14831a(th, "Utils", "compareVersion");
            return -1;
        }
    }

    /* renamed from: a */
    public static boolean m14561a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (f10163a == null) {
            f10163a = Pattern.compile("[\\d+\\.]+");
        }
        return f10163a.matcher(str).matches();
    }
}
