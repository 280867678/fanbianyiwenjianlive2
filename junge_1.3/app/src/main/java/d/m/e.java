package d.m;

import d.g.k;
import d.j.b.d;
import d.k.a;
import d.k.b;
import d.k.c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class e extends d {
    public static boolean a(CharSequence charSequence, char c2, boolean z, int i) {
        if ((i & 2) != 0) {
            z = false;
        }
        d.d(charSequence, "$this$contains");
        return i(charSequence, c2, 0, z, 2) >= 0;
    }

    public static boolean b(CharSequence charSequence, CharSequence charSequence2, boolean z, int i) {
        if ((i & 2) != 0) {
            z = false;
        }
        d.d(charSequence, "$this$contains");
        d.d(charSequence2, "other");
        return j(charSequence, (String) charSequence2, 0, z, 2) >= 0;
    }

    public static boolean c(String str, String str2, boolean z, int i) {
        if ((i & 2) != 0) {
            z = false;
        }
        d.d(str, "$this$endsWith");
        d.d(str2, "suffix");
        return !z ? str.endsWith(str2) : n(str, str.length() - str2.length(), str2, 0, str2.length(), true);
    }

    public static final boolean d(String str, String str2, boolean z) {
        return str == null ? str2 == null : !z ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    public static final int e(CharSequence charSequence) {
        d.d(charSequence, "$this$lastIndex");
        return charSequence.length() - 1;
    }

    public static final int f(CharSequence charSequence, String str, int i, boolean z) {
        d.d(charSequence, "$this$indexOf");
        d.d(str, "string");
        return (z || !(charSequence instanceof String)) ? h(charSequence, str, i, charSequence.length(), z, false, 16) : ((String) charSequence).indexOf(str, i);
    }

    public static final int g(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2) {
        a aVar;
        if (!z2) {
            if (i < 0) {
                i = 0;
            }
            int length = charSequence.length();
            if (i2 > length) {
                i2 = length;
            }
            aVar = new c(i, i2);
        } else {
            int e2 = e(charSequence);
            if (i > e2) {
                i = e2;
            }
            if (i2 < 0) {
                i2 = 0;
            }
            aVar = d.k.d.a(i, i2);
        }
        if (!(charSequence instanceof String) || !(charSequence2 instanceof String)) {
            int i3 = aVar.f2910b;
            int i4 = aVar.f2911c;
            int i5 = aVar.f2912d;
            if (i5 >= 0) {
                if (i3 > i4) {
                    return -1;
                }
            } else if (i3 < i4) {
                return -1;
            }
            while (!o(charSequence2, 0, charSequence, i3, charSequence2.length(), z)) {
                if (i3 == i4) {
                    return -1;
                }
                i3 += i5;
            }
            return i3;
        }
        int i6 = aVar.f2910b;
        int i7 = aVar.f2911c;
        int i8 = aVar.f2912d;
        if (i8 >= 0) {
            if (i6 > i7) {
                return -1;
            }
        } else if (i6 < i7) {
            return -1;
        }
        while (!n((String) charSequence2, 0, (String) charSequence, i6, charSequence2.length(), z)) {
            if (i6 == i7) {
                return -1;
            }
            i6 += i8;
        }
        return i6;
    }

    public static /* synthetic */ int h(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2, int i3) {
        return g(charSequence, charSequence2, i, i2, z, (i3 & 16) != 0 ? false : z2);
    }

    public static int i(CharSequence charSequence, char c2, int i, boolean z, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        d.d(charSequence, "$this$indexOf");
        return (z || !(charSequence instanceof String)) ? k(charSequence, new char[]{c2}, i, z) : ((String) charSequence).indexOf(c2, i);
    }

    public static /* synthetic */ int j(CharSequence charSequence, String str, int i, boolean z, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return f(charSequence, str, i, z);
    }

    public static final int k(CharSequence charSequence, char[] cArr, int i, boolean z) {
        boolean z2;
        d.d(charSequence, "$this$indexOfAny");
        d.d(cArr, "chars");
        if (z || cArr.length != 1 || !(charSequence instanceof String)) {
            if (i < 0) {
                i = 0;
            }
            int e2 = e(charSequence);
            if (i > e2) {
                return -1;
            }
            while (true) {
                char charAt = charSequence.charAt(i);
                int length = cArr.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        z2 = false;
                        break;
                    } else if (b.b.a.a.a.s(cArr[i2], charAt, z)) {
                        z2 = true;
                        break;
                    } else {
                        i2++;
                    }
                }
                if (z2) {
                    return i;
                }
                if (i == e2) {
                    return -1;
                }
                i++;
            }
        } else {
            return ((String) charSequence).indexOf(b.b.a.a.a.Q(cArr), i);
        }
    }

    public static final boolean l(CharSequence charSequence) {
        boolean z;
        d.d(charSequence, "$this$isBlank");
        if (charSequence.length() == 0) {
            return true;
        }
        d.d(charSequence, "$this$indices");
        c cVar = new c(0, charSequence.length() - 1);
        if (!(cVar instanceof Collection) || !((Collection) cVar).isEmpty()) {
            Iterator<Integer> it = cVar.iterator();
            while (((b) it).f2914c) {
                if (!b.b.a.a.a.D(charSequence.charAt(((k) it).a()))) {
                    z = false;
                    break;
                }
            }
        }
        z = true;
        return z;
    }

    public static int m(CharSequence charSequence, char c2, int i, boolean z, int i2) {
        boolean z2;
        if ((i2 & 2) != 0) {
            i = e(charSequence);
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        d.d(charSequence, "$this$lastIndexOf");
        if (!z && (charSequence instanceof String)) {
            return ((String) charSequence).lastIndexOf(c2, i);
        }
        char[] cArr = {c2};
        d.d(charSequence, "$this$lastIndexOfAny");
        d.d(cArr, "chars");
        if (!z && (charSequence instanceof String)) {
            return ((String) charSequence).lastIndexOf(b.b.a.a.a.Q(cArr), i);
        }
        int e2 = e(charSequence);
        if (i > e2) {
            i = e2;
        }
        while (i >= 0) {
            char charAt = charSequence.charAt(i);
            int i3 = 0;
            while (true) {
                if (i3 >= 1) {
                    z2 = false;
                    break;
                } else if (b.b.a.a.a.s(cArr[i3], charAt, z)) {
                    z2 = true;
                    break;
                } else {
                    i3++;
                }
            }
            if (z2) {
                return i;
            }
            i--;
        }
        return -1;
    }

    public static final boolean n(String str, int i, String str2, int i2, int i3, boolean z) {
        d.d(str, "$this$regionMatches");
        d.d(str2, "other");
        return !z ? str.regionMatches(i, str2, i2, i3) : str.regionMatches(z, i, str2, i2, i3);
    }

    public static final boolean o(CharSequence charSequence, int i, CharSequence charSequence2, int i2, int i3, boolean z) {
        d.d(charSequence, "$this$regionMatchesImpl");
        d.d(charSequence2, "other");
        if (i2 < 0 || i < 0 || i > charSequence.length() - i3 || i2 > charSequence2.length() - i3) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (!b.b.a.a.a.s(charSequence.charAt(i + i4), charSequence2.charAt(i2 + i4), z)) {
                return false;
            }
        }
        return true;
    }

    public static final String p(String str, CharSequence charSequence) {
        d.d(str, "$this$removePrefix");
        d.d(charSequence, "prefix");
        d.d(str, "$this$startsWith");
        d.d(charSequence, "prefix");
        if (!v(str, (String) charSequence, false, 2)) {
            return str;
        }
        String substring = str.substring(charSequence.length());
        d.c(substring, "(this as java.lang.String).substring(startIndex)");
        return substring;
    }

    public static String q(String str, String str2, String str3, boolean z, int i) {
        int i2 = 0;
        if ((i & 4) != 0) {
            z = false;
        }
        d.d(str, "$this$replace");
        d.d(str2, "oldValue");
        d.d(str3, "newValue");
        int f2 = f(str, str2, 0, z);
        if (f2 < 0) {
            return str;
        }
        int length = str2.length();
        int i3 = 1;
        if (length >= 1) {
            i3 = length;
        }
        int length2 = str3.length() + (str.length() - length);
        if (length2 >= 0) {
            StringBuilder sb = new StringBuilder(length2);
            do {
                sb.append((CharSequence) str, i2, f2);
                sb.append(str3);
                i2 = f2 + length;
                if (f2 >= str.length()) {
                    break;
                }
                f2 = f(str, str2, f2 + i3, z);
            } while (f2 > 0);
            sb.append((CharSequence) str, i2, str.length());
            String sb2 = sb.toString();
            d.c(sb2, "stringBuilder.append(this, i, length).toString()");
            return sb2;
        }
        throw new OutOfMemoryError();
    }

    public static List r(CharSequence charSequence, char[] cArr, boolean z, int i, int i2) {
        int i3 = 0;
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        d.d(charSequence, "$this$split");
        d.d(cArr, "delimiters");
        int i4 = 10;
        boolean z2 = true;
        if (cArr.length == 1) {
            String valueOf = String.valueOf(cArr[0]);
            if (i >= 0) {
                int f2 = f(charSequence, valueOf, 0, z);
                if (f2 == -1 || i == 1) {
                    return b.b.a.a.a.G(charSequence.toString());
                }
                if (i <= 0) {
                    z2 = false;
                }
                if (z2 && i <= 10) {
                    i4 = i;
                }
                ArrayList arrayList = new ArrayList(i4);
                do {
                    arrayList.add(charSequence.subSequence(i3, f2).toString());
                    i3 = valueOf.length() + f2;
                    if (z2 && arrayList.size() == i - 1) {
                        break;
                    }
                    f2 = f(charSequence, valueOf, i3, z);
                } while (f2 != -1);
                arrayList.add(charSequence.subSequence(i3, charSequence.length()).toString());
                return arrayList;
            }
            throw new IllegalArgumentException(("Limit must be non-negative, but was " + i + '.').toString());
        }
        if (i < 0) {
            z2 = false;
        }
        if (z2) {
            b bVar = new b(charSequence, 0, i, new f(cArr, z));
            d.d(bVar, "$this$asIterable");
            d.l.d dVar = new d.l.d(bVar);
            ArrayList arrayList2 = new ArrayList(b.b.a.a.a.l(dVar, 10));
            Iterator it = dVar.iterator();
            while (it.hasNext()) {
                arrayList2.add(w(charSequence, (c) it.next()));
            }
            return arrayList2;
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i + '.').toString());
    }

    public static final boolean s(String str, String str2, int i, boolean z) {
        d.d(str, "$this$startsWith");
        d.d(str2, "prefix");
        return !z ? str.startsWith(str2, i) : n(str, i, str2, 0, str2.length(), z);
    }

    public static final boolean t(String str, String str2, boolean z) {
        d.d(str, "$this$startsWith");
        d.d(str2, "prefix");
        return !z ? str.startsWith(str2) : n(str, 0, str2, 0, str2.length(), z);
    }

    public static /* synthetic */ boolean u(String str, String str2, int i, boolean z, int i2) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        return s(str, str2, i, z);
    }

    public static /* synthetic */ boolean v(String str, String str2, boolean z, int i) {
        if ((i & 2) != 0) {
            z = false;
        }
        return t(str, str2, z);
    }

    public static final String w(CharSequence charSequence, c cVar) {
        d.d(charSequence, "$this$substring");
        d.d(cVar, "range");
        return charSequence.subSequence(Integer.valueOf(cVar.f2910b).intValue(), Integer.valueOf(cVar.f2911c).intValue() + 1).toString();
    }

    public static final CharSequence x(CharSequence charSequence) {
        d.d(charSequence, "$this$trim");
        int length = charSequence.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean D = b.b.a.a.a.D(charSequence.charAt(!z ? i : length));
            if (!z) {
                if (!D) {
                    z = true;
                } else {
                    i++;
                }
            } else if (!D) {
                break;
            } else {
                length--;
            }
        }
        return charSequence.subSequence(i, length + 1);
    }

    public static String y(String str, String str2, int i) {
        String str3;
        String str4 = (i & 1) != 0 ? "|" : null;
        d.d(str, "$this$trimMargin");
        d.d(str4, "marginPrefix");
        d.d(str, "$this$replaceIndentByMargin");
        d.d("", "newIndent");
        d.d(str4, "marginPrefix");
        if (!l(str4)) {
            d.d(str, "$this$lines");
            d.d(str, "$this$lineSequence");
            String[] strArr = {"\r\n", "\n", "\r"};
            d.d(str, "$this$splitToSequence");
            d.d(strArr, "delimiters");
            b bVar = new b(str, 0, 0, new g(d.g.e.a(strArr), false));
            h hVar = new h(str);
            d.d(bVar, "$this$map");
            d.d(hVar, "transform");
            d.l.e eVar = new d.l.e(bVar, hVar);
            d.d(eVar, "$this$toList");
            d.d(eVar, "$this$toMutableList");
            ArrayList arrayList = new ArrayList();
            d.d(eVar, "$this$toCollection");
            d.d(arrayList, "destination");
            for (T t : eVar.f2924a) {
                arrayList.add(eVar.f2925b.c(t));
            }
            List h = d.g.e.h(arrayList);
            int size = (h.size() * 0) + str.length();
            d.d(h, "$this$lastIndex");
            int size2 = h.size() - 1;
            ArrayList arrayList2 = new ArrayList();
            int i2 = 0;
            for (Object obj : h) {
                i2++;
                if (i2 >= 0) {
                    String str5 = (String) obj;
                    if ((i2 == 0 || i2 == size2) && l(str5)) {
                        str5 = null;
                    } else {
                        int length = str5.length();
                        int i3 = 0;
                        while (true) {
                            if (i3 >= length) {
                                i3 = -1;
                                break;
                            } else if (!b.b.a.a.a.D(str5.charAt(i3))) {
                                break;
                            } else {
                                i3++;
                            }
                        }
                        if (i3 != -1 && u(str5, str4, i3, false, 4)) {
                            str3 = str5.substring(str4.length() + i3);
                            d.c(str3, "(this as java.lang.String).substring(startIndex)");
                        } else {
                            str3 = null;
                        }
                        if (str3 != null) {
                            d.d(str3, "line");
                            str5 = str3;
                        }
                    }
                    if (str5 != null) {
                        arrayList2.add(str5);
                    }
                } else {
                    d.g.e.i();
                    throw null;
                }
            }
            StringBuilder sb = new StringBuilder(size);
            d.g.e.f(arrayList2, sb, "\n", "", "", -1, "...", null);
            String sb2 = sb.toString();
            d.c(sb2, "mapIndexedNotNull { inde…\"\\n\")\n        .toString()");
            return sb2;
        }
        throw new IllegalArgumentException("marginPrefix must be non-blank string.".toString());
    }
}
