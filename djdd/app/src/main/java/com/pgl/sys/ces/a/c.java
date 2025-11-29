package com.pgl.sys.ces.a;

import android.annotation.SuppressLint;
import android.content.Context;
import android.telephony.TelephonyManager;
import com.pgl.sys.ces.out.ISdkLite;
import d.i.a.b.d;
import java.lang.reflect.Method;
import java.util.Locale;
import java.util.TimeZone;

/* loaded from: classes.dex */
public class c {
    public static String a() {
        String str;
        try {
            str = TimeZone.getDefault().getDisplayName(false, 0);
        } catch (Throwable unused) {
            str = null;
        }
        return str == null ? "" : str.trim();
    }

    @SuppressLint({"MissingPermission"})
    public static String a(Context context) {
        String str;
        try {
            str = ((TelephonyManager) context.getSystemService(m4592("玎\ua9fb爏ﾑ玛").intern())).getDeviceId();
        } catch (Throwable unused) {
            str = "";
        }
        return str == null ? "" : str.trim();
    }

    @SuppressLint({"MissingPermission"})
    public static String b(Context context) {
        String str;
        try {
            str = ((TelephonyManager) context.getSystemService(m4592("玎\ua9fb爏ﾑ玛").intern())).getSubscriberId();
        } catch (Throwable unused) {
            str = null;
        }
        return str == null ? "" : str.trim();
    }

    public static String c(Context context) {
        String str;
        try {
            Locale locale = context.getResources().getConfiguration().locale;
            str = locale.getLanguage() + m4592("玡").intern() + locale.getCountry();
        } catch (Throwable unused) {
            str = null;
        }
        return str == null ? "" : str.trim();
    }

    public static String d(Context context) {
        double d2;
        try {
            Class<?> cls = Class.forName(m4592("玝\ua9fc爍\uffd1玟\ua9fd爄ﾍ玑\ua9fa爄\uffd1玗\ua9fd爔ﾚ玌\ua9fd爁ﾓ珐\ua9fc爓\uffd1玮\ua9fc爗ﾚ玌꧃爒ﾐ玘\ua9fa爌ﾚ").intern());
            Object newInstance = cls.getConstructor(Context.class).newInstance(context);
            Method declaredMethod = cls.getDeclaredMethod(m4592("玙\ua9f6爔ﾾ玈\ua9f6爒ﾞ玙\ua9f6爰ﾐ玉\ua9f6爒").intern(), String.class);
            declaredMethod.setAccessible(true);
            d2 = ((Double) declaredMethod.invoke(newInstance, m4592("玜\ua9f2爔ﾋ玛\ua9e1爙\uffd1玝\ua9f2爐ﾞ玝\ua9fa爔ﾆ").intern())).doubleValue();
        } catch (Throwable unused) {
            d2 = 0.0d;
        }
        d.b(m4592("玝\ua9f2爐ﾞ玝\ua9fa爔ﾆ珞ꦩ牀").intern() + d2);
        return Integer.toString((int) d2);
    }

    /* renamed from: ًًٍٍٍٍٍََُُُِِِِّّْْٟٕٜٕٛٚٗٚٛٗٚٙٛٙٞٔ٘ٝٙٛ  reason: not valid java name and contains not printable characters */
    private static int m4591(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 681209256;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًٌَُُُِّّْْْْٜٕٕٜٞ٘ٛٝٗٚٗٗٞٙ٘٘ٔٙ٘ٔٙٛٛٗ  reason: not valid java name and contains not printable characters */
    private static String m4592(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 29694));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 43411));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 29280));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }
}
