package p063c.p106i.p107a.p108a.p117h.p118b;

import android.text.TextUtils;
import java.io.IOException;
import p063c.p106i.p107a.p108a.p117h.p119c.C1623a;

/* renamed from: c.i.a.a.h.b.e */
/* loaded from: classes.dex */
public class C1612e {

    /* renamed from: a */
    public int f7142a;

    /* renamed from: b */
    public int f7143b;

    /* renamed from: c */
    public int f7144c;

    /* renamed from: a */
    public static int m21380a(String str) {
        if (TextUtils.isEmpty(str) || str.length() != 4) {
            return -1159790593;
        }
        return ((str.charAt(3) & 255) << 24) | (str.charAt(0) & 255) | ((str.charAt(1) & 255) << 8) | ((str.charAt(2) & 255) << 16);
    }

    /* renamed from: b */
    void mo21378b(C1623a c1623a) {
    }

    /* renamed from: c */
    public final void m21379c(C1623a c1623a) {
        int available = c1623a.available();
        mo21378b(c1623a);
        int available2 = available - c1623a.available();
        int i = this.f7143b;
        int i2 = i + (i & 1);
        if (available2 <= i2) {
            if (available2 >= i2) {
                return;
            }
            c1623a.skip(i2 - available2);
            return;
        }
        throw new IOException("Out of chunk area");
    }
}
