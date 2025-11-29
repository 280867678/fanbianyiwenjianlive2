package com.p122ta.utdid2.device;

import android.content.Context;
import com.p122ta.utdid2.p123a.p124a.C8428g;

/* renamed from: com.ta.utdid2.device.UTDevice */
/* loaded from: classes12.dex */
public class UTDevice {
    @Deprecated
    public static String getUtdid(Context context) {
        return m1234d(context);
    }

    @Deprecated
    public static String getUtdidForUpdate(Context context) {
        return m1233e(context);
    }

    /* renamed from: d */
    private static String m1234d(Context context) {
        C8439a b = C8440b.m1221b(context);
        return (b == null || C8428g.m1283a(b.m1224f())) ? "ffffffffffffffffffffffff" : b.m1224f();
    }

    /* renamed from: e */
    private static String m1233e(Context context) {
        String h = C8441c.m1220a(context).m1211h();
        return (h == null || C8428g.m1283a(h)) ? "ffffffffffffffffffffffff" : h;
    }
}
