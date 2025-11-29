package com.p122ta.utdid2.device;

import com.p122ta.utdid2.p123a.p124a.C8423a;
import com.p122ta.utdid2.p123a.p124a.C8424b;
import com.p122ta.utdid2.p123a.p124a.C8434g;

/* renamed from: com.ta.utdid2.device.e */
/* loaded from: classes9.dex */
public class C8449e {
    /* renamed from: d */
    public String m1076d(String str) {
        return C8423a.m1171b(str);
    }

    /* renamed from: e */
    public String m1075e(String str) {
        String b = C8423a.m1171b(str);
        if (!C8434g.m1156a(b)) {
            try {
                return new String(C8424b.decode(b, 0));
            } catch (IllegalArgumentException unused) {
            }
        }
        return null;
    }
}
