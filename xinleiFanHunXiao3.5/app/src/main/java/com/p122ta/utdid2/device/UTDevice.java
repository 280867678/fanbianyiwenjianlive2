package com.p122ta.utdid2.device;

import android.content.Context;
import com.p122ta.utdid2.p123a.p124a.C8434g;

/* renamed from: com.ta.utdid2.device.UTDevice */
/* loaded from: classes9.dex */
public class UTDevice {
    @Deprecated
    public static String getUtdid(Context context) {
        return m1107d(context);
    }

    @Deprecated
    public static String getUtdidForUpdate(Context context) {
        return m1106e(context);
    }

    /* renamed from: d */
    private static String m1107d(Context context) {
        C8445a b = C8446b.m1094b(context);
        return (b == null || C8434g.m1156a(b.m1097f())) ? "ffffffffffffffffffffffff" : b.m1097f();
    }

    /* renamed from: e */
    private static String m1106e(Context context) {
        String h = C8447c.m1093a(context).m1084h();
        return (h == null || C8434g.m1156a(h)) ? "ffffffffffffffffffffffff" : h;
    }
}
