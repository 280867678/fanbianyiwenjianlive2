package p044b.p052f;

import p044b.TypeCastException;
import p044b.p047c.p049b.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: b.f.n */
/* loaded from: classes.dex */
public class StringsJVM extends StringNumberConversions {
    /* renamed from: a */
    public static final boolean m21595a(String str, String str2, boolean z) {
        if (str == null) {
            return str2 == null;
        }
        if (!z) {
            if (str != null) {
                return str.equals(str2);
            }
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        } else if (str != null) {
            return str.equalsIgnoreCase(str2);
        } else {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
    }

    /* renamed from: a */
    public static /* synthetic */ boolean m21594a(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return C0823h.m21593b(str, str2, z);
    }

    /* renamed from: b */
    public static final boolean m21593b(String str, String str2, boolean z) {
        Intrinsics.m21617b(str, "$receiver");
        Intrinsics.m21617b(str2, "prefix");
        if (z) {
            return C0823h.m21596a(str, 0, str2, 0, str2.length(), z);
        }
        if (str != null) {
            return str.startsWith(str2);
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }

    /* renamed from: a */
    public static final boolean m21596a(String str, int i, String str2, int i2, int i3, boolean z) {
        Intrinsics.m21617b(str, "$receiver");
        Intrinsics.m21617b(str2, "other");
        if (!z) {
            if (str != null) {
                return str.regionMatches(i, str2, i2, i3);
            }
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        } else if (str != null) {
            return str.regionMatches(z, i, str2, i2, i3);
        } else {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
    }
}
