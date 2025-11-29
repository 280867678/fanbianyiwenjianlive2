package com.p373ta.utdid2.device;

import android.content.Context;
import com.p373ta.utdid2.p374a.p375a.C4713g;

/* renamed from: com.ta.utdid2.device.UTDevice */
/* loaded from: classes2.dex */
public class UTDevice {
    /* renamed from: d */
    public static String m8252d(Context context) {
        C4724a b = C4725b.m8239b(context);
        return (b == null || C4713g.m8301a(b.m8242f())) ? "ffffffffffffffffffffffff" : b.m8242f();
    }

    /* renamed from: e */
    public static String m8251e(Context context) {
        String h = C4726c.m8238a(context).m8229h();
        return (h == null || C4713g.m8301a(h)) ? "ffffffffffffffffffffffff" : h;
    }

    @Deprecated
    public static String getUtdid(Context context) {
        return m8252d(context);
    }

    @Deprecated
    public static String getUtdidForUpdate(Context context) {
        return m8251e(context);
    }
}
