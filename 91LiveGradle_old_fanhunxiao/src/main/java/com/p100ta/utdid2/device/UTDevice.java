package com.p100ta.utdid2.device;

import android.content.Context;
import com.p100ta.utdid2.p101a.p102a.C4550g;

/* renamed from: com.ta.utdid2.device.UTDevice */
public class UTDevice {
    @Deprecated
    public static String getUtdid(Context context) {
        return m2263d(context);
    }

    @Deprecated
    public static String getUtdidForUpdate(Context context) {
        return m2264e(context);
    }

    /* renamed from: d */
    private static String m2263d(Context context) {
        C4561a b = C4562b.m2276b(context);
        return (b == null || C4550g.m2205a(b.mo50722f())) ? "ffffffffffffffffffffffff" : b.mo50722f();
    }

    /* renamed from: e */
    private static String m2264e(Context context) {
        String h = C4563c.m2277a(context).mo50726h();
        return (h == null || C4550g.m2205a(h)) ? "ffffffffffffffffffffffff" : h;
    }
}
