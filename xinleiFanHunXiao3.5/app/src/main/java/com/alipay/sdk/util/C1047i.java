package com.alipay.sdk.util;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.app.statistic.C0994a;
import com.alipay.sdk.app.statistic.C1000c;
import com.alipay.sdk.cons.C1001a;
import com.alipay.sdk.sys.C1031a;

/* renamed from: com.alipay.sdk.util.i */
/* loaded from: classes.dex */
public class C1047i {

    /* renamed from: a */
    public static final String f648a = "pref_trade_token";

    /* renamed from: b */
    public static final String f649b = ";";

    /* renamed from: c */
    public static final String f650c = "result={";

    /* renamed from: d */
    public static final String f651d = "}";

    /* renamed from: e */
    public static final String f652e = "trade_token=\"";

    /* renamed from: f */
    public static final String f653f = "\"";

    /* renamed from: g */
    public static final String f654g = "trade_token=";

    /* renamed from: a */
    public static void m2006a(C1031a aVar, Context context, String str) {
        try {
            String a = m2005a(str);
            C1040c.m2033a(C1001a.f431x, "trade token: " + a);
            if (!TextUtils.isEmpty(a)) {
                C1048j.m2002a(aVar, context, f648a, a);
            }
        } catch (Throwable th) {
            C0994a.m2246a(aVar, C1000c.f373b, C1000c.f329B, th);
            C1040c.m2031a(th);
        }
    }

    /* renamed from: a */
    public static String m2005a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] split = str.split(f649b);
        String str2 = null;
        for (int i = 0; i < split.length; i++) {
            if (split[i].startsWith(f650c) && split[i].endsWith(f651d)) {
                String[] split2 = split[i].substring(8, split[i].length() - 1).split(C1031a.f565b);
                int i2 = 0;
                while (true) {
                    if (i2 >= split2.length) {
                        break;
                    } else if (split2[i2].startsWith(f652e) && split2[i2].endsWith("\"")) {
                        str2 = split2[i2].substring(13, split2[i2].length() - 1);
                        break;
                    } else if (split2[i2].startsWith(f654g)) {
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
    public static String m2007a(C1031a aVar, Context context) {
        String b = C1048j.m2000b(aVar, context, f648a, "");
        C1040c.m2033a(C1001a.f431x, "get trade token: " + b);
        return b;
    }
}
