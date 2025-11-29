package com.p331ta.utdid2.device;

import android.content.Context;
import com.p331ta.utdid2.p332a.p333a.C6798g;

/* renamed from: com.ta.utdid2.device.UTDevice */
/* loaded from: classes2.dex */
public class UTDevice {
    @Deprecated
    public static String getUtdid(Context context) {
        return m4808d(context);
    }

    @Deprecated
    public static String getUtdidForUpdate(Context context) {
        return m4807e(context);
    }

    /* renamed from: d */
    private static String m4808d(Context context) {
        C6809a b = C6810b.m4795b(context);
        return (b == null || C6798g.m4857a(b.m4798f())) ? "ffffffffffffffffffffffff" : b.m4798f();
    }

    /* renamed from: e */
    private static String m4807e(Context context) {
        String h = C6811c.m4794a(context).m4785h();
        return (h == null || C6798g.m4857a(h)) ? "ffffffffffffffffffffffff" : h;
    }
}
