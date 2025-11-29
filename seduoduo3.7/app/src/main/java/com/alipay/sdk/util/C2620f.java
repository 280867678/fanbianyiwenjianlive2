package com.alipay.sdk.util;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.app.statistic.C2568a;
import com.alipay.sdk.sys.C2605a;

/* renamed from: com.alipay.sdk.util.f */
/* loaded from: classes.dex */
public class C2620f {
    /* renamed from: a */
    public static void m35440a(C2605a aVar, Context context, String str) {
        try {
            String a = m35439a(str);
            C2613c.m35468a("mspl", "trade token: " + a);
            if (!TextUtils.isEmpty(a)) {
                C2621g.m35437a(aVar, context, "pref_trade_token", a);
            }
        } catch (Throwable th) {
            C2568a.m35664a(aVar, "biz", "SaveTradeTokenError", th);
            C2613c.m35466a(th);
        }
    }

    /* renamed from: a */
    public static String m35439a(String str) {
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
    public static String m35441a(C2605a aVar, Context context) {
        String b = C2621g.m35436b(aVar, context, "pref_trade_token", "");
        C2613c.m35468a("mspl", "get trade token: " + b);
        return b;
    }
}
