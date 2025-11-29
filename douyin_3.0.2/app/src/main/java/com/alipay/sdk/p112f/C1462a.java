package com.alipay.sdk.p112f;

import android.text.TextUtils;
import com.alipay.sdk.app.p107a.C1442b;
import com.alipay.sdk.p114g.C1473a;
import com.alipay.sdk.util.C1493g;

/* renamed from: com.alipay.sdk.f.a */
/* loaded from: classes.dex */
public class C1462a {
    /* renamed from: a */
    public static String m28820a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String[] split = str.split(C1473a.f9908b);
        if (split.length == 0) {
            return "";
        }
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        for (String str6 : split) {
            if (TextUtils.isEmpty(str2)) {
                str2 = m28819b(str6);
            }
            if (TextUtils.isEmpty(str3)) {
                str3 = m28818c(str6);
            }
            if (TextUtils.isEmpty(str4)) {
                str4 = m28817d(str6);
            }
            if (TextUtils.isEmpty(str5)) {
                str5 = m28815f(str6);
            }
        }
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(str2)) {
            sb.append("biz_type=" + str2 + C1493g.f10006b);
        }
        if (!TextUtils.isEmpty(str3)) {
            sb.append("biz_no=" + str3 + C1493g.f10006b);
        }
        if (!TextUtils.isEmpty(str4)) {
            sb.append("trade_no=" + str4 + C1493g.f10006b);
        }
        if (!TextUtils.isEmpty(str5)) {
            sb.append("app_userid=" + str5 + C1493g.f10006b);
        }
        String sb2 = sb.toString();
        return sb2.endsWith(C1493g.f10006b) ? sb2.substring(0, sb2.length() - 1) : sb2;
    }

    /* renamed from: b */
    private static String m28819b(String str) {
        if (!str.contains("biz_type")) {
            return null;
        }
        return m28816e(str);
    }

    /* renamed from: c */
    private static String m28818c(String str) {
        if (!str.contains("biz_no")) {
            return null;
        }
        return m28816e(str);
    }

    /* renamed from: d */
    private static String m28817d(String str) {
        if (!str.contains(C1442b.f9732ar) || str.startsWith(C1442b.f9731aq)) {
            return null;
        }
        return m28816e(str);
    }

    /* renamed from: e */
    private static String m28816e(String str) {
        String[] split = str.split("=");
        if (split.length <= 1) {
            return null;
        }
        String str2 = split[1];
        return str2.contains("\"") ? str2.replaceAll("\"", "") : str2;
    }

    /* renamed from: f */
    private static String m28815f(String str) {
        if (!str.contains("app_userid")) {
            return null;
        }
        return m28816e(str);
    }
}
