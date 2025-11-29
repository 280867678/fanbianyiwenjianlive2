package p063c.p104h.p105a.p106a.p107b.p108b;

import android.text.TextUtils;
import java.io.IOException;
import p063c.p104h.p105a.p106a.p107b.p109c.C1552a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.h.a.a.b.b.e */
/* loaded from: classes.dex */
public class C1545e {

    /* renamed from: a */
    int f7016a;

    /* renamed from: b */
    int f7017b;

    /* renamed from: c */
    int f7018c;

    /* renamed from: d */
    int f7019d;

    /* renamed from: a */
    public static int m20435a(String str) {
        if (TextUtils.isEmpty(str) || str.length() != 4) {
            return -1159790593;
        }
        return ((str.charAt(3) & 255) << 24) | (str.charAt(0) & 255) | ((str.charAt(1) & 255) << 8) | ((str.charAt(2) & 255) << 16);
    }

    /* renamed from: b */
    void mo20433b(C1552a c1552a) {
    }

    /* renamed from: c */
    public void m20434c(C1552a c1552a) {
        int available = c1552a.available();
        mo20433b(c1552a);
        int available2 = available - c1552a.available();
        int i = this.f7016a;
        if (available2 <= i) {
            if (available2 >= i) {
                return;
            }
            c1552a.skip(i - available2);
            return;
        }
        throw new IOException("Out of chunk area");
    }
}
