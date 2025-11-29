package p421f.p424c0;

import p421f.p435x.p437c.C7261l;
import p421f.p441z.C7287f;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: f.c0.s */
/* loaded from: classes2.dex */
public class C7128s extends C7127r {
    /* renamed from: s0 */
    public static final String m2084s0(String str, int i) {
        int m1801c;
        C7261l.m1863e(str, "$this$drop");
        if (i >= 0) {
            m1801c = C7287f.m1801c(i, str.length());
            String substring = str.substring(m1801c);
            C7261l.m1864d(substring, "(this as java.lang.String).substring(startIndex)");
            return substring;
        }
        throw new IllegalArgumentException(("Requested character count " + i + " is less than zero.").toString());
    }

    /* renamed from: t0 */
    public static String m2083t0(String str, int i) {
        int m1801c;
        C7261l.m1863e(str, "$this$take");
        if (i >= 0) {
            m1801c = C7287f.m1801c(i, str.length());
            String substring = str.substring(0, m1801c);
            C7261l.m1864d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return substring;
        }
        throw new IllegalArgumentException(("Requested character count " + i + " is less than zero.").toString());
    }
}
