package com.p302ta.utdid2.device;

import com.p302ta.utdid2.p303a.p304a.C5715a;
import com.p302ta.utdid2.p303a.p304a.C5716b;
import com.p302ta.utdid2.p303a.p304a.C5726g;

/* renamed from: com.ta.utdid2.device.e */
/* loaded from: classes2.dex */
public class C5741e {
    /* renamed from: d */
    public String m4861d(String str) {
        return C5715a.m4956b(str);
    }

    /* renamed from: e */
    public String m4860e(String str) {
        String b = C5715a.m4956b(str);
        if (C5726g.m4941a(b)) {
            return null;
        }
        try {
            return new String(C5716b.decode(b, 0));
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }
}
