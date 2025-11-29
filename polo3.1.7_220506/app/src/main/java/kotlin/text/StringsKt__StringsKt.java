package kotlin.text;

import java.util.Collection;
import java.util.Iterator;
import kotlin.Pair;
import p509g.Tuples;
import p509g.p510f._Arrays;
import p509g.p510f._ArraysJvm;
import p509g.p510f._Collections;
import p509g.p514i.p516b.Intrinsics;
import p509g.p518j.C6245h;
import p509g.p518j.C6248j;
import p509g.p518j._Ranges;
import p509g.p520l.Sequence;
import p509g.p520l._Sequences;
import p509g.p521m.Char;
import p509g.p521m.Strings;
import p509g.p521m.StringsJVM;

/* compiled from: Strings.kt */
/* loaded from: classes2.dex */
public class StringsKt__StringsKt extends StringsJVM {
    /* renamed from: b */
    public static final Pair<Integer, String> m62b(CharSequence charSequence, Collection<String> collection, int i, boolean z, boolean z2) {
        Object obj;
        Object obj2;
        if (z || collection.size() != 1) {
            C6245h jVar = !z2 ? new C6248j(_Ranges.m352a(i, 0), charSequence.length()) : _Ranges.m349c(_Ranges.m350b(i, m81a(charSequence)), 0);
            if (charSequence instanceof String) {
                int a = jVar.m364a();
                int b = jVar.m363b();
                int c = jVar.m362c();
                if (c < 0 ? a >= b : a <= b) {
                    while (true) {
                        Iterator<T> it = collection.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                obj2 = null;
                                break;
                            }
                            obj2 = it.next();
                            String str = (String) obj2;
                            if (StringsJVM.m334a(str, 0, (String) charSequence, a, str.length(), z)) {
                                break;
                            }
                        }
                        String str2 = (String) obj2;
                        if (str2 == null) {
                            if (a == b) {
                                break;
                            }
                            a += c;
                        } else {
                            return Tuples.m438a(Integer.valueOf(a), str2);
                        }
                    }
                }
            } else {
                int a2 = jVar.m364a();
                int b2 = jVar.m363b();
                int c2 = jVar.m362c();
                if (c2 < 0 ? a2 >= b2 : a2 <= b2) {
                    while (true) {
                        Iterator<T> it2 = collection.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                obj = null;
                                break;
                            }
                            obj = it2.next();
                            String str3 = (String) obj;
                            if (m78a(str3, 0, charSequence, a2, str3.length(), z)) {
                                break;
                            }
                        }
                        String str4 = (String) obj;
                        if (str4 == null) {
                            if (a2 == b2) {
                                break;
                            }
                            a2 += c2;
                        } else {
                            return Tuples.m438a(Integer.valueOf(a2), str4);
                        }
                    }
                }
            }
            return null;
        }
        String str5 = (String) _Collections.m408a((Iterable<? extends Object>) collection);
        int a3 = !z2 ? m71a(charSequence, str5, i, false, 4, (Object) null) : m63b(charSequence, str5, i, false, 4, null);
        if (a3 < 0) {
            return null;
        }
        return Tuples.m438a(Integer.valueOf(a3), str5);
    }

    /* renamed from: a */
    public static final int m81a(CharSequence charSequence) {
        Intrinsics.m373b(charSequence, "$this$lastIndex");
        return charSequence.length() - 1;
    }

    /* renamed from: a */
    public static final String m77a(CharSequence charSequence, C6248j jVar) {
        Intrinsics.m373b(charSequence, "$this$substring");
        Intrinsics.m373b(jVar, "range");
        return charSequence.subSequence(jVar.m358e().intValue(), jVar.m359d().intValue() + 1).toString();
    }

    /* renamed from: a */
    public static final boolean m78a(CharSequence charSequence, int i, CharSequence charSequence2, int i2, int i3, boolean z) {
        Intrinsics.m373b(charSequence, "$this$regionMatchesImpl");
        Intrinsics.m373b(charSequence2, "other");
        if (i2 < 0 || i < 0 || i > charSequence.length() - i3 || i2 > charSequence2.length() - i3) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (!Char.m341a(charSequence.charAt(i + i4), charSequence2.charAt(i2 + i4), z)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public static final int m69a(CharSequence charSequence, char[] cArr, int i, boolean z) {
        boolean z2;
        Intrinsics.m373b(charSequence, "$this$indexOfAny");
        Intrinsics.m373b(cArr, "chars");
        if (z || cArr.length != 1 || !(charSequence instanceof String)) {
            int a = _Ranges.m352a(i, 0);
            int a2 = m81a(charSequence);
            if (a > a2) {
                return -1;
            }
            while (true) {
                char charAt = charSequence.charAt(a);
                int length = cArr.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        z2 = false;
                        break;
                    } else if (Char.m341a(cArr[i2], charAt, z)) {
                        z2 = true;
                        break;
                    } else {
                        i2++;
                    }
                }
                if (z2) {
                    return a;
                }
                if (a == a2) {
                    return -1;
                }
                a++;
            }
        } else {
            return ((String) charSequence).indexOf(_Arrays.m421a(cArr), i);
        }
    }

    /* renamed from: a */
    public static /* synthetic */ int m75a(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2, int i3, Object obj) {
        return m76a(charSequence, charSequence2, i, i2, z, (i3 & 16) != 0 ? false : z2);
    }

    /* renamed from: a */
    public static final int m76a(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2) {
        C6245h jVar = !z2 ? new C6248j(_Ranges.m352a(i, 0), _Ranges.m350b(i2, charSequence.length())) : _Ranges.m349c(_Ranges.m350b(i, m81a(charSequence)), _Ranges.m352a(i2, 0));
        if (!(charSequence instanceof String) || !(charSequence2 instanceof String)) {
            int a = jVar.m364a();
            int b = jVar.m363b();
            int c = jVar.m362c();
            if (c >= 0) {
                if (a > b) {
                    return -1;
                }
            } else if (a < b) {
                return -1;
            }
            while (!m78a(charSequence2, 0, charSequence, a, charSequence2.length(), z)) {
                if (a == b) {
                    return -1;
                }
                a += c;
            }
            return a;
        }
        int a2 = jVar.m364a();
        int b2 = jVar.m363b();
        int c2 = jVar.m362c();
        if (c2 >= 0) {
            if (a2 > b2) {
                return -1;
            }
        } else if (a2 < b2) {
            return -1;
        }
        while (!StringsJVM.m334a((String) charSequence2, 0, (String) charSequence, a2, charSequence2.length(), z)) {
            if (a2 == b2) {
                return -1;
            }
            a2 += c2;
        }
        return a2;
    }

    /* renamed from: b */
    public static /* synthetic */ int m63b(CharSequence charSequence, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = m81a(charSequence);
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return m64b(charSequence, str, i, z);
    }

    /* renamed from: b */
    public static final int m64b(CharSequence charSequence, String str, int i, boolean z) {
        Intrinsics.m373b(charSequence, "$this$lastIndexOf");
        Intrinsics.m373b(str, "string");
        if (z || !(charSequence instanceof String)) {
            return m76a(charSequence, (CharSequence) str, i, 0, z, true);
        }
        return ((String) charSequence).lastIndexOf(str, i);
    }

    /* renamed from: a */
    public static /* synthetic */ int m79a(CharSequence charSequence, char c, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return m80a(charSequence, c, i, z);
    }

    /* renamed from: a */
    public static final int m80a(CharSequence charSequence, char c, int i, boolean z) {
        Intrinsics.m373b(charSequence, "$this$indexOf");
        if (z || !(charSequence instanceof String)) {
            return m69a(charSequence, new char[]{c}, i, z);
        }
        return ((String) charSequence).indexOf(c, i);
    }

    /* renamed from: a */
    public static /* synthetic */ int m71a(CharSequence charSequence, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return m72a(charSequence, str, i, z);
    }

    /* renamed from: a */
    public static final int m72a(CharSequence charSequence, String str, int i, boolean z) {
        Intrinsics.m373b(charSequence, "$this$indexOf");
        Intrinsics.m373b(str, "string");
        if (z || !(charSequence instanceof String)) {
            return m75a(charSequence, str, i, charSequence.length(), z, false, 16, null);
        }
        return ((String) charSequence).indexOf(str, i);
    }

    /* renamed from: a */
    public static /* synthetic */ boolean m73a(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return m74a(charSequence, charSequence2, z);
    }

    /* renamed from: a */
    public static final boolean m74a(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        Intrinsics.m373b(charSequence, "$this$contains");
        Intrinsics.m373b(charSequence2, "other");
        if (charSequence2 instanceof String) {
            if (m71a(charSequence, (String) charSequence2, 0, z, 2, (Object) null) >= 0) {
                return true;
            }
        } else if (m75a(charSequence, charSequence2, 0, charSequence.length(), z, false, 16, null) >= 0) {
            return true;
        }
        return false;
    }

    /* renamed from: a */
    public static /* synthetic */ Sequence m67a(CharSequence charSequence, String[] strArr, int i, boolean z, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        return m68a(charSequence, strArr, i, z, i2);
    }

    /* renamed from: a */
    public static final Sequence<C6248j> m68a(CharSequence charSequence, String[] strArr, int i, boolean z, int i2) {
        if (i2 >= 0) {
            return new Strings(charSequence, i, i2, new StringsKt__StringsKt$rangesDelimitedBy$4(_ArraysJvm.m427a(strArr), z));
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i2 + '.').toString());
    }

    /* renamed from: a */
    public static /* synthetic */ Sequence m65a(CharSequence charSequence, String[] strArr, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return m66a(charSequence, strArr, z, i);
    }

    /* renamed from: a */
    public static final Sequence<String> m66a(CharSequence charSequence, String[] strArr, boolean z, int i) {
        Intrinsics.m373b(charSequence, "$this$splitToSequence");
        Intrinsics.m373b(strArr, "delimiters");
        return _Sequences.m347a(m67a(charSequence, strArr, 0, z, i, 2, null), new StringsKt__StringsKt$splitToSequence$1(charSequence));
    }
}
