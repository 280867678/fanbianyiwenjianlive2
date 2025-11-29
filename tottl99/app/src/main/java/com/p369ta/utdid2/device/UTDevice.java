package com.p369ta.utdid2.device;

import android.content.Context;
import p063c.p254o.p255a.C3160b;

/* renamed from: com.ta.utdid2.device.UTDevice */
/* loaded from: classes.dex */
public class UTDevice {
    @Deprecated
    public static String getUtdid(Context context) {
        if (context == null) {
            return "ffffffffffffffffffffffff";
        }
        C3160b.m14889b().mo10643e(context);
        return C6320a.m27256a().getUtdid(context);
    }
}
