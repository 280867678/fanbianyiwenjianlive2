package com.alipay.sdk.util;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.sys.a;

/* loaded from: classes2.dex */
public class i {
    public static void a(a aVar, Context context, String str) {
        try {
            String a2 = a(str);
            c.a("mspl", "trade token: " + a2);
            if (!TextUtils.isEmpty(a2)) {
                j.a(aVar, context, "pref_trade_token", a2);
            }
        } catch (Throwable th) {
            com.alipay.sdk.app.statistic.a.a(aVar, "biz", "SaveTradeTokenError", th);
            c.a(th);
        }
    }

    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] split = str.split(";");
        String str2 = null;
        for (int i = 0; i < split.length; i++) {
            if (split[i].startsWith("result={") && split[i].endsWith("}")) {
                String[] split2 = split[i].substring(8, split[i].length() - 1).split("&");
                int i2 = 0;
                while (true) {
                    if (i2 >= split2.length) {
                        break;
                    } else if (split2[i2].startsWith("trade_token=\"") && split2[i2].endsWith("\"")) {
                        str2 = split2[i2].substring(13, split2[i2].length() - 1);
                        break;
                    } else if (split2[i2].startsWith("trade_token=")) {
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
        String b2 = j.b(aVar, context, "pref_trade_token", "");
        c.a("mspl", "get trade token: " + b2);
        return b2;
    }
}
