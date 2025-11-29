package com.alipay.sdk.util;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.app.statistic.c;
import com.alipay.sdk.sys.a;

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
            str = a(str);
            String str2 = com.alipay.sdk.cons.a.x;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("trade token: ");
            stringBuilder.append(str);
            c.a(str2, stringBuilder.toString());
            if (!TextUtils.isEmpty(str)) {
                j.a(aVar, context, a, str);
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
        str = str.split(b);
        String str2 = null;
        int i = 0;
        while (i < str.length) {
            if (str[i].startsWith(c) && str[i].endsWith(d)) {
                String[] split = str[i].substring(8, str[i].length() - 1).split(a.b);
                int i2 = 0;
                while (i2 < split.length) {
                    if (split[i2].startsWith(e) && split[i2].endsWith("\"")) {
                        str2 = split[i2].substring(13, split[i2].length() - 1);
                        break;
                    } else if (split[i2].startsWith(g)) {
                        str2 = split[i2].substring(12);
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            i++;
        }
        return str2;
    }

    public static String a(a aVar, Context context) {
        aVar = j.b(aVar, context, a, "");
        context = new StringBuilder();
        context.append("get trade token: ");
        context.append(aVar);
        c.a(com.alipay.sdk.cons.a.x, context.toString());
        return aVar;
    }
}
