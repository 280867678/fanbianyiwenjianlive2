package com.p369ta.utdid2.device;

import p063c.p254o.p261b.p262a.p263a.C3188a;
import p063c.p254o.p261b.p262a.p263a.C3189b;
import p063c.p254o.p261b.p262a.p263a.C3196f;

/* renamed from: com.ta.utdid2.device.e */
/* loaded from: classes.dex */
class C6334e {
    /* renamed from: g */
    public String mo23251g(String str) {
        return C3188a.m14969e(str);
    }

    /* renamed from: h */
    public String mo23252h(String str) {
        String m14969e = C3188a.m14969e(str);
        if (!C3196f.m14987c(m14969e)) {
            try {
                return new String(C3189b.m14970a(m14969e, 0));
            } catch (IllegalArgumentException unused) {
            }
        }
        return null;
    }
}
