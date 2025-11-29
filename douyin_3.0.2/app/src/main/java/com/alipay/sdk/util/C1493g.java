package com.alipay.sdk.util;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.app.p107a.C1436a;
import com.alipay.sdk.app.p107a.C1442b;
import com.alipay.sdk.p106a.C1422a;
import com.alipay.sdk.p114g.C1473a;

/* renamed from: com.alipay.sdk.util.g */
/* loaded from: classes.dex */
public class C1493g {

    /* renamed from: a */
    public static final String f10005a = "pref_trade_token";

    /* renamed from: b */
    public static final String f10006b = ";";

    /* renamed from: c */
    public static final String f10007c = "result={";

    /* renamed from: d */
    public static final String f10008d = "}";

    /* renamed from: e */
    public static final String f10009e = "trade_token=\"";

    /* renamed from: f */
    public static final String f10010f = "\"";

    /* renamed from: g */
    public static final String f10011g = "trade_token=";

    /* renamed from: a */
    public static void m28666a(C1473a aVar, Context context, String str) {
        try {
            String a = m28665a(str);
            C1487e.m28691a(C1422a.f9587x, "trade token: " + a);
            if (!TextUtils.isEmpty(a)) {
                C1494h.m28662a(aVar, context, f10005a, a);
            }
        } catch (Throwable th) {
            C1436a.m28941a(aVar, C1442b.f9735b, C1442b.f9690C, th);
            C1487e.m28689a(th);
        }
    }

    /* renamed from: a */
    public static String m28665a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] split = str.split(f10006b);
        String str2 = null;
        for (int i = 0; i < split.length; i++) {
            if (split[i].startsWith(f10007c) && split[i].endsWith(f10008d)) {
                String[] split2 = split[i].substring(8, split[i].length() - 1).split(C1473a.f9908b);
                int i2 = 0;
                while (true) {
                    if (i2 >= split2.length) {
                        break;
                    } else if (split2[i2].startsWith(f10009e) && split2[i2].endsWith("\"")) {
                        str2 = split2[i2].substring(13, split2[i2].length() - 1);
                        break;
                    } else if (split2[i2].startsWith(f10011g)) {
                        str2 = split2[i2].substring(12);
                        break;
                    } else {
                        i2++;
                    }
                }
            }
        }
        return str2;
    }

    /* renamed from: a */
    public static String m28667a(C1473a aVar, Context context) {
        String b = C1494h.m28660b(aVar, context, f10005a, "");
        C1487e.m28691a(C1422a.f9587x, "get trade token: " + b);
        return b;
    }
}
