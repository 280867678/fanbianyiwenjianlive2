package p509g.p521m;

import kotlin.text.StringsKt__StringsKt;
import p509g.p514i.p516b.Intrinsics;
import p509g.p520l._Sequences;

/* renamed from: g.m.k */
/* loaded from: classes2.dex */
public class StringsJVM extends StringNumberConversions {
    /* renamed from: a */
    public static /* synthetic */ String m332a(String str, String str2, String str3, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return m333a(str, str2, str3, z);
    }

    /* renamed from: b */
    public static final boolean m329b(String str, String str2, boolean z) {
        if (str == null) {
            return str2 == null;
        }
        if (!z) {
            return str.equals(str2);
        }
        return str.equalsIgnoreCase(str2);
    }

    /* renamed from: c */
    public static final boolean m327c(String str, String str2, boolean z) {
        Intrinsics.m373b(str, "$this$startsWith");
        Intrinsics.m373b(str2, "prefix");
        if (!z) {
            return str.startsWith(str2);
        }
        return m334a(str, 0, str2, 0, str2.length(), z);
    }

    /* renamed from: a */
    public static final String m333a(String str, String str2, String str3, boolean z) {
        Intrinsics.m373b(str, "$this$replace");
        Intrinsics.m373b(str2, "oldValue");
        Intrinsics.m373b(str3, "newValue");
        return _Sequences.m344a(StringsKt__StringsKt.m65a(str, new String[]{str2}, z, 0, 4, (Object) null), str3, null, null, 0, null, null, 62, null);
    }

    /* renamed from: a */
    public static /* synthetic */ boolean m330a(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return m331a(str, str2, z);
    }

    /* renamed from: b */
    public static /* synthetic */ boolean m328b(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return m327c(str, str2, z);
    }

    /* renamed from: a */
    public static final boolean m331a(String str, String str2, boolean z) {
        Intrinsics.m373b(str, "$this$endsWith");
        Intrinsics.m373b(str2, "suffix");
        if (!z) {
            return str.endsWith(str2);
        }
        return m334a(str, str.length() - str2.length(), str2, 0, str2.length(), true);
    }

    /* renamed from: a */
    public static final boolean m334a(String str, int i, String str2, int i2, int i3, boolean z) {
        Intrinsics.m373b(str, "$this$regionMatches");
        Intrinsics.m373b(str2, "other");
        if (!z) {
            return str.regionMatches(i, str2, i2, i3);
        }
        return str.regionMatches(z, i, str2, i2, i3);
    }
}
