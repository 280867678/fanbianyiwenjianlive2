package com.p339ta.utdid2.device;

import com.p339ta.utdid2.p340a.p341a.C12076a;
import com.p339ta.utdid2.p340a.p341a.C12077b;
import com.p339ta.utdid2.p340a.p341a.C12087g;

/* renamed from: com.ta.utdid2.device.e */
/* loaded from: classes5.dex */
public class C12102e {
    /* renamed from: d */
    public String m31373d(String str) {
        return C12076a.m31468b(str);
    }

    /* renamed from: e */
    public String m31372e(String str) {
        String b = C12076a.m31468b(str);
        if (!C12087g.m31453a(b)) {
            try {
                return new String(C12077b.decode(b, 0));
            } catch (IllegalArgumentException unused) {
            }
        }
        return null;
    }
}
