package com.bytedance.sdk.openadsdk.utils;

import a.b.a.g0;
import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Collections;
import java.util.Locale;
import org.json.JSONObject;

/* compiled from: DeviceUtils.java */
/* loaded from: classes.dex */
public class i {
    @g0
    public static String a() {
        String a2 = a(m2478("裫䤪힢ﾑ袬").intern());
        if (TextUtils.isEmpty(a2)) {
            a2 = a(m2478("裹䤲\ud7abￏ").intern());
        }
        return TextUtils.isEmpty(a2) ? m2478("裘䤓ퟹﾲ裑䥼힚ﾾ袦䤂힇ￅ裎䤃ퟹﾬ裏").intern() : a2;
    }

    public static boolean b(Context context) {
        try {
            return (context.getResources().getConfiguration().uiMode & 15) == 4;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static int c(Context context) {
        if (b(context)) {
            return 3;
        }
        return a(context) ? 2 : 1;
    }

    public static JSONObject d(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(m2478("裵䤫\ud7a6ﾖ").intern(), com.bytedance.sdk.openadsdk.core.i.d(context));
            jSONObject.put(m2478("製䤨\ud7a7ﾍ裳䤯\ud7a7ﾠ裵䤢").intern(), com.bytedance.sdk.openadsdk.core.i.c(context));
            jSONObject.put(m2478("裩䤳\ud7aaﾛ").intern(), com.bytedance.sdk.openadsdk.core.i.e(context));
            jSONObject.put(m2478("裯䤵\ud7aaﾛ").intern(), com.bytedance.sdk.openadsdk.core.i.g(context));
            jSONObject.put(m2478("裫䤯\ud7a5ﾖ裃䤫힢ﾜ").intern(), com.bytedance.sdk.openadsdk.core.i.h(context));
            jSONObject.put(m2478("裵䤫ힰﾖ").intern(), com.bytedance.sdk.openadsdk.core.i.f(context));
            String intern = m2478("裬䤩ힴﾚ裮䤙\ud7acﾑ裃䤲\ud7aaﾒ裹").intern();
            jSONObject.put(intern, SystemClock.elapsedRealtime() + "");
            jSONObject.put(m2478("裮䤩\ud7aeﾠ裪䤣ힱﾌ裵䤩\ud7ad").intern(), aa.a());
            jSONObject.put(m2478("裯䤿ힰﾠ裿䤩\ud7aeﾏ裵䤪\ud7aaﾑ裻䤙ힷﾖ裱䤣").intern(), com.bytedance.sdk.openadsdk.core.i.b(context));
            jSONObject.put(m2478("裨䤿ힳﾚ").intern(), c(context));
            jSONObject.put(m2478("裳䤵").intern(), 1);
            String intern2 = m2478("裳䤵힜ﾉ裹䤴ힰﾖ裳䤨").intern();
            jSONObject.put(intern2, Build.VERSION.RELEASE + "");
            jSONObject.put(m2478("裪䤣\ud7adﾛ裳䤴").intern(), Build.MANUFACTURER);
            jSONObject.put(m2478("裱䤩\ud7a7ﾚ裰").intern(), Build.MODEL);
            jSONObject.put(m2478("裰䤧\ud7adﾘ裩䤧\ud7a4ﾚ").intern(), Locale.getDefault().getLanguage());
            jSONObject.put(m2478("裿䤩\ud7adﾑ裃䤲ힺﾏ裹").intern(), u.b(context));
            jSONObject.put(m2478("裱䤧힠").intern(), a());
            jSONObject.put(m2478("裯䤥ힱﾚ裹䤨힜ﾈ裵䤢ힷﾗ").intern(), ag.b(context));
            jSONObject.put(m2478("裯䤥ힱﾚ裹䤨힜ﾗ裹䤯\ud7a4ﾗ裨").intern(), ag.c(context));
            jSONObject.put(m2478("裳䤧\ud7aaﾛ").intern(), v.a());
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    /* renamed from: ًًٌٌٌٍٍٍٍََّْْْٟٕٕٕٜٖٕٖٖ٘ٚٓٛ٘ٓ٘٘ٞ٘ٓٞٔٙٝٝ  reason: not valid java name and contains not printable characters */
    private static int m2477(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1346838608);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌََُِِِِّّّْْٟٟٜٝٞٙٛٛٛٛٞٔٞ٘ٙٙٓ٘ٓٗٗٚٔٓٗ  reason: not valid java name and contains not printable characters */
    private static String m2478(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 34972));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 18758));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 55235));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @SuppressLint({"NewApi"})
    private static String a(String str) {
        try {
            for (NetworkInterface networkInterface : Collections.list(NetworkInterface.getNetworkInterfaces())) {
                if (str == null || networkInterface.getName().equalsIgnoreCase(str)) {
                    byte[] hardwareAddress = networkInterface.getHardwareAddress();
                    if (hardwareAddress == null) {
                        return "";
                    }
                    StringBuilder sb = new StringBuilder();
                    for (byte b2 : hardwareAddress) {
                        sb.append(String.format(m2478("袹䥶ퟱﾧ袦").intern(), Byte.valueOf(b2)));
                    }
                    if (sb.length() > 0) {
                        sb.deleteCharAt(sb.length() - 1);
                    }
                    return sb.toString();
                }
            }
        } catch (Throwable unused) {
        }
        return "";
    }

    public static String a(boolean z) {
        try {
            for (NetworkInterface networkInterface : Collections.list(NetworkInterface.getNetworkInterfaces())) {
                for (InetAddress inetAddress : Collections.list(networkInterface.getInetAddresses())) {
                    if (!inetAddress.isLoopbackAddress()) {
                        boolean z2 = inetAddress instanceof Inet4Address;
                        String upperCase = inetAddress.getHostAddress().toUpperCase();
                        if (z) {
                            if (z2) {
                                return upperCase;
                            }
                        } else if (!z2) {
                            int indexOf = upperCase.indexOf(37);
                            return indexOf < 0 ? upperCase : upperCase.substring(0, indexOf);
                        }
                    }
                }
            }
            return "";
        } catch (Throwable unused) {
            return "";
        }
    }

    public static boolean a(Context context) {
        try {
            return (context.getResources().getConfiguration().screenLayout & 15) >= 3;
        } catch (Throwable unused) {
            return false;
        }
    }
}
