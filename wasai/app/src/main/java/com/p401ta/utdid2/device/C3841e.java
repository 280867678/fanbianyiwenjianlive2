package com.p401ta.utdid2.device;

import com.p401ta.utdid2.p402a.p403a.C3816a;
import com.p401ta.utdid2.p402a.p403a.C3817b;
import com.p401ta.utdid2.p402a.p403a.C3826f;

/* renamed from: com.ta.utdid2.device.e */
/* loaded from: classes.dex */
public class C3841e {
    /* renamed from: d */
    public String m6324d(String str) {
        return C3816a.m6405b(str);
    }

    /* renamed from: e */
    public String m6323e(String str) {
        String b = C3816a.m6405b(str);
        if (C3826f.isEmpty(b)) {
            return null;
        }
        try {
            return new String(C3817b.decode(b, 0));
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }
}
