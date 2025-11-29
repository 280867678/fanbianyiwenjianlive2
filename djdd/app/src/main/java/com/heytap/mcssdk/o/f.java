package com.heytap.mcssdk.o;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;

@SuppressLint({"DefaultLocale"})
/* loaded from: classes.dex */
public class f {
    public static final int NETWORK_TYPE_1xRTT = 7;
    public static final int NETWORK_TYPE_CDMA = 4;
    public static final int NETWORK_TYPE_EDGE = 2;
    public static final int NETWORK_TYPE_EHRPD = 14;
    public static final int NETWORK_TYPE_EVDO_0 = 5;
    public static final int NETWORK_TYPE_EVDO_A = 6;
    public static final int NETWORK_TYPE_EVDO_B = 12;
    public static final int NETWORK_TYPE_GPRS = 1;
    public static final int NETWORK_TYPE_HSDPA = 8;
    public static final int NETWORK_TYPE_HSPA = 10;
    public static final int NETWORK_TYPE_HSPAP = 15;
    public static final int NETWORK_TYPE_HSUPA = 9;
    public static final int NETWORK_TYPE_IDEN = 11;
    public static final int NETWORK_TYPE_LTE = 13;
    public static final int NETWORK_TYPE_UMTS = 3;
    public static final int NETWORK_TYPE_UNKNOWN = 0;

    /* renamed from: a  reason: collision with root package name */
    private static final int f5373a = -1;

    /* renamed from: b  reason: collision with root package name */
    private static final int f5374b = -101;

    /* renamed from: c  reason: collision with root package name */
    private static final int f5375c = -101;

    /* renamed from: d  reason: collision with root package name */
    private static final int f5376d = -1;

    /* renamed from: e  reason: collision with root package name */
    private static final int f5377e = 0;

    /* renamed from: f  reason: collision with root package name */
    private static final int f5378f = 1;

    /* renamed from: g  reason: collision with root package name */
    private static final int f5379g = 2;

    /* renamed from: h  reason: collision with root package name */
    private static final int f5380h = 3;

    private static int a(int i2) {
        int i3 = -101;
        if (i2 != -101) {
            i3 = -1;
            if (i2 != -1) {
                switch (i2) {
                    case 1:
                    case 2:
                    case 4:
                    case 7:
                    case 11:
                        return 1;
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 14:
                    case 15:
                        return 2;
                    case 13:
                        return 3;
                    default:
                        return 0;
                }
            }
        }
        return i3;
    }

    @SuppressLint({"DefaultLocale"})
    public static String a(Context context) {
        String intern = m4401("忱").intern();
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(m4401("徢\ueaf0먇ﾑ徤\ueafc먝ﾖ德\ueaf6먝ﾆ").intern());
            NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
            if (activeNetworkInfo == null) {
                return intern;
            }
            String upperCase = activeNetworkInfo.getTypeName().toUpperCase();
            if (!upperCase.equals(m4401("後\uead0먫ﾶ徍\ueada").intern())) {
                return upperCase;
            }
            String extraInfo = activeNetworkInfo.getExtraInfo();
            return !TextUtils.isEmpty(extraInfo) ? extraInfo.toUpperCase() : upperCase;
        } catch (Exception e2) {
            e.a(e2);
            return intern;
        }
    }

    public static String b(Context context) {
        int i2;
        NetworkInfo activeNetworkInfo;
        TelephonyManager telephonyManager;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(m4401("徢\ueaf0먇ﾑ徤\ueafc먝ﾖ德\ueaf6먝ﾆ").intern());
            activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (activeNetworkInfo == null || !activeNetworkInfo.isAvailable() || !activeNetworkInfo.isConnected()) {
            i2 = -1;
        } else {
            int type = activeNetworkInfo.getType();
            if (type == 1) {
                i2 = -101;
            } else {
                if (type == 0 && (telephonyManager = (TelephonyManager) context.getSystemService(m4401("徱\ueaf7먆ﾑ徤").intern())) != null) {
                    i2 = telephonyManager.getNetworkType();
                }
                i2 = 0;
            }
        }
        int a2 = a(i2);
        String intern = m4401("徔\uead1먢ﾱ徎\ueac8먧").intern();
        return a2 != -101 ? (a2 == -1 || a2 == 0) ? intern : a2 != 1 ? a2 != 2 ? a2 != 3 ? intern : m4401("念\uead8").intern() : m4401("忲\uead8").intern() : m4401("忳\uead8").intern() : m4401("徖\uead6먯ﾶ").intern();
    }

    public static boolean c(Context context) {
        try {
            String a2 = a(context);
            if (!a2.equals(m4401("徔\uead1먠ﾱ径\ueacb").intern()) && !a2.equals(m4401("徔\uead1먠ﾨ往\ueacf").intern()) && !a2.equals(m4401("徂\uead2먧ﾺ徕").intern()) && !a2.equals(m4401("徂\uead2먾ﾾ徑").intern()) && !a2.equals(m4401("徂\ueacb먧ﾺ徕").intern())) {
                if (!a2.equals(m4401("徂\ueacb먾ﾾ徑").intern())) {
                    return false;
                }
            }
            return true;
        } catch (Exception e2) {
            e.a(e2);
            return false;
        }
    }

    public static boolean d(Context context) {
        try {
            String a2 = a(context);
            if (!a2.equals(m4401("忲\uead8먧ﾺ徕").intern())) {
                if (!a2.equals(m4401("忲\uead8먾ﾾ徑").intern())) {
                    return false;
                }
            }
            return true;
        } catch (Exception e2) {
            e.a(e2);
            return false;
        }
    }

    public static boolean e(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService(m4401("徢\ueaf0먇ﾑ徤\ueafc먝ﾖ德\ueaf6먝ﾆ").intern())).getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                return activeNetworkInfo.isConnected();
            }
            return false;
        } catch (Exception e2) {
            e.a(e2);
            return false;
        }
    }

    public static boolean f(Context context) {
        String a2 = a(context);
        return a2.equals(m4401("徂\uead2먾ﾾ徑").intern()) || a2.equals(m4401("忲\uead8먾ﾾ徑").intern()) || a2.equals(m4401("徔\uead1먠ﾨ往\ueacf").intern());
    }

    public static boolean g(Context context) {
        try {
            return a(context).equals(m4401("徖\uead6먯ﾶ").intern());
        } catch (Exception e2) {
            e.a(e2);
            return false;
        }
    }

    /* renamed from: ًٌٌٌٌٌٍٍُُِِّْْٟٕٟٟٖٟٚٝٞٚٓٞٗٔٚٝٛٗٞٓٗٞٓٔٙ  reason: not valid java name and contains not printable characters */
    private static String m4401(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 24513));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 60063));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 47721));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٌٌٍٍََُِِِّّْٟٟٕٕٟٖٟٖٜٕٖٝٓٝٔٛٓ٘ٗٚٚٝٔٙ  reason: not valid java name and contains not printable characters */
    private static int m4402(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 946080645;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }
}
