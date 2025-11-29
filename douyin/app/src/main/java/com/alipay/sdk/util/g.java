package com.alipay.sdk.util;

import android.content.Context;
import android.text.TextUtils;
import c.a.b.i.a;
import com.alipay.sdk.app.c.b;

/* loaded from: classes.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    public static final String f3192a = "pref_trade_token";

    /* renamed from: b  reason: collision with root package name */
    public static final String f3193b = ";";

    /* renamed from: c  reason: collision with root package name */
    public static final String f3194c = "result={";

    /* renamed from: d  reason: collision with root package name */
    public static final String f3195d = "}";
    public static final String e = "trade_token=\"";
    public static final String f = "\"";
    public static final String g = "trade_token=";

    public static void a(a aVar, Context context, String str) {
        try {
            String a2 = a(str);
            e.a(c.a.b.c.a.x, "trade token: " + a2);
            if (!TextUtils.isEmpty(a2)) {
                h.a(aVar, context, f3192a, a2);
            }
        } catch (Throwable th) {
            com.alipay.sdk.app.c.a.a(aVar, b.l, b.M, th);
            e.a(th);
        }
    }

    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] split = str.split(f3193b);
        String str2 = null;
        for (int i = 0; i < split.length; i++) {
            if (split[i].startsWith(f3194c) && split[i].endsWith(f3195d)) {
                String[] split2 = split[i].substring(8, split[i].length() - 1).split(a.k);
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
        String b2 = h.b(aVar, context, f3192a, "");
        e.a(c.a.b.c.a.x, "get trade token: " + b2);
        return b2;
    }
}
