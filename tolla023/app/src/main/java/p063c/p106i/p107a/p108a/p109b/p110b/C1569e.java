package p063c.p106i.p107a.p108a.p109b.p110b;

import android.text.TextUtils;
import java.io.IOException;
import p063c.p106i.p107a.p108a.p109b.p111c.C1576a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.a.a.b.b.e */
/* loaded from: classes.dex */
public class C1569e {

    /* renamed from: a */
    int f7044a;

    /* renamed from: b */
    int f7045b;

    /* renamed from: c */
    int f7046c;

    /* renamed from: d */
    int f7047d;

    /* renamed from: a */
    public static int m21442a(String str) {
        if (TextUtils.isEmpty(str) || str.length() != 4) {
            return -1159790593;
        }
        return ((str.charAt(3) & 255) << 24) | (str.charAt(0) & 255) | ((str.charAt(1) & 255) << 8) | ((str.charAt(2) & 255) << 16);
    }

    /* renamed from: b */
    void mo21440b(C1576a c1576a) {
    }

    /* renamed from: c */
    public void m21441c(C1576a c1576a) {
        int available = c1576a.available();
        mo21440b(c1576a);
        int available2 = available - c1576a.available();
        int i = this.f7044a;
        if (available2 <= i) {
            if (available2 >= i) {
                return;
            }
            c1576a.skip(i - available2);
            return;
        }
        throw new IOException("Out of chunk area");
    }
}
