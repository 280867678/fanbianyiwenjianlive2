package p063c.p104h.p105a.p106a.p115h.p116b;

import android.text.TextUtils;
import java.io.IOException;
import p063c.p104h.p105a.p106a.p115h.p117c.C1581a;

/* renamed from: c.h.a.a.h.b.e */
/* loaded from: classes.dex */
public class C1570e {

    /* renamed from: a */
    public int f7108a;

    /* renamed from: b */
    public int f7109b;

    /* renamed from: c */
    public int f7110c;

    /* renamed from: a */
    public static int m7734a(String str) {
        if (TextUtils.isEmpty(str) || str.length() != 4) {
            return -1159790593;
        }
        return ((str.charAt(3) & 255) << 24) | (str.charAt(0) & 255) | ((str.charAt(1) & 255) << 8) | ((str.charAt(2) & 255) << 16);
    }

    /* renamed from: b */
    void mo6940b(C1581a c1581a) {
    }

    /* renamed from: c */
    public final void mo6944c(C1581a c1581a) {
        int available = c1581a.available();
        mo6940b(c1581a);
        int available2 = available - c1581a.available();
        int i = this.f7109b;
        int i2 = i + (i & 1);
        if (available2 <= i2) {
            if (available2 >= i2) {
                return;
            }
            c1581a.skip(i2 - available2);
            return;
        }
        throw new IOException("Out of chunk area");
    }
}
