package com.p368ta.utdid2.device;

import p063c.p254o.p255a.p259e.C3188a;
import p063c.p254o.p255a.p260f.C3205h;

/* renamed from: com.ta.utdid2.device.f */
/* loaded from: classes.dex */
public class C6362f {
    /* renamed from: a */
    public static boolean m4803a(C3188a c3188a) {
        String str = "";
        try {
            str = new String(c3188a.f13216d, "UTF-8");
        } catch (Exception e) {
            C3205h.m14821e(str, e);
        }
        if (C3188a.m14869a(str, c3188a.f13215c)) {
            return C6352b.m4822b(C6352b.m4823a(str).f25587e);
        }
        return false;
    }
}
