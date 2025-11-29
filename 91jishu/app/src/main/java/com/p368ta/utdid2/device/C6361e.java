package com.p368ta.utdid2.device;

import p063c.p254o.p261b.p262a.p263a.C3206a;
import p063c.p254o.p261b.p262a.p263a.C3207b;
import p063c.p254o.p261b.p262a.p263a.C3214f;

/* renamed from: com.ta.utdid2.device.e */
/* loaded from: classes.dex */
class C6361e {
    /* renamed from: g */
    public String m4805g(String str) {
        return C3206a.m14811e(str);
    }

    /* renamed from: h */
    public String m4804h(String str) {
        String m14811e = C3206a.m14811e(str);
        if (!C3214f.m14793c(m14811e)) {
            try {
                return new String(C3207b.m14810a(m14811e, 0));
            } catch (IllegalArgumentException unused) {
            }
        }
        return null;
    }
}
