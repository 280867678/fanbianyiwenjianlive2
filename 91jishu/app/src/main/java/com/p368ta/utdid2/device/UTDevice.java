package com.p368ta.utdid2.device;

import android.content.Context;
import p063c.p254o.p255a.C3178b;

/* renamed from: com.ta.utdid2.device.UTDevice */
/* loaded from: classes.dex */
public class UTDevice {
    @Deprecated
    public static String getUtdid(Context context) {
        if (context == null) {
            return "ffffffffffffffffffffffff";
        }
        C3178b.m14888b().m14885e(context);
        return C6347a.m4828a().getUtdid(context);
    }
}
