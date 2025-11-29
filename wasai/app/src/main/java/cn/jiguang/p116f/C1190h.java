package cn.jiguang.p116f;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import cn.jiguang.p097bc.C1037c;
import java.lang.reflect.InvocationTargetException;

/* renamed from: cn.jiguang.f.h */
/* loaded from: classes.dex */
public class C1190h {
    /* renamed from: a */
    public static int m19405a(Context context) {
        return m19403a(m19400c(context));
    }

    /* renamed from: a */
    private static int m19403a(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        if ("wifi".equals(str)) {
            return 1;
        }
        if ("2g".equals(str)) {
            return 2;
        }
        if ("3g".equals(str)) {
            return 3;
        }
        if ("4g".equals(str)) {
            return 4;
        }
        return "5g".equals(str) ? 5 : 0;
    }

    /* renamed from: a */
    public static String m19406a(int i) {
        C1037c.m20348a("TeleonyManagerUtils", "getRadioType - networkType:" + i);
        String str = (i == 4 || i == 7 || i == 5 || i == 6 || i == 12 || i == 14) ? "cdma" : i == 13 ? "lte" : "gsm";
        C1037c.m20348a("TeleonyManagerUtils", "getRadioType - radioType:" + str);
        return str;
    }

    /* renamed from: a */
    public static String m19404a(Context context, int i) {
        String c = m19400c(context);
        C1037c.m20348a("TeleonyManagerUtils", "getCurrentNetType - type:" + c);
        if (TextUtils.isEmpty(c)) {
            try {
                Object a = C1188f.m19428a((Class<?>) TelephonyManager.class, "getNetworkClass", new Object[]{Integer.valueOf(i)}, new Class[]{Integer.TYPE});
                if (((Integer) a).intValue() == 0) {
                    c = "unknown";
                } else if (((Integer) a).intValue() == 1) {
                    c = "2g";
                } else if (((Integer) a).intValue() == 2) {
                    c = "3g";
                } else if (((Integer) a).intValue() == 3) {
                    c = "4g";
                }
                C1037c.m20344c("TeleonyManagerUtils", "step2 - type:" + c);
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException | Exception unused) {
            }
        }
        return TextUtils.isEmpty(c) ? "unknown" : c;
    }

    /* renamed from: b */
    private static String m19402b(int i) {
        C1037c.m20348a("TeleonyManagerUtils", "getNetworkClass networkType:" + i);
        switch (i) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
                return "2g";
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
                return "3g";
            case 13:
                return "4g";
            default:
                switch (i) {
                    case 16:
                        return "2g";
                    case 17:
                        return "3g";
                    case 18:
                    case 19:
                        return "4g";
                    case 20:
                        return "5g";
                    default:
                        return "unknown";
                }
        }
    }

    /* renamed from: b */
    public static String m19401b(Context context) {
        try {
            return ((TelephonyManager) context.getSystemService("phone")).getNetworkOperator();
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: c */
    public static String m19400c(Context context) {
        String b;
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo == null) {
                return "unknown";
            }
            if (activeNetworkInfo.getType() == 1) {
                b = "wifi";
            } else if (activeNetworkInfo.getType() != 0) {
                return "unknown";
            } else {
                b = m19402b(activeNetworkInfo.getSubtype());
            }
            return b;
        } catch (Exception e) {
            e.printStackTrace();
            return "unknown";
        }
    }

    /* renamed from: d */
    public static int m19399d(Context context) {
        try {
            return m19403a(m19402b(((TelephonyManager) context.getSystemService("phone")).getNetworkType()));
        } catch (Throwable th) {
            C1037c.m20335i("TeleonyManagerUtils", "get getNetworkType error :" + th);
            return 0;
        }
    }
}
