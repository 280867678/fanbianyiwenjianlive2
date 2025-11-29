package com.alipay.sdk.util;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.app.p114a.C1648a;
import com.alipay.sdk.app.p114a.C1654b;
import com.alipay.sdk.p113a.C1634a;
import com.alipay.sdk.p121g.C1685a;

/* renamed from: com.alipay.sdk.util.g */
/* loaded from: classes.dex */
public class C1705g {

    /* renamed from: a */
    public static final String f11535a = "pref_trade_token";

    /* renamed from: b */
    public static final String f11536b = ";";

    /* renamed from: c */
    public static final String f11537c = "result={";

    /* renamed from: d */
    public static final String f11538d = "}";

    /* renamed from: e */
    public static final String f11539e = "trade_token=\"";

    /* renamed from: f */
    public static final String f11540f = "\"";

    /* renamed from: g */
    public static final String f11541g = "trade_token=";

    /* renamed from: a */
    public static void m32510a(C1685a aVar, Context context, String str) {
        try {
            String a = m32509a(str);
            C1699e.m32535a(C1634a.f11117x, "trade token: " + a);
            if (!TextUtils.isEmpty(a)) {
                C1706h.m32506a(aVar, context, f11535a, a);
            }
        } catch (Throwable th) {
            C1648a.m32785a(aVar, C1654b.f11265b, C1654b.f11220C, th);
            C1699e.m32533a(th);
        }
    }

    /* renamed from: a */
    public static String m32509a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] split = str.split(f11536b);
        String str2 = null;
        for (int i = 0; i < split.length; i++) {
            if (split[i].startsWith(f11537c) && split[i].endsWith(f11538d)) {
                String[] split2 = split[i].substring(8, split[i].length() - 1).split(C1685a.f11438b);
                int i2 = 0;
                while (true) {
                    if (i2 >= split2.length) {
                        break;
                    } else if (split2[i2].startsWith(f11539e) && split2[i2].endsWith("\"")) {
                        str2 = split2[i2].substring(13, split2[i2].length() - 1);
                        break;
                    } else if (split2[i2].startsWith(f11541g)) {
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
    public static String m32511a(C1685a aVar, Context context) {
        String b = C1706h.m32504b(aVar, context, f11535a, "");
        C1699e.m32535a(C1634a.f11117x, "get trade token: " + b);
        return b;
    }
}
