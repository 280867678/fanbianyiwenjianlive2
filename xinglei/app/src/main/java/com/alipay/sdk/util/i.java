package com.alipay.sdk.util;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.app.statistic.c;
import com.alipay.sdk.sys.a;

/* loaded from: classes.dex */
public class i {
    public static final String a = "pref_trade_token";
    public static final String b = ";";
    public static final String c = "result={";
    public static final String d = "}";
    public static final String e = "trade_token=\"";
    public static final String f = "\"";
    public static final String g = "trade_token=";

    public static void a(a aVar, Context context, String str) {
        try {
            String a2 = a(str);
            c.a(com.alipay.sdk.cons.a.x, "trade token: " + a2);
            if (!TextUtils.isEmpty(a2)) {
                j.a(aVar, context, a, a2);
            }
        } catch (Throwable th) {
            com.alipay.sdk.app.statistic.a.a(aVar, c.b, c.B, th);
            c.a(th);
        }
    }

    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] split = str.split(b);
        String str2 = null;
        for (int i = 0; i < split.length; i++) {
            if (split[i].startsWith(c) && split[i].endsWith(d)) {
                String[] split2 = split[i].substring(8, split[i].length() - 1).split(a.b);
                int i2 = 0;
                while (true) {
                    if (i2 >= split2.length) {
                        break;
                    } else if (split2[i2].startsWith(e) && split2[i2].endsWith("\"")) {
                        str2 = split2[i2].substring(13, split2[i2].length() - 1);
                        break;
                    } else if (split2[i2].startsWith(g)) {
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

    public static String a(a aVar, Context context) {
        String b2 = j.b(aVar, context, a, "");
        c.a(com.alipay.sdk.cons.a.x, "get trade token: " + b2);
        return b2;
    }
}
