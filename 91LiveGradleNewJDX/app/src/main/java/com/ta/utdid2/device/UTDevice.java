package com.ta.utdid2.device;

import android.content.Context;
import com.ta.utdid2.a.a.g;

/* loaded from: classes3.dex */
public class UTDevice {
    @Deprecated
    public static String getUtdid(Context context) {
        return d(context);
    }

    @Deprecated
    public static String getUtdidForUpdate(Context context) {
        return e(context);
    }

    private static String d(Context context) {
        a b2 = b.b(context);
        return (b2 == null || g.m3a(b2.f())) ? "ffffffffffffffffffffffff" : b2.f();
    }

    private static String e(Context context) {
        String h = c.a(context).h();
        return (h == null || g.m3a(h)) ? "ffffffffffffffffffffffff" : h;
    }
}
