package com.alipay.sdk.util;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.app.p079a.C2728a;
import com.alipay.sdk.app.p079a.C2734c;
import com.alipay.sdk.p078a.C2719a;
import com.alipay.sdk.p086g.C2773a;

/* renamed from: com.alipay.sdk.util.j */
/* loaded from: classes2.dex */
public class C2794j {

    /* renamed from: a */
    public static final String f5763a = "pref_trade_token";

    /* renamed from: b */
    public static final String f5764b = ";";

    /* renamed from: c */
    public static final String f5765c = "result={";

    /* renamed from: d */
    public static final String f5766d = "}";

    /* renamed from: e */
    public static final String f5767e = "trade_token=\"";

    /* renamed from: f */
    public static final String f5768f = "\"";

    /* renamed from: g */
    public static final String f5769g = "trade_token=";

    /* renamed from: a */
    public static void m66555a(C2773a aVar, Context context, String str) {
        try {
            String a = m66554a(str);
            C2788e.m66579a(C2719a.f5359x, "trade token: " + a);
            if (!TextUtils.isEmpty(a)) {
                C2795k.m66551a(aVar, context, f5763a, a);
            }
        } catch (Throwable th) {
            C2728a.m66835a(aVar, C2734c.f5493b, C2734c.f5449B, th);
            C2788e.m66577a(th);
        }
    }

    /* renamed from: a */
    public static String m66554a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] split = str.split(f5764b);
        String str2 = null;
        for (int i = 0; i < split.length; i++) {
            if (split[i].startsWith(f5765c) && split[i].endsWith(f5766d)) {
                String[] split2 = split[i].substring(8, split[i].length() - 1).split(C2773a.f5664b);
                int i2 = 0;
                while (true) {
                    if (i2 >= split2.length) {
                        break;
                    } else if (split2[i2].startsWith(f5767e) && split2[i2].endsWith("\"")) {
                        str2 = split2[i2].substring(13, split2[i2].length() - 1);
                        break;
                    } else if (split2[i2].startsWith(f5769g)) {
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
    public static String m66556a(C2773a aVar, Context context) {
        String b = C2795k.m66549b(aVar, context, f5763a, "");
        C2788e.m66579a(C2719a.f5359x, "get trade token: " + b);
        return b;
    }
}
