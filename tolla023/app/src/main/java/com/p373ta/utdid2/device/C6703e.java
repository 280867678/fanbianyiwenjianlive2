package com.p373ta.utdid2.device;

import p063c.p258p.p265b.p266a.p267a.C3235a;
import p063c.p258p.p265b.p266a.p267a.C3236b;
import p063c.p258p.p265b.p266a.p267a.C3243f;

/* renamed from: com.ta.utdid2.device.e */
/* loaded from: classes.dex */
class C6703e {
    /* renamed from: g */
    public String m4934g(String str) {
        return C3235a.m15798e(str);
    }

    /* renamed from: h */
    public String m4933h(String str) {
        String m15798e = C3235a.m15798e(str);
        if (!C3243f.m15780c(m15798e)) {
            try {
                return new String(C3236b.m15797a(m15798e, 0));
            } catch (IllegalArgumentException unused) {
            }
        }
        return null;
    }
}
