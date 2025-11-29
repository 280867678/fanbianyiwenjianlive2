package p426f.p429c0;

import p426f.p440x.p442c.C7603l;
import p426f.p446z.C7630f;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: f.c0.s */
/* loaded from: classes2.dex */
public class C7470s extends C7469r {
    /* renamed from: v0 */
    public static final String m2208v0(String str, int i) {
        int m1918c;
        C7603l.m1980e(str, "$this$drop");
        if (i >= 0) {
            m1918c = C7630f.m1918c(i, str.length());
            String substring = str.substring(m1918c);
            C7603l.m1981d(substring, "(this as java.lang.String).substring(startIndex)");
            return substring;
        }
        throw new IllegalArgumentException(("Requested character count " + i + " is less than zero.").toString());
    }

    /* renamed from: w0 */
    public static String m2207w0(String str, int i) {
        int m1918c;
        C7603l.m1980e(str, "$this$take");
        if (i >= 0) {
            m1918c = C7630f.m1918c(i, str.length());
            String substring = str.substring(0, m1918c);
            C7603l.m1981d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return substring;
        }
        throw new IllegalArgumentException(("Requested character count " + i + " is less than zero.").toString());
    }
}
