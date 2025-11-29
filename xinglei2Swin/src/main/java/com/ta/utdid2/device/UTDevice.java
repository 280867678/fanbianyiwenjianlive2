package com.ta.utdid2.device;

import android.content.Context;
import com.ta.utdid2.a.a.g;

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
        context = b.b(context);
        if (context != null) {
            if (!g.a(context.f())) {
                return context.f();
            }
        }
        return "ffffffffffffffffffffffff";
    }

    private static String e(Context context) {
        String h = c.a(context).h();
        return (h == null || g.a(h)) ? "ffffffffffffffffffffffff" : h;
    }
}
