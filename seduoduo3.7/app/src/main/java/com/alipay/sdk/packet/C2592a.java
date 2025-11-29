package com.alipay.sdk.packet;

import android.text.TextUtils;

/* renamed from: com.alipay.sdk.packet.a */
/* loaded from: classes.dex */
public class C2592a {
    /* renamed from: a */
    public static String m35562a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String[] split = str.split("&");
        if (split.length == 0) {
            return "";
        }
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        for (String str6 : split) {
            if (TextUtils.isEmpty(str2)) {
                str2 = m35561b(str6);
            }
            if (TextUtils.isEmpty(str3)) {
                str3 = m35560c(str6);
            }
            if (TextUtils.isEmpty(str4)) {
                str4 = m35559d(str6);
            }
            if (TextUtils.isEmpty(str5)) {
                str5 = m35557f(str6);
            }
        }
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(str2)) {
            sb.append("biz_type=" + str2 + ";");
        }
        if (!TextUtils.isEmpty(str3)) {
            sb.append("biz_no=" + str3 + ";");
        }
        if (!TextUtils.isEmpty(str4)) {
            sb.append("trade_no=" + str4 + ";");
        }
        if (!TextUtils.isEmpty(str5)) {
            sb.append("app_userid=" + str5 + ";");
        }
        String sb2 = sb.toString();
        return sb2.endsWith(";") ? sb2.substring(0, sb2.length() - 1) : sb2;
    }

    /* renamed from: b */
    public static String m35561b(String str) {
        if (!str.contains("biz_type")) {
            return null;
        }
        return m35558e(str);
    }

    /* renamed from: c */
    public static String m35560c(String str) {
        if (!str.contains("biz_no")) {
            return null;
        }
        return m35558e(str);
    }

    /* renamed from: d */
    public static String m35559d(String str) {
        if (!str.contains("trade_no") || str.startsWith("out_trade_no")) {
            return null;
        }
        return m35558e(str);
    }

    /* renamed from: e */
    public static String m35558e(String str) {
        String[] split = str.split("=");
        if (split.length <= 1) {
            return null;
        }
        String str2 = split[1];
        return str2.contains("\"") ? str2.replaceAll("\"", "") : str2;
    }

    /* renamed from: f */
    public static String m35557f(String str) {
        if (!str.contains("app_userid")) {
            return null;
        }
        return m35558e(str);
    }
}
