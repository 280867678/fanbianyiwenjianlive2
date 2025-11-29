package com.p373ta.utdid2.device;

import android.content.Context;
import p063c.p258p.p259a.C3207b;

/* renamed from: com.ta.utdid2.device.UTDevice */
/* loaded from: classes.dex */
public class UTDevice {
    @Deprecated
    public static String getUtdid(Context context) {
        if (context == null) {
            return "ffffffffffffffffffffffff";
        }
        C3207b.m15875b().m15872e(context);
        return C6689a.m4957a().getUtdid(context);
    }
}
