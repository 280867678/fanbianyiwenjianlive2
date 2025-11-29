package com.kwad.sdk.utils;

import android.content.Context;
import android.text.TextUtils;
import com.kwad.sdk.utils.y;

/* loaded from: classes6.dex */
public final class x {
    public static String a(Context context, String str, y.a aVar) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String b2 = y.b(context, y.a(str, aVar));
        String d = ao.d(context);
        if (!TextUtils.isEmpty(d)) {
            b2 = b2.replace("__MAC__", d).replace("__MAC2__", z.a(d)).replace("__MAC3__", z.a(d.replace(":", "")));
        }
        String b3 = ao.b(context);
        if (!TextUtils.isEmpty(b3)) {
            b2 = b2.replace("__IMEI__", b3).replace("__IMEI2__", z.a(b3)).replace("__IMEI3__", z.b(b3));
        }
        String a2 = ao.a();
        if (!TextUtils.isEmpty(a2)) {
            b2 = b2.replace("__OAID__", a2).replace("__OAID2__", z.a(a2));
        }
        String c = ao.c(context);
        if (!TextUtils.isEmpty(c)) {
            b2 = b2.replace("__ANDROIDID2__", z.a(c)).replace("__ANDROIDID3__", z.b(c)).replace("__ANDROIDID__", c);
        }
        return y.a(context, b2);
    }
}
