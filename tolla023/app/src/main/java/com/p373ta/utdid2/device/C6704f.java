package com.p373ta.utdid2.device;

import p063c.p258p.p259a.p263e.C3217a;
import p063c.p258p.p259a.p264f.C3234h;

/* renamed from: com.ta.utdid2.device.f */
/* loaded from: classes.dex */
public class C6704f {
    /* renamed from: a */
    public static boolean m4932a(C3217a c3217a) {
        String str = "";
        try {
            str = new String(c3217a.f13271d, "UTF-8");
        } catch (Exception e) {
            C3234h.m15808e(str, e);
        }
        if (C3217a.m15856a(str, c3217a.f13270c)) {
            return C6694b.m4951b(C6694b.m4952a(str).f26345e);
        }
        return false;
    }
}
