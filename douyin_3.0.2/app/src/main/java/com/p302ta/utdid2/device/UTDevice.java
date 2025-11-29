package com.p302ta.utdid2.device;

import android.content.Context;
import com.p302ta.utdid2.p303a.p304a.C5726g;

/* renamed from: com.ta.utdid2.device.UTDevice */
/* loaded from: classes2.dex */
public class UTDevice {
    @Deprecated
    public static String getUtdid(Context context) {
        return m4892d(context);
    }

    @Deprecated
    public static String getUtdidForUpdate(Context context) {
        return m4891e(context);
    }

    /* renamed from: d */
    private static String m4892d(Context context) {
        C5737a b = C5738b.m4879b(context);
        return (b == null || C5726g.m4941a(b.m4882f())) ? "ffffffffffffffffffffffff" : b.m4882f();
    }

    /* renamed from: e */
    private static String m4891e(Context context) {
        String h = C5739c.m4878a(context).m4869h();
        return (h == null || C5726g.m4941a(h)) ? "ffffffffffffffffffffffff" : h;
    }
}
