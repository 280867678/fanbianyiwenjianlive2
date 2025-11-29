package com.alipay.sdk.packet;

import android.text.TextUtils;
import com.alipay.sdk.app.statistic.C1000c;
import com.alipay.sdk.sys.C1031a;
import com.alipay.sdk.util.C1047i;

/* renamed from: com.alipay.sdk.packet.a */
/* loaded from: classes.dex */
public class C1018a {
    /* renamed from: a */
    public static String m2145a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String[] split = str.split(C1031a.f565b);
        if (split.length == 0) {
            return "";
        }
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        for (String str6 : split) {
            if (TextUtils.isEmpty(str2)) {
                str2 = m2144b(str6);
            }
            if (TextUtils.isEmpty(str3)) {
                str3 = m2143c(str6);
            }
            if (TextUtils.isEmpty(str4)) {
                str4 = m2142d(str6);
            }
            if (TextUtils.isEmpty(str5)) {
                str5 = m2140f(str6);
            }
        }
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(str2)) {
            sb.append("biz_type=" + str2 + C1047i.f649b);
        }
        if (!TextUtils.isEmpty(str3)) {
            sb.append("biz_no=" + str3 + C1047i.f649b);
        }
        if (!TextUtils.isEmpty(str4)) {
            sb.append("trade_no=" + str4 + C1047i.f649b);
        }
        if (!TextUtils.isEmpty(str5)) {
            sb.append("app_userid=" + str5 + C1047i.f649b);
        }
        String sb2 = sb.toString();
        return sb2.endsWith(C1047i.f649b) ? sb2.substring(0, sb2.length() - 1) : sb2;
    }

    /* renamed from: b */
    private static String m2144b(String str) {
        if (!str.contains("biz_type")) {
            return null;
        }
        return m2141e(str);
    }

    /* renamed from: c */
    private static String m2143c(String str) {
        if (!str.contains("biz_no")) {
            return null;
        }
        return m2141e(str);
    }

    /* renamed from: d */
    private static String m2142d(String str) {
        if (!str.contains(C1000c.f370ap) || str.startsWith(C1000c.f369ao)) {
            return null;
        }
        return m2141e(str);
    }

    /* renamed from: e */
    private static String m2141e(String str) {
        String[] split = str.split("=");
        if (split.length <= 1) {
            return null;
        }
        String str2 = split[1];
        return str2.contains("\"") ? str2.replaceAll("\"", "") : str2;
    }

    /* renamed from: f */
    private static String m2140f(String str) {
        if (!str.contains("app_userid")) {
            return null;
        }
        return m2141e(str);
    }
}
