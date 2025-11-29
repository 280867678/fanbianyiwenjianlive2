package com.alipay.sdk.p084f;

import android.text.TextUtils;
import com.alipay.sdk.app.p079a.C2734c;
import com.alipay.sdk.p086g.C2773a;
import com.alipay.sdk.util.C2794j;

/* renamed from: com.alipay.sdk.f.a */
/* loaded from: classes2.dex */
public class C2762a {
    /* renamed from: a */
    public static String m66712a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String[] split = str.split(C2773a.f5664b);
        if (split.length == 0) {
            return "";
        }
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        for (String str6 : split) {
            if (TextUtils.isEmpty(str2)) {
                str2 = m66711b(str6);
            }
            if (TextUtils.isEmpty(str3)) {
                str3 = m66710c(str6);
            }
            if (TextUtils.isEmpty(str4)) {
                str4 = m66709d(str6);
            }
            if (TextUtils.isEmpty(str5)) {
                str5 = m66707f(str6);
            }
        }
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(str2)) {
            sb.append("biz_type=" + str2 + C2794j.f5764b);
        }
        if (!TextUtils.isEmpty(str3)) {
            sb.append("biz_no=" + str3 + C2794j.f5764b);
        }
        if (!TextUtils.isEmpty(str4)) {
            sb.append("trade_no=" + str4 + C2794j.f5764b);
        }
        if (!TextUtils.isEmpty(str5)) {
            sb.append("app_userid=" + str5 + C2794j.f5764b);
        }
        String sb2 = sb.toString();
        return sb2.endsWith(C2794j.f5764b) ? sb2.substring(0, sb2.length() - 1) : sb2;
    }

    /* renamed from: b */
    private static String m66711b(String str) {
        if (!str.contains("biz_type")) {
            return null;
        }
        return m66708e(str);
    }

    /* renamed from: c */
    private static String m66710c(String str) {
        if (!str.contains("biz_no")) {
            return null;
        }
        return m66708e(str);
    }

    /* renamed from: d */
    private static String m66709d(String str) {
        if (!str.contains(C2734c.f5490ap) || str.startsWith(C2734c.f5489ao)) {
            return null;
        }
        return m66708e(str);
    }

    /* renamed from: e */
    private static String m66708e(String str) {
        String[] split = str.split("=");
        if (split.length <= 1) {
            return null;
        }
        String str2 = split[1];
        return str2.contains("\"") ? str2.replaceAll("\"", "") : str2;
    }

    /* renamed from: f */
    private static String m66707f(String str) {
        if (!str.contains("app_userid")) {
            return null;
        }
        return m66708e(str);
    }
}
