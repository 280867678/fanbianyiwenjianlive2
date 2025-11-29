package com.p401ta.utdid2.device;

import android.content.Context;
import com.p401ta.utdid2.p402a.p403a.C3826f;

/* renamed from: com.ta.utdid2.device.UTDevice */
/* loaded from: classes.dex */
public class UTDevice {
    @Deprecated
    public static String getUtdid(Context context) {
        return m6351a(context);
    }

    @Deprecated
    public static String getUtdidForUpdate(Context context) {
        return m6350b(context);
    }

    /* renamed from: a */
    private static String m6351a(Context context) {
        C3837a b = C3838b.m6342b(context);
        return (b == null || C3826f.isEmpty(b.getUtdid())) ? "ffffffffffffffffffffffff" : b.getUtdid();
    }

    /* renamed from: b */
    private static String m6350b(Context context) {
        String d = C3839c.m6341a(context).m6335d();
        return (d == null || C3826f.isEmpty(d)) ? "ffffffffffffffffffffffff" : d;
    }
}
