package com.p369ta.utdid2.device;

import p063c.p254o.p255a.p259e.C3170a;
import p063c.p254o.p255a.p260f.C3187h;

/* renamed from: com.ta.utdid2.device.f */
/* loaded from: classes.dex */
public class C6335f {
    /* renamed from: a */
    public static boolean m27288a(C3170a c3170a) {
        String str = "";
        try {
            str = new String(c3170a.f13210d, "UTF-8");
        } catch (Exception e) {
            C3187h.m14959e(str, e);
        }
        if (C3170a.m14911a(str, c3170a.f13209c)) {
            return C6325b.m27265b(C6325b.m27264a(str).f23430e);
        }
        return false;
    }
}
