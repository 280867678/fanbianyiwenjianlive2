package p423f.p426c0;

import p423f.p437x.p439c.C7234l;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: f.c0.o */
/* loaded from: classes2.dex */
public class C7094o extends C7093n {
    /* renamed from: i */
    public static Integer m30311i(String str) {
        C7234l.m30617e(str, "$this$toIntOrNull");
        return m30312j(str, 10);
    }

    /* renamed from: j */
    public static final Integer m30312j(String str, int i) {
        boolean z;
        int i2;
        C7234l.m30617e(str, "$this$toIntOrNull");
        C7077b.m30256a(i);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i3 = 0;
        char charAt = str.charAt(0);
        int i4 = -2147483647;
        int i5 = 1;
        if (C7234l.m30619g(charAt, 48) >= 0) {
            z = false;
            i5 = 0;
        } else if (length == 1) {
            return null;
        } else {
            if (charAt == '-') {
                i4 = Integer.MIN_VALUE;
                z = true;
            } else if (charAt != '+') {
                return null;
            } else {
                z = false;
            }
        }
        int i6 = -59652323;
        while (i5 < length) {
            int m30257b = C7077b.m30257b(str.charAt(i5), i);
            if (m30257b < 0) {
                return null;
            }
            if ((i3 < i6 && (i6 != -59652323 || i3 < (i6 = i4 / i))) || (i2 = i3 * i) < i4 + m30257b) {
                return null;
            }
            i3 = i2 - m30257b;
            i5++;
        }
        return z ? Integer.valueOf(i3) : Integer.valueOf(-i3);
    }
}
