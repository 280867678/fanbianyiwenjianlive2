package p063c.p254o.p255a.p256a;

import p063c.p254o.p255a.p260f.C3197b;
import p063c.p254o.p261b.p262a.p263a.C3207b;

/* renamed from: c.o.a.a.a */
/* loaded from: classes.dex */
public class C3176a {
    /* renamed from: a */
    public static C3177b m14895a(String str) {
        C3177b c3177b = new C3177b();
        if (str == null || str.length() != 24) {
            c3177b.m14894a(false);
        } else {
            try {
                byte[] m14810a = C3207b.m14810a(str, 2);
                if (m14810a.length == 18) {
                    byte[] bArr = new byte[4];
                    System.arraycopy(m14810a, 0, bArr, 0, 4);
                    byte b = m14810a[8];
                    try {
                        c3177b.m14894a(true);
                        c3177b.m14891d(C3197b.m14843a(bArr));
                        c3177b.m14890e(b);
                        return c3177b;
                    } catch (Exception unused) {
                    }
                }
            } catch (Exception unused2) {
                c3177b.m14894a(false);
                return c3177b;
            }
        }
        return c3177b;
    }
}
