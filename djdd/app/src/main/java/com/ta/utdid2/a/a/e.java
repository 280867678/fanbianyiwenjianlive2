package com.ta.utdid2.a.a;

import android.content.Context;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.Random;

/* loaded from: classes.dex */
public class e {
    public static String a() {
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int nanoTime = (int) System.nanoTime();
        int nextInt = new Random().nextInt();
        int nextInt2 = new Random().nextInt();
        byte[] bytes = d.getBytes(currentTimeMillis);
        byte[] bytes2 = d.getBytes(nanoTime);
        byte[] bytes3 = d.getBytes(nextInt);
        byte[] bytes4 = d.getBytes(nextInt2);
        byte[] bArr = new byte[16];
        System.arraycopy(bytes, 0, bArr, 0, 4);
        System.arraycopy(bytes2, 0, bArr, 4, 4);
        System.arraycopy(bytes3, 0, bArr, 8, 4);
        System.arraycopy(bytes4, 0, bArr, 12, 4);
        return b.encodeToString(bArr, 2);
    }

    private static String b(Context context) {
        try {
            String string = Settings.Secure.getString(context.getContentResolver(), m5171("⑊ꞌ⩀ﾍ⑄Ꞌ⩀ﾠ⑂Ꞇ").intern());
            try {
                if (!TextUtils.isEmpty(string) && !string.equalsIgnoreCase(m5171("⑊\ua7d7⩂ￊ\u244dꞃ⩀ﾛ\u244fꞇ⨝ﾚ␒Ꞅ⨔ￍ").intern()) && !string.equalsIgnoreCase(m5171("␓ꞇ⨕\uffc8\u244d\ua7d5⨐ￍ␙Ꞁ⨗ￊ\u244dꞀ⩁ﾞ").intern())) {
                    if (!string.equalsIgnoreCase(m5171("␛\ua7d2⨔ￏ␛\ua7d2⨔ￏ␛\ua7d2⨔ￏ␛\ua7d2⨔ￏ").intern())) {
                        return string;
                    }
                }
                return "";
            } catch (Throwable unused) {
                return string;
            }
        } catch (Throwable unused2) {
            return "";
        }
    }

    private static String c() {
        try {
            return (String) Class.forName(m5171("⑈Ɥ⩉\uffd1\u2452\ua797⩊ﾐ\u2458\ua7cc⩆ﾞ\u2458ꞇ⩗ﾚ\u2459\ua794⩍ﾜ\u244e\ua7cc⩇ﾓ⑄\ua797⩀ﾊ\u245eꞋ⩀\uffd1⑨ꞎ⩋ﾊ\u244f\ua7b7⩱ﾶ⑯").intern()).getMethod(m5171("\u244cꞇ⩐ﾼ⑇Ɥ⩑ﾛ⑾\ua7b7⩭ﾻ").intern(), new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: ًًٌٌٌٌٌٍُُُّّّْْْٜٜٟٜٖٟٞٛ٘ٛٔٓٞٙٚٚٔٓٞٞٓٔٓ  reason: not valid java name and contains not printable characters */
    private static String m5171(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 9259));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 42978));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 10788));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٍٍََُُُِِّّْْٖٟٖٖٕٜٜٟٕٞٔ٘ٛٓٛٙٚٚٚٝٚٓٗٞٓ  reason: not valid java name and contains not printable characters */
    private static int m5172(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1311732021);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public static String c(Context context) {
        String str = null;
        if (context != null) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService(m5171("\u245b꞊⩋ﾑ\u244e").intern());
                if (telephonyManager != null) {
                    str = telephonyManager.getSubscriberId();
                }
            } catch (Exception unused) {
            }
        }
        return g.m5181a(str) ? a() : str;
    }

    private static String b() {
        String str = h.get(m5171("\u2459Ɥ⨊ﾞ⑇Ꞌ⩝ﾊ⑅\ua7cc⩇ﾓ⑄\ua797⩀ﾊ\u245eꞋ⩀").intern(), "");
        if (TextUtils.isEmpty(str)) {
            str = h.get(m5171("\u2459Ɥ⨊ﾌ\u2452ꞑ⨊ﾞ⑇Ꞌ⩝ﾊ⑅\ua7cc⩇ﾓ⑄\ua797⩀ﾊ\u245eꞋ⩀").intern(), "");
        }
        return TextUtils.isEmpty(str) ? c() : str;
    }

    public static String a(Context context) {
        String str = null;
        if (!c.a() && context != null) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService(m5171("\u245b꞊⩋ﾑ\u244e").intern());
                if (telephonyManager != null) {
                    str = telephonyManager.getDeviceId();
                }
            } catch (Exception unused) {
            }
        }
        if (g.m5181a(str)) {
            str = b();
        }
        if (g.m5181a(str)) {
            str = b(context);
        }
        return g.m5181a(str) ? a() : str;
    }
}
