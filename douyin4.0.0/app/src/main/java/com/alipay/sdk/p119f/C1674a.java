package com.alipay.sdk.p119f;

import android.text.TextUtils;
import com.alipay.sdk.app.p114a.C1654b;
import com.alipay.sdk.p121g.C1685a;
import com.alipay.sdk.util.C1705g;

/* renamed from: com.alipay.sdk.f.a */
/* loaded from: classes.dex */
public class C1674a {
    /* renamed from: a */
    public static String m32664a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String[] split = str.split(C1685a.f11438b);
        if (split.length == 0) {
            return "";
        }
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        for (String str6 : split) {
            if (TextUtils.isEmpty(str2)) {
                str2 = m32663b(str6);
            }
            if (TextUtils.isEmpty(str3)) {
                str3 = m32662c(str6);
            }
            if (TextUtils.isEmpty(str4)) {
                str4 = m32661d(str6);
            }
            if (TextUtils.isEmpty(str5)) {
                str5 = m32659f(str6);
            }
        }
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(str2)) {
            sb.append("biz_type=" + str2 + C1705g.f11536b);
        }
        if (!TextUtils.isEmpty(str3)) {
            sb.append("biz_no=" + str3 + C1705g.f11536b);
        }
        if (!TextUtils.isEmpty(str4)) {
            sb.append("trade_no=" + str4 + C1705g.f11536b);
        }
        if (!TextUtils.isEmpty(str5)) {
            sb.append("app_userid=" + str5 + C1705g.f11536b);
        }
        String sb2 = sb.toString();
        return sb2.endsWith(C1705g.f11536b) ? sb2.substring(0, sb2.length() - 1) : sb2;
    }

    /* renamed from: b */
    private static String m32663b(String str) {
        if (!str.contains("biz_type")) {
            return null;
        }
        return m32660e(str);
    }

    /* renamed from: c */
    private static String m32662c(String str) {
        if (!str.contains("biz_no")) {
            return null;
        }
        return m32660e(str);
    }

    /* renamed from: d */
    private static String m32661d(String str) {
        if (!str.contains(C1654b.f11262ar) || str.startsWith(C1654b.f11261aq)) {
            return null;
        }
        return m32660e(str);
    }

    /* renamed from: e */
    private static String m32660e(String str) {
        String[] split = str.split("=");
        if (split.length <= 1) {
            return null;
        }
        String str2 = split[1];
        return str2.contains("\"") ? str2.replaceAll("\"", "") : str2;
    }

    /* renamed from: f */
    private static String m32659f(String str) {
        if (!str.contains("app_userid")) {
            return null;
        }
        return m32660e(str);
    }
}
