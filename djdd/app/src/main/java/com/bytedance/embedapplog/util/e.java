package com.bytedance.embedapplog.util;

import android.annotation.SuppressLint;
import android.telephony.TelephonyManager;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    public static ArrayList<String> f1484a = new ArrayList<>();

    public static String a(TelephonyManager telephonyManager) {
        if (h.f1489b) {
            h.a(m705("ᄵ鸇鶝ﾌᄏ鸖鶚ﾉᄃ鸷鶇ﾖᄊ鸑鷓ﾘᄢ鸫鷓ﾜ").intern(), null);
        }
        return telephonyManager.getDeviceId();
    }

    public static String b(TelephonyManager telephonyManager) {
        if (h.f1489b) {
            h.a(m705("ᄵ鸇鶝ﾌᄏ鸖鶚ﾉᄃ鸷鶇ﾖᄊ鸑鷓ﾘᄵ鸱鶽\uffdfᄅ").intern(), null);
        }
        return telephonyManager.getSimSerialNumber();
    }

    public static String c(TelephonyManager telephonyManager) {
        if (h.f1489b) {
            h.a(m705("ᄵ鸇鶝ﾌᄏ鸖鶚ﾉᄃ鸷鶇ﾖᄊ鸑鷓ﾘᄵ鸫鷓ﾜ").intern(), null);
        }
        return telephonyManager.getSubscriberId();
    }

    @SuppressLint({"MissingPermission"})
    public static String d(TelephonyManager telephonyManager) {
        if (!h.f1489b) {
            return "";
        }
        h.a(m705("ᄵ鸇鶝ﾌᄏ鸖鶚ﾉᄃ鸷鶇ﾖᄊ鸑鷓ﾘᄪ鸬鷓ﾜ").intern(), null);
        return "";
    }

    /* renamed from: ًًًًٌٌٍٍٍَُُِّّّّْٕٖٕٜٟٜٖٟ٘ٓ٘ٞٔٗٗٝ٘٘ٔٓ٘ٛ  reason: not valid java name and contains not printable characters */
    private static String m705(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 4454));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 40546));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 40435));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٍٍٍَََِِِِّّْٟٜٖٟٕٖٟٜٜٗٛٞ٘ٓ٘ٗٝٔٞٓٓٝٙٔٗٝٙ  reason: not valid java name and contains not printable characters */
    private static int m706(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1527811784;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public static boolean a(String str) {
        boolean z = !f1484a.contains(str);
        if (h.f1489b) {
            h.a(m705("ᄵ鸇鶝ﾌᄏ鸖鶚ﾉᄃ鸷鶇ﾖᄊ鸑鷓ﾞᄊ鸎鶜ﾈᄃ鸆鷓ﾜᅆ").intern() + str + m705("ᅆ").intern() + z, null);
        }
        return z;
    }
}
