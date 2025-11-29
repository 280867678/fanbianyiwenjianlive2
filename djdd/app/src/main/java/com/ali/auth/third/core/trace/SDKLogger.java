package com.ali.auth.third.core.trace;

import android.content.Context;
import android.util.Log;
import com.ali.auth.third.core.config.ConfigManager;
import com.ali.auth.third.core.context.KernelContext;
import com.ali.auth.third.core.message.Message;
import com.pgl.sys.ces.out.ISdkLite;
import java.text.SimpleDateFormat;
import java.util.Date;

/* loaded from: classes.dex */
public class SDKLogger {
    private static String a() {
        return m191("\u1719").intern() + m191("ᝧ\u0ad6녈ﾚᜳં").intern() + b();
    }

    private static String b() {
        return new SimpleDateFormat(m191("ᝪ\u0ac6녜ﾆ\u173e\u0af2녨ￒ\u1777\u0adb넅ﾷ\u175bઅ녈ﾒᜩૌ녖\uffdfᝀ૬녶").intern()).format(new Date(System.currentTimeMillis()));
    }

    public static void d(String str, String str2) {
        try {
            if (isDebugEnabled()) {
                Log.d(m191("ᝒ\u0aca녑ﾗᝀ\u0afb녮ﾠ").intern() + str, str2 + a());
            }
        } catch (Throwable unused) {
        }
    }

    public static void d(String str, String str2, Throwable th) {
        try {
            if (isDebugEnabled()) {
                Log.d(m191("ᝒ\u0aca녑ﾗᝀ\u0afb녮ﾠ").intern() + str, str2 + a(), th);
            }
        } catch (Throwable unused) {
        }
    }

    public static void e(String str, String str2) {
        try {
            if (isDebugEnabled()) {
                Log.e(m191("ᝒ\u0aca녑ﾗᝀ\u0afb녮ﾠ").intern() + str, str2 + a());
            }
        } catch (Throwable unused) {
        }
    }

    public static void e(String str, String str2, Throwable th) {
        try {
            if (isDebugEnabled()) {
                Log.e(m191("ᝒ\u0aca녑ﾗᝀ\u0afb녮ﾠ").intern() + str, str2 + a(), th);
            }
        } catch (Throwable unused) {
        }
    }

    public static void i(String str, String str2) {
        try {
            if (isDebugEnabled()) {
                Log.i(m191("ᝒ\u0aca녑ﾗᝀ\u0afb녮ﾠ").intern() + str, str2 + a());
            }
        } catch (Throwable unused) {
        }
    }

    public static boolean isApkDebugable(Context context) {
        try {
            return (context.getApplicationInfo().flags & 2) != 0;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean isDebugEnabled() {
        return ConfigManager.DEBUG || isApkDebugable(KernelContext.getApplicationContext());
    }

    public static void log(String str, Message message) {
        log(str, message, null);
    }

    public static void log(String str, Message message, Throwable th) {
        if (isDebugEnabled()) {
            StringBuilder sb = new StringBuilder();
            String intern = m191("\u1739ક넏ￕ\u1739ક넏ￕ\u1739ક넏ￕ\u1739ક넏ￕ\u1739ક넏ￕ\u1739ક넏ￕ\u1739ક넏ￕ\u1739ક넏ￕ\u1739ક넏ￕ\u1739ક넏ￕ\u1739ક넏ￕ\u1739ક넏ￕ\u1739ક넏ￕ\u1739ક넏ￕ\u1739ક넏\ufff5").intern();
            sb.append(intern);
            sb.append(m191("舊腐츳蟾ᜳં넅").intern());
            sb.append(message.code);
            String intern2 = m191("\u1719").intern();
            sb.append(intern2);
            sb.append(m191("舊腐\udcad龐ᜳં넅").intern());
            sb.append(message.message);
            sb.append(intern2);
            sb.append(m191("黰嬌\uefdf瑑ᜳં넅").intern());
            sb.append(message.action);
            sb.append(intern2);
            if (th != null) {
                sb.append(m191("舊腐\ue923韷ᜳં넅").intern());
                sb.append(Log.getStackTraceString(th));
                sb.append(intern2);
            }
            sb.append(intern);
            String str2 = message.type;
            if (m191("\u1757").intern().equals(str2)) {
                d(str, sb.toString());
            } else if (m191("\u1756").intern().equals(str2)) {
                e(str, sb.toString());
            } else if (m191("ᝄ").intern().equals(str2)) {
                w(str, sb.toString());
            } else {
                i(str, sb.toString());
            }
        }
    }

    public static void w(String str, String str2) {
        try {
            if (isDebugEnabled()) {
                Log.w(m191("ᝒ\u0aca녑ﾗᝀ\u0afb녮ﾠ").intern() + str, str2 + a());
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ًٌٌٌٌٍٍٍََََُُُِِِّْْٟٕٜٜٖ٘ٚٝٞٗٓٝٔ٘٘ٚٗٗٞ  reason: not valid java name and contains not printable characters */
    private static int m190(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 796353836;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌَُُِِِّْْٖٖٖٕٟٕٗ٘ٓ٘ٓٙٝٝٙٗٗٙٗٝٙٚٚٗٛٓٛٙ  reason: not valid java name and contains not printable characters */
    private static String m191(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 5907));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 2751));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 45349));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }
}
