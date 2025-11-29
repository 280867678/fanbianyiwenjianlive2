package com.alipay.sdk.util;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.app.statistic.C0944a;
import com.alipay.sdk.sys.C0978a;

/* renamed from: com.alipay.sdk.util.i */
public class C0993i {
    /* renamed from: a */
    public static void m1343a(C0978a aVar, Context context, String str) {
        try {
            String a = m1342a(str);
            C0986c.m1315a("mspl", "trade token: " + a);
            if (!TextUtils.isEmpty(a)) {
                C0994j.m1345a(aVar, context, "pref_trade_token", a);
            }
        } catch (Throwable th) {
            C0944a.m1108a(aVar, "biz", "SaveTradeTokenError", th);
            C0986c.m1317a(th);
        }
    }

    /* renamed from: a */
    public static String m1342a(String str) {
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

    /* renamed from: a */
    public static String m1341a(C0978a aVar, Context context) {
        String b = C0994j.m1346b(aVar, context, "pref_trade_token", "");
        C0986c.m1315a("mspl", "get trade token: " + b);
        return b;
    }
}
