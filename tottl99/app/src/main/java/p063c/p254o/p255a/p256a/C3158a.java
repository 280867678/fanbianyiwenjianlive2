package p063c.p254o.p255a.p256a;

import p063c.p254o.p255a.p260f.C3179b;
import p063c.p254o.p261b.p262a.p263a.C3189b;

/* renamed from: c.o.a.a.a */
/* loaded from: classes.dex */
public class C3158a {
    /* renamed from: a */
    public static C3159b m14883a(String str) {
        C3159b c3159b = new C3159b();
        if (str == null || str.length() != 24) {
            c3159b.mo10635a(false);
        } else {
            try {
                byte[] m14970a = C3189b.m14970a(str, 2);
                if (m14970a.length == 18) {
                    byte[] bArr = new byte[4];
                    System.arraycopy(m14970a, 0, bArr, 0, 4);
                    byte b = m14970a[8];
                    try {
                        c3159b.mo10635a(true);
                        c3159b.mo10638d(C3179b.m14937a(bArr));
                        c3159b.mo10639e(b);
                        return c3159b;
                    } catch (Exception unused) {
                    }
                }
            } catch (Exception unused2) {
                c3159b.mo10635a(false);
                return c3159b;
            }
        }
        return c3159b;
    }
}
