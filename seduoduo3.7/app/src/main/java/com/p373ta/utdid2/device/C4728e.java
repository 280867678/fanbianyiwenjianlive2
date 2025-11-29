package com.p373ta.utdid2.device;

import com.p373ta.utdid2.p374a.p375a.C4702a;
import com.p373ta.utdid2.p374a.p375a.C4703b;
import com.p373ta.utdid2.p374a.p375a.C4713g;

/* renamed from: com.ta.utdid2.device.e */
/* loaded from: classes2.dex */
public class C4728e {
    /* renamed from: d */
    public String m8221d(String str) {
        return C4702a.m8316b(str);
    }

    /* renamed from: e */
    public String m8220e(String str) {
        String b = C4702a.m8316b(str);
        if (!C4713g.m8301a(b)) {
            try {
                return new String(C4703b.decode(b, 0));
            } catch (IllegalArgumentException unused) {
            }
        }
        return null;
    }
}
