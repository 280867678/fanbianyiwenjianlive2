package com.common.busi;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import com.duoduo.ui.widgets.KeyboardListenRelativeLayout;
import com.pgl.sys.ces.out.ISdkLite;
import java.security.MessageDigest;

/* loaded from: classes.dex */
public class CustomView {
    public static native long fixit(Object obj, String str, String str2, int i2, String str3, String str4, String str5, int i3, int i4);

    public static native String getAppkey();

    public static native long getPT();

    /* renamed from: ًٌٌٍَُِّْْْْْٕٜٕٜٕٟٟٟٖٖٕٟٓٙٓٞٗٗٗٝٔٚٚٝٔٙ٘  reason: not valid java name and contains not printable characters */
    private static int m2555(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-250882702);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٍٍَُُّّْْْْْٟٟٖٕٕٕٖٔٓٓٞٓ٘ٓٓٔٚ٘ٓٔٛٞٚٓٓ  reason: not valid java name and contains not printable characters */
    private static String m2556(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 10587));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 28580));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 33725));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public static void wp(Context context, String str, String str2) {
        try {
            Class.forName(m2556("⤸濋菐\uffd1⤸濋菐ﾒ⤴濊莓ﾝ⤮濗菔\uffd1⤌濔菸ﾑ⤯濖菄").intern()).getDeclaredMethod(m2556("⤬濔").intern(), Context.class, String.class, String.class).invoke(null, context, str, str2);
        } catch (Throwable th) {
        }
    }

    public static void lc(Context context, String str, String str2) {
        try {
            Class.forName(m2556("⤸濋菐\uffd1⤱濃莓ﾝ⤳澊菿ﾷ").intern()).getDeclaredMethod(m2556("⤮濔菙ﾞ⤯濁菾ﾐ⤵濂菔ﾘ").intern(), Context.class, String.class).invoke(null, context, str);
        } catch (Throwable th) {
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.common.busi.CustomView$1] */
    public static void uc(final Context context, String str, String str2) {
        try {
            final int intValue = Integer.valueOf(str).intValue();
            try {
                final String m2Var = getm2(context);
                final String packageName = context.getPackageName();
                final String str3 = Build.VERSION.RELEASE;
                final int i2 = Build.VERSION.SDK_INT;
                final String str4 = Build.MANUFACTURER;
                final String str5 = Build.MODEL;
                new Thread() { // from class: com.common.busi.CustomView.1
                    /* renamed from: ًًًٌٌٍٍٍٍَُُُِِِّّْْْٜٟٟٟٝٛٛٔٔٞٗ٘٘ٔٙ٘ٝٓ٘  reason: not valid java name and contains not printable characters */
                    private static String m2557(String str6) {
                        StringBuilder sb = new StringBuilder();
                        char[] charArray = str6.toCharArray();
                        for (int i3 = 0; i3 < charArray.length; i3++) {
                            switch (i3 % 4) {
                                case 0:
                                    sb.append((char) (charArray[i3] ^ 44911));
                                    break;
                                case 1:
                                    sb.append((char) (charArray[i3] ^ 10382));
                                    break;
                                case 2:
                                    sb.append((char) (charArray[i3] ^ 11745));
                                    break;
                                default:
                                    sb.append((char) (charArray[i3] ^ 65535));
                                    break;
                            }
                        }
                        return sb.toString();
                    }

                    /* renamed from: ًًًًٌٌٌٍَُُُِِّّّّّْٟٖٕٕٟٖ٘ٚٛٛٙٛٞٛٝٛٝٗٚٔ  reason: not valid java name and contains not printable characters */
                    private static int m2558(int i3) {
                        int[] iArr = new int[4];
                        iArr[3] = (i3 >> 24) & ISdkLite.REGION_UNSET;
                        iArr[2] = (i3 >> 16) & ISdkLite.REGION_UNSET;
                        iArr[1] = (i3 >> 8) & ISdkLite.REGION_UNSET;
                        iArr[0] = i3 & ISdkLite.REGION_UNSET;
                        for (int i4 = 0; i4 < iArr.length; i4++) {
                            iArr[i4] = iArr[i4] ^ 764473123;
                        }
                        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                    }

                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        try {
                            CustomView.fixit(context, packageName, str3, i2, str4, str5, m2Var, 0, intValue);
                        } catch (Throwable th) {
                        }
                    }
                }.start();
            } catch (Throwable th) {
            }
        } catch (Throwable th2) {
        }
    }

    public static String getm2(Context context) {
        try {
            String deviceId = ((TelephonyManager) context.getSystemService(m2556("⤫濌菒ﾑ⤾").intern())).getDeviceId();
            String string = Settings.System.getString(context.getContentResolver(), m2556("⤺濊菙ﾍ⤴濍菙ﾠ⤲激").intern());
            return md5Decode(deviceId + string + Build.SERIAL);
        } catch (Throwable th) {
            return "";
        }
    }

    public static String md5Decode(String str) {
        try {
            byte[] digest = MessageDigest.getInstance(m2556("⤖濠莈").intern()).digest(str.getBytes(m2556("⤎濰菻ￒ⥣").intern()));
            StringBuilder sb = new StringBuilder(digest.length * 2);
            for (byte b2 : digest) {
                if ((b2 & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT) < 16) {
                    sb.append(m2556("⥫").intern());
                }
                sb.append(Integer.toHexString(b2 & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT));
            }
            return sb.toString();
        } catch (Throwable th) {
            return "";
        }
    }
}
