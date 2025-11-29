package p063c.p258p.p259a.p260a;

import p063c.p258p.p259a.p264f.C3226b;
import p063c.p258p.p265b.p266a.p267a.C3236b;

/* renamed from: c.p.a.a.a */
/* loaded from: classes.dex */
public class C3205a {
    /* renamed from: a */
    public static C3206b m15882a(String str) {
        C3206b c3206b = new C3206b();
        if (str == null || str.length() != 24) {
            c3206b.m15881a(false);
        } else {
            try {
                byte[] m15797a = C3236b.m15797a(str, 2);
                if (m15797a.length == 18) {
                    byte[] bArr = new byte[4];
                    System.arraycopy(m15797a, 0, bArr, 0, 4);
                    byte b = m15797a[8];
                    try {
                        c3206b.m15881a(true);
                        c3206b.m15878d(C3226b.m15830a(bArr));
                        c3206b.m15877e(b);
                        return c3206b;
                    } catch (Exception unused) {
                    }
                }
            } catch (Exception unused2) {
                c3206b.m15881a(false);
                return c3206b;
            }
        }
        return c3206b;
    }
}
