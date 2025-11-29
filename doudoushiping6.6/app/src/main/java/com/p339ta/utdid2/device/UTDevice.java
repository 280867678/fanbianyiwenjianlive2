package com.p339ta.utdid2.device;

import android.content.Context;
import com.p339ta.utdid2.p340a.p341a.C12087g;

/* renamed from: com.ta.utdid2.device.UTDevice */
/* loaded from: classes3.dex */
public class UTDevice {
    @Deprecated
    public static String getUtdid(Context context) {
        return m31404d(context);
    }

    @Deprecated
    public static String getUtdidForUpdate(Context context) {
        return m31403e(context);
    }

    /* renamed from: d */
    private static String m31404d(Context context) {
        C12098a b = C12099b.m31391b(context);
        return (b == null || C12087g.m31453a(b.m31394f())) ? "ffffffffffffffffffffffff" : b.m31394f();
    }

    /* renamed from: e */
    private static String m31403e(Context context) {
        String h = C12100c.m31390a(context).m31381h();
        return (h == null || C12087g.m31453a(h)) ? "ffffffffffffffffffffffff" : h;
    }
}
