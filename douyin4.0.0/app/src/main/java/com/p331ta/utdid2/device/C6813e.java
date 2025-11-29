package com.p331ta.utdid2.device;

import com.p331ta.utdid2.p332a.p333a.C6787a;
import com.p331ta.utdid2.p332a.p333a.C6788b;
import com.p331ta.utdid2.p332a.p333a.C6798g;

/* renamed from: com.ta.utdid2.device.e */
/* loaded from: classes2.dex */
public class C6813e {
    /* renamed from: d */
    public String m4777d(String str) {
        return C6787a.m4872b(str);
    }

    /* renamed from: e */
    public String m4776e(String str) {
        String b = C6787a.m4872b(str);
        if (C6798g.m4857a(b)) {
            return null;
        }
        try {
            return new String(C6788b.decode(b, 0));
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }
}
