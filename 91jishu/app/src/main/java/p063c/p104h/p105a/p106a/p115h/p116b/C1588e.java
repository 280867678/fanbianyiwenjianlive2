package p063c.p104h.p105a.p106a.p115h.p116b;

import android.text.TextUtils;
import java.io.IOException;
import p063c.p104h.p105a.p106a.p115h.p117c.C1599a;

/* renamed from: c.h.a.a.h.b.e */
/* loaded from: classes.dex */
public class C1588e {

    /* renamed from: a */
    public int f7114a;

    /* renamed from: b */
    public int f7115b;

    /* renamed from: c */
    public int f7116c;

    /* renamed from: a */
    public static int m20373a(String str) {
        if (TextUtils.isEmpty(str) || str.length() != 4) {
            return -1159790593;
        }
        return ((str.charAt(3) & 255) << 24) | (str.charAt(0) & 255) | ((str.charAt(1) & 255) << 8) | ((str.charAt(2) & 255) << 16);
    }

    /* renamed from: b */
    void mo20371b(C1599a c1599a) {
    }

    /* renamed from: c */
    public final void m20372c(C1599a c1599a) {
        int available = c1599a.available();
        mo20371b(c1599a);
        int available2 = available - c1599a.available();
        int i = this.f7115b;
        int i2 = i + (i & 1);
        if (available2 <= i2) {
            if (available2 >= i2) {
                return;
            }
            c1599a.skip(i2 - available2);
            return;
        }
        throw new IOException("Out of chunk area");
    }
}
