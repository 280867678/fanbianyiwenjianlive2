package p063c.p089d.p090a.p093l;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.text.TextUtils;
import java.math.BigDecimal;
import java.util.regex.Pattern;

/* renamed from: c.d.a.l.a0 */
/* loaded from: classes.dex */
public class C1465a0 {
    /* renamed from: a */
    public static boolean m21730a(String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!m21722i(str.charAt(i))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public static void m21729b(String str, Context context) {
        C1467b0.m21713e(context, "复制成功");
        ((ClipboardManager) context.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("text", str));
    }

    /* renamed from: c */
    public static void m21728c(String str, Context context) {
        ((ClipboardManager) context.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("text", str));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006c A[Catch: Exception -> 0x00a6, TryCatch #0 {Exception -> 0x00a6, blocks: (B:6:0x0005, B:9:0x0027, B:11:0x0066, B:13:0x006c, B:15:0x0074, B:16:0x0077, B:17:0x007b, B:19:0x0089, B:20:0x0091, B:21:0x009a, B:24:0x00a1, B:27:0x002f, B:29:0x0035, B:31:0x0041, B:32:0x003b, B:34:0x004c, B:36:0x0052, B:39:0x005c), top: B:5:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a1 A[Catch: Exception -> 0x00a6, TRY_LEAVE, TryCatch #0 {Exception -> 0x00a6, blocks: (B:6:0x0005, B:9:0x0027, B:11:0x0066, B:13:0x006c, B:15:0x0074, B:16:0x0077, B:17:0x007b, B:19:0x0089, B:20:0x0091, B:21:0x009a, B:24:0x00a1, B:27:0x002f, B:29:0x0035, B:31:0x0041, B:32:0x003b, B:34:0x004c, B:36:0x0052, B:39:0x005c), top: B:5:0x0005 }] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m21727d(int i) {
        String bigDecimal;
        String str;
        if (i == 0) {
            return "0";
        }
        try {
            StringBuffer stringBuffer = new StringBuffer();
            BigDecimal bigDecimal2 = new BigDecimal("10000");
            BigDecimal bigDecimal3 = new BigDecimal("100000000");
            BigDecimal bigDecimal4 = new BigDecimal(i);
            if (bigDecimal4.compareTo(bigDecimal2) != -1) {
                if ((bigDecimal4.compareTo(bigDecimal2) == 0 && bigDecimal4.compareTo(bigDecimal2) == 1) || bigDecimal4.compareTo(bigDecimal3) == -1) {
                    bigDecimal = bigDecimal4.divide(bigDecimal2).toString();
                    str = "万";
                } else {
                    if (bigDecimal4.compareTo(bigDecimal3) != 0) {
                        if (bigDecimal4.compareTo(bigDecimal3) == 1) {
                        }
                    }
                    bigDecimal = bigDecimal4.divide(bigDecimal3).toString();
                    str = "亿";
                }
                if (!"".equals(bigDecimal)) {
                    int indexOf = bigDecimal.indexOf(".");
                    if (indexOf == -1) {
                        stringBuffer.append(bigDecimal);
                    } else {
                        int i2 = indexOf + 1;
                        int i3 = i2 + 1;
                        if (!bigDecimal.substring(i2, i3).equals("0")) {
                            stringBuffer.append(bigDecimal.substring(0, i3));
                        } else {
                            stringBuffer.append(bigDecimal.substring(0, i2 - 1));
                        }
                    }
                    stringBuffer.append(str);
                }
                return stringBuffer.length() != 0 ? "0" : stringBuffer.toString();
            }
            stringBuffer.append(bigDecimal4.toString());
            bigDecimal = "";
            str = bigDecimal;
            if (!"".equals(bigDecimal)) {
            }
            if (stringBuffer.length() != 0) {
            }
        } catch (Exception e) {
            e.printStackTrace();
            return "0";
        }
    }

    /* renamed from: e */
    public static String m21726e(String str) {
        return str.substring(str.lastIndexOf(".") + 1);
    }

    /* renamed from: f */
    public static String m21725f(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < str.length(); i4++) {
            char charAt = str.charAt(i4);
            i2 = charAt < 128 ? i2 + 1 : i2 + 2;
            if (i == i2 || (charAt >= 128 && i + 1 == i2)) {
                i3 = i4;
            }
        }
        if (i2 <= i) {
            return str;
        }
        return str.substring(0, i3) + "...";
    }

    /* renamed from: g */
    public static boolean m21724g(String str) {
        return str.equals("缺少参数user_id") || str.equals("参数错误") || str.equals("fail");
    }

    /* renamed from: h */
    public static boolean m21723h(String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (Character.isDigit(str.charAt(i))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: i */
    private static boolean m21722i(char c) {
        return c == 0 || c == '\t' || c == '\n' || c == '\r' || (c >= ' ' && c <= 55295) || (c >= 57344 && c <= 65533);
    }

    /* renamed from: j */
    public static boolean m21721j(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return Pattern.compile(".*?(gif|jpeg|png|jpg|bmp|webp)").matcher(str).matches() || m21720k(str);
    }

    /* renamed from: k */
    public static boolean m21720k(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.contains(".gif") || str.contains(".jpeg") || str.contains(".png") || str.contains(".jpg") || str.contains(".bmp") || str.contains(".webp");
    }

    /* renamed from: l */
    public static boolean m21719l(String str) {
        return str.matches("[0-9]+");
    }

    /* renamed from: m */
    public static String m21718m(String str) {
        if (TextUtils.isEmpty(str) || str.length() != 11) {
            return str;
        }
        return str.substring(0, 3) + "****" + str.substring(str.length() - 4);
    }
}
