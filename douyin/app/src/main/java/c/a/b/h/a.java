package c.a.b.h;

import android.text.TextUtils;
import com.alipay.sdk.app.c.b;
import com.alipay.sdk.util.g;

/* loaded from: classes.dex */
public class a {
    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String[] split = str.split(c.a.b.i.a.k);
        if (split.length == 0) {
            return "";
        }
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        for (String str6 : split) {
            if (TextUtils.isEmpty(str2)) {
                str2 = b(str6);
            }
            if (TextUtils.isEmpty(str3)) {
                str3 = c(str6);
            }
            if (TextUtils.isEmpty(str4)) {
                str4 = d(str6);
            }
            if (TextUtils.isEmpty(str5)) {
                str5 = f(str6);
            }
        }
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(str2)) {
            sb.append("biz_type=" + str2 + g.f3193b);
        }
        if (!TextUtils.isEmpty(str3)) {
            sb.append("biz_no=" + str3 + g.f3193b);
        }
        if (!TextUtils.isEmpty(str4)) {
            sb.append("trade_no=" + str4 + g.f3193b);
        }
        if (!TextUtils.isEmpty(str5)) {
            sb.append("app_userid=" + str5 + g.f3193b);
        }
        String sb2 = sb.toString();
        return sb2.endsWith(g.f3193b) ? sb2.substring(0, sb2.length() - 1) : sb2;
    }

    private static String b(String str) {
        if (!str.contains("biz_type")) {
            return null;
        }
        return e(str);
    }

    private static String c(String str) {
        if (!str.contains("biz_no")) {
            return null;
        }
        return e(str);
    }

    private static String d(String str) {
        if (!str.contains(b.B0) || str.startsWith(b.A0)) {
            return null;
        }
        return e(str);
    }

    private static String e(String str) {
        String[] split = str.split("=");
        if (split.length <= 1) {
            return null;
        }
        String str2 = split[1];
        return str2.contains("\"") ? str2.replaceAll("\"", "") : str2;
    }

    private static String f(String str) {
        if (!str.contains("app_userid")) {
            return null;
        }
        return e(str);
    }
}
