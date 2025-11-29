package com.duoduo.dynamicdex.utils;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.duoduo.dynamicdex.DuoMobApp;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class AppSPUtils {
    private static final String PREFS = "_dexmob";
    private static Context mContext = DuoMobApp.Ins.getApp();

    public static boolean deletePref(String str) {
        SharedPreferences.Editor edit = getSharedPreferences().edit();
        edit.remove(str);
        return edit.commit();
    }

    @TargetApi(11)
    private static SharedPreferences getSharedPreferences() {
        int i2 = Build.VERSION.SDK_INT;
        String intern = m2888("ꋼቖ珁ﾇꋎቝ珆").intern();
        if (i2 >= 11) {
            return mContext.getSharedPreferences(intern, 4);
        }
        return mContext.getSharedPreferences(intern, 0);
    }

    public static boolean loadPrefBoolean(String str, boolean z) {
        return getSharedPreferences().getBoolean(str, z);
    }

    public static int loadPrefInt(String str, int i2) {
        return getSharedPreferences().getInt(str, i2);
    }

    public static long loadPrefLong(String str, long j2) {
        return getSharedPreferences().getLong(str, j2);
    }

    public static String loadPrefString(String str) {
        return loadPrefString(str, null);
    }

    public static boolean savePrefBoolean(String str, boolean z) {
        SharedPreferences.Editor edit = getSharedPreferences().edit();
        edit.putBoolean(str, z);
        return edit.commit();
    }

    public static boolean savePrefInt(String str, int i2) {
        SharedPreferences.Editor edit = getSharedPreferences().edit();
        edit.putInt(str, i2);
        return edit.commit();
    }

    public static boolean savePrefLong(String str, long j2) {
        SharedPreferences.Editor edit = getSharedPreferences().edit();
        edit.putLong(str, j2);
        return edit.commit();
    }

    public static boolean savePrefString(String str, String str2) {
        SharedPreferences.Editor edit = getSharedPreferences().edit();
        edit.putString(str, str2);
        return edit.commit();
    }

    /* renamed from: ًٌٌٌٍٍٍَُُُُِِْْْٟٖٟٖٖٕٟٖٚٛٝ٘ٝ٘ٔٓ٘ٛٔٔٙٓٓ  reason: not valid java name and contains not printable characters */
    private static int m2887(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1752161153;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ٌٌٍََُُِِِِّّّْْٜٜٟٚٙ٘ٞٙٙٔٛٝ٘ٚٗٙٙٞٔٛٚٛٛٙ  reason: not valid java name and contains not printable characters */
    private static String m2888(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 41635));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 4658));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 29604));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public static String loadPrefString(String str, String str2) {
        return getSharedPreferences().getString(str, str2);
    }
}
