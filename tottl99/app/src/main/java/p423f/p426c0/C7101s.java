package p423f.p426c0;

import p423f.p437x.p439c.C7234l;
import p423f.p443z.C7260f;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: f.c0.s */
/* loaded from: classes2.dex */
public class C7101s extends C7100r {
    /* renamed from: s0 */
    public static final String m30379s0(String str, int i) {
        int m30689c;
        C7234l.m30617e(str, "$this$drop");
        if (i >= 0) {
            m30689c = C7260f.m30689c(i, str.length());
            String substring = str.substring(m30689c);
            C7234l.m30616d(substring, "(this as java.lang.String).substring(startIndex)");
            return substring;
        }
        throw new IllegalArgumentException(("Requested character count " + i + " is less than zero.").toString());
    }

    /* renamed from: t0 */
    public static String m30380t0(String str, int i) {
        int m30689c;
        C7234l.m30617e(str, "$this$take");
        if (i >= 0) {
            m30689c = C7260f.m30689c(i, str.length());
            String substring = str.substring(0, m30689c);
            C7234l.m30616d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return substring;
        }
        throw new IllegalArgumentException(("Requested character count " + i + " is less than zero.").toString());
    }
}
