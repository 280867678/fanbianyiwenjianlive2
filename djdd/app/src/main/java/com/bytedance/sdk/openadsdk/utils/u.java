package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: NetworkUtils.java */
/* loaded from: classes.dex */
public class u {
    public static boolean a(Context context) {
        NetworkInfo[] allNetworkInfo;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(m2521("ﴏ\ua63f葌ﾑﴉ\ua633葖ﾖﴚ\ua639葖ﾆ").intern());
            if (!(connectivityManager == null || (allNetworkInfo = connectivityManager.getAllNetworkInfo()) == null)) {
                for (NetworkInfo networkInfo : allNetworkInfo) {
                    if (networkInfo.getState() == NetworkInfo.State.CONNECTED || networkInfo.getState() == NetworkInfo.State.CONNECTING) {
                        return true;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static int b(Context context) {
        int c2 = c(context);
        if (c2 == 1) {
            return 0;
        }
        if (c2 == 4) {
            return 1;
        }
        if (c2 != 5) {
            return c2;
        }
        return 4;
    }

    public static int c(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService(m2521("ﴏ\ua63f葌ﾑﴉ\ua633葖ﾖﴚ\ua639葖ﾆ").intern())).getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isAvailable()) {
                int type = activeNetworkInfo.getType();
                if (type != 0) {
                    return type != 1 ? 1 : 4;
                }
                switch (((TelephonyManager) context.getSystemService(m2521("ﴜ\ua638葍ﾑﴉ").intern())).getNetworkType()) {
                    case 1:
                    case 2:
                    case 4:
                    case 7:
                    case 11:
                    case 16:
                        return 2;
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 14:
                    case 15:
                    case 17:
                        return 3;
                    case 13:
                    case 18:
                    case 19:
                        return 5;
                    default:
                        String subtypeName = activeNetworkInfo.getSubtypeName();
                        if (!TextUtils.isEmpty(subtypeName)) {
                            if (!subtypeName.equalsIgnoreCase(m2521("ﴸꘔ萏ﾬﴯꘔ葯ﾾ").intern()) && !subtypeName.equalsIgnoreCase(m2521("ﴻꘓ葦ﾲﴭ").intern())) {
                                if (subtypeName.equalsIgnoreCase(m2521("ﴯꘔ葯ﾾﵞꙠ萒ￏ").intern())) {
                                }
                            }
                            return 3;
                        }
                        return 1;
                }
            }
            return 0;
        } catch (Throwable unused) {
            return 1;
        }
    }

    public static boolean d(Context context) {
        return c(context) == 4;
    }

    public static boolean e(Context context) {
        return c(context) == 5;
    }

    public static String f(Context context) {
        int c2 = c(context);
        return c2 != 2 ? c2 != 3 ? c2 != 4 ? c2 != 5 ? m2521("ﴁ\ua63f葀ﾖﴀ\ua635").intern() : m2521("ﵘ\ua637").intern() : m2521("ﴛ\ua639葄ﾖ").intern() : m2521("ﵟ\ua637").intern() : m2521("ﵞ\ua637").intern();
    }

    /* renamed from: ًًٌٌٌٌٌََََِِِّّْْٟٕٕٕٖٟٔٙٙٞٞٔٝٓٗٗ٘ٚٚٙٞٛ  reason: not valid java name and contains not printable characters */
    private static String m2521(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 64876));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 42576));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 33826));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًٌٌٌٍٍٍَُُِِّْْٖٟٜٜٜٟٖٖٗٛٞٝٛٝٔٗٔٔ٘ٓٗٗ  reason: not valid java name and contains not printable characters */
    private static int m2522(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1176155269);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public static boolean a(String str) {
        return !TextUtils.isEmpty(str) && (str.startsWith(m2521("ﴄ꘤葖ﾏﵖꙿ萍").intern()) || str.startsWith(m2521("ﴄ꘤葖ﾏﴟꙪ萍\uffd0").intern()));
    }
}
