package p063c.p104h.p105a.p106a.p107b.p108b;

import android.text.TextUtils;
import java.io.IOException;
import p063c.p104h.p105a.p106a.p107b.p109c.C1534a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.h.a.a.b.b.e */
/* loaded from: classes.dex */
public class C1527e {

    /* renamed from: a */
    int f7010a;

    /* renamed from: b */
    int f7011b;

    /* renamed from: c */
    int f7012c;

    /* renamed from: d */
    int f7013d;

    /* renamed from: a */
    public static int m7640a(String str) {
        if (TextUtils.isEmpty(str) || str.length() != 4) {
            return -1159790593;
        }
        return ((str.charAt(3) & 255) << 24) | (str.charAt(0) & 255) | ((str.charAt(1) & 255) << 8) | ((str.charAt(2) & 255) << 16);
    }

    /* renamed from: b */
    void mo6880b(C1534a c1534a) {
    }

    /* renamed from: c */
    public void mo6892c(C1534a c1534a) {
        int available = c1534a.available();
        mo6880b(c1534a);
        int available2 = available - c1534a.available();
        int i = this.f7010a;
        if (available2 <= i) {
            if (available2 >= i) {
                return;
            }
            c1534a.skip(i - available2);
            return;
        }
        throw new IOException("Out of chunk area");
    }
}
