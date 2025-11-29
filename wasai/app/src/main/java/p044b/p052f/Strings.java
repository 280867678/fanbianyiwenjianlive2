package p044b.p052f;

import p044b.TypeCastException;
import p044b.p047c.p049b.Intrinsics;
import p044b.p050d.C0815d;
import p044b.p050d.Ranges;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: b.f.o */
/* loaded from: classes.dex */
public class Strings extends StringsJVM {
    /* renamed from: a */
    public static final int m21592a(CharSequence charSequence) {
        Intrinsics.m21617b(charSequence, "$receiver");
        return charSequence.length() - 1;
    }

    /* renamed from: a */
    public static final boolean m21591a(CharSequence charSequence, int i, CharSequence charSequence2, int i2, int i3, boolean z) {
        Intrinsics.m21617b(charSequence, "$receiver");
        Intrinsics.m21617b(charSequence2, "other");
        if (i2 < 0 || i < 0 || i > charSequence.length() - i3 || i2 > charSequence2.length() - i3) {
            return false;
        }
        int i4 = i3 - 1;
        if (i4 >= 0) {
            for (int i5 = 0; C0817a.m21601a(charSequence.charAt(i + i5), charSequence2.charAt(i2 + i5), z); i5++) {
                if (i5 != i4) {
                }
            }
            return false;
        }
        return true;
    }

    /* renamed from: a */
    static /* bridge */ /* synthetic */ int m21589a(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2, int i3, Object obj) {
        return m21590a(charSequence, charSequence2, i, i2, z, (i3 & 16) != 0 ? false : z2);
    }

    /* renamed from: a */
    private static final int m21590a(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2) {
        Ranges cVar = !z2 ? new Ranges(C0815d.m21603c(i, 0), C0815d.m21602d(i2, charSequence.length())) : C0815d.m21605a(C0815d.m21602d(i, C0823h.m21592a(charSequence)), C0815d.m21603c(i2, 0));
        if (!(charSequence instanceof String) || !(charSequence2 instanceof String)) {
            int a = cVar.m21614a();
            int b = cVar.m21613b();
            int c = cVar.m21612c();
            if (c > 0) {
                if (a > b) {
                    return -1;
                }
            } else if (a < b) {
                return -1;
            }
            while (!C0823h.m21591a(charSequence2, 0, charSequence, a, charSequence2.length(), z)) {
                if (a == b) {
                    return -1;
                }
                a += c;
            }
            return a;
        }
        int a2 = cVar.m21614a();
        int b2 = cVar.m21613b();
        int c2 = cVar.m21612c();
        if (c2 > 0) {
            if (a2 > b2) {
                return -1;
            }
        } else if (a2 < b2) {
            return -1;
        }
        while (!C0823h.m21596a((String) charSequence2, 0, (String) charSequence, a2, charSequence2.length(), z)) {
            if (a2 == b2) {
                return -1;
            }
            a2 += c2;
        }
        return a2;
    }

    /* renamed from: a */
    public static /* bridge */ /* synthetic */ int m21585a(CharSequence charSequence, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return C0823h.m21586a(charSequence, str, i, z);
    }

    /* renamed from: a */
    public static final int m21586a(CharSequence charSequence, String str, int i, boolean z) {
        Intrinsics.m21617b(charSequence, "$receiver");
        Intrinsics.m21617b(str, "string");
        if (z || !(charSequence instanceof String)) {
            return m21589a(charSequence, str, i, charSequence.length(), z, false, 16, null);
        }
        String str2 = (String) charSequence;
        if (str2 != null) {
            return str2.indexOf(str, i);
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }

    /* renamed from: a */
    public static /* bridge */ /* synthetic */ boolean m21587a(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return C0823h.m21588a(charSequence, charSequence2, z);
    }

    /* renamed from: a */
    public static final boolean m21588a(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        Intrinsics.m21617b(charSequence, "$receiver");
        Intrinsics.m21617b(charSequence2, "other");
        return charSequence2 instanceof String ? C0823h.m21585a(charSequence, (String) charSequence2, 0, z, 2, (Object) null) >= 0 : m21589a(charSequence, charSequence2, 0, charSequence.length(), z, false, 16, null) >= 0;
    }
}
