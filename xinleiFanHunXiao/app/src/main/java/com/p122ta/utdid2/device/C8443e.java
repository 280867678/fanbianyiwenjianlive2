package com.p122ta.utdid2.device;

import com.p122ta.utdid2.p123a.p124a.C8417a;
import com.p122ta.utdid2.p123a.p124a.C8418b;
import com.p122ta.utdid2.p123a.p124a.C8428g;

/* renamed from: com.ta.utdid2.device.e */
/* loaded from: classes12.dex */
public class C8443e {
    /* renamed from: d */
    public String m1203d(String str) {
        return C8417a.m1298b(str);
    }

    /* renamed from: e */
    public String m1202e(String str) {
        String b = C8417a.m1298b(str);
        if (!C8428g.m1283a(b)) {
            try {
                return new String(C8418b.decode(b, 0));
            } catch (IllegalArgumentException unused) {
            }
        }
        return null;
    }
}
