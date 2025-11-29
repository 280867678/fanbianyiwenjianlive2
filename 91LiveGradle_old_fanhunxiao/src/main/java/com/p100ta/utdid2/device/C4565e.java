package com.p100ta.utdid2.device;

import com.p100ta.utdid2.p101a.p102a.C4539a;
import com.p100ta.utdid2.p101a.p102a.C4540b;
import com.p100ta.utdid2.p101a.p102a.C4550g;

/* renamed from: com.ta.utdid2.device.e */
public class C4565e {
    /* renamed from: d */
    public String mo50731d(String str) {
        return C4539a.m2189b(str);
    }

    /* renamed from: e */
    public String mo50732e(String str) {
        String b = C4539a.m2189b(str);
        if (!C4550g.m2205a(b)) {
            try {
                return new String(C4540b.decode(b, 0));
            } catch (IllegalArgumentException unused) {
            }
        }
        return null;
    }
}
