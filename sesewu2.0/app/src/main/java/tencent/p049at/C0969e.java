package tencent.p049at;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import tencent.p331js.RxJavaPlugins;
import tencent.p486os.AbstractC4216g;
import tencent.p703vs.C5964j;
import tencent.p765xs.ProgressionIterators;
import tencent.p765xs.Progressions;
import tencent.p765xs.Ranges;
import tencent.p827zs.Iterables;
import tencent.p827zs.Sequence;

/* compiled from: Indent.kt */
/* renamed from: tencent.at.e */
/* loaded from: classes.dex */
public class C0969e extends Appendable {
    /* renamed from: a */
    public static final boolean m9851a(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        C5964j.m2153e(charSequence, "<this>");
        C5964j.m2153e(charSequence2, "other");
        if (charSequence2 instanceof String) {
            if (m9844h(charSequence, (String) charSequence2, 0, z, 2) >= 0) {
                return true;
            }
        } else if (m9846f(charSequence, charSequence2, 0, charSequence.length(), z, false, 16) >= 0) {
            return true;
        }
        return false;
    }

    /* renamed from: b */
    public static /* synthetic */ boolean m9850b(CharSequence charSequence, CharSequence charSequence2, boolean z, int i) {
        if ((i & 2) != 0) {
            z = false;
        }
        return m9851a(charSequence, charSequence2, z);
    }

    /* renamed from: c */
    public static final int m9849c(CharSequence charSequence) {
        C5964j.m2153e(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    /* renamed from: d */
    public static final int m9848d(CharSequence charSequence, String str, int i, boolean z) {
        C5964j.m2153e(charSequence, "<this>");
        C5964j.m2153e(str, "string");
        if (z || !(charSequence instanceof String)) {
            return m9846f(charSequence, str, i, charSequence.length(), z, false, 16);
        }
        return ((String) charSequence).indexOf(str, i);
    }

    /* renamed from: e */
    public static final int m9847e(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2) {
        Progressions aVar;
        if (!z2) {
            if (i < 0) {
                i = 0;
            }
            int length = charSequence.length();
            if (i2 > length) {
                i2 = length;
            }
            aVar = new Ranges(i, i2);
        } else {
            int c = m9849c(charSequence);
            if (i > c) {
                i = c;
            }
            if (i2 < 0) {
                i2 = 0;
            }
            aVar = new Progressions(i, i2, -1);
        }
        if (!(charSequence instanceof String) || !(charSequence2 instanceof String)) {
            int i3 = aVar.f25600a;
            int i4 = aVar.f25601b;
            int i5 = aVar.f25602c;
            if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                while (true) {
                    i3 += i5;
                    if (m9839m(charSequence2, 0, charSequence, i3, charSequence2.length(), z)) {
                        return i3;
                    }
                    if (i3 == i4) {
                        break;
                    }
                }
            }
        } else {
            int i6 = aVar.f25600a;
            int i7 = aVar.f25601b;
            int i8 = aVar.f25602c;
            if ((i8 > 0 && i6 <= i7) || (i8 < 0 && i7 <= i6)) {
                while (true) {
                    i6 += i8;
                    if (m9840l((String) charSequence2, 0, (String) charSequence, i6, charSequence2.length(), z)) {
                        return i6;
                    }
                    if (i6 == i7) {
                        break;
                    }
                }
            }
        }
        return -1;
    }

    /* renamed from: f */
    public static /* synthetic */ int m9846f(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2, int i3) {
        if ((i3 & 16) != 0) {
            z2 = false;
        }
        return m9847e(charSequence, charSequence2, i, i2, z, z2);
    }

    /* renamed from: g */
    public static int m9845g(CharSequence charSequence, char c, int i, boolean z, int i2) {
        boolean z2;
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        C5964j.m2153e(charSequence, "<this>");
        if (!z) {
            return ((String) charSequence).indexOf(c, i);
        }
        char[] cArr = {c};
        C5964j.m2153e(charSequence, "<this>");
        C5964j.m2153e(cArr, "chars");
        if (!z) {
            return ((String) charSequence).indexOf(RxJavaPlugins.m7676o(cArr), i);
        }
        if (i < 0) {
            i = 0;
        }
        int c2 = m9849c(charSequence);
        if (i <= c2) {
            while (true) {
                i++;
                char charAt = charSequence.charAt(i);
                int i3 = 0;
                while (true) {
                    if (i3 >= 1) {
                        z2 = false;
                        break;
                    }
                    char c3 = cArr[i3];
                    i3++;
                    if (RxJavaPlugins.m7687d(c3, charAt, z)) {
                        z2 = true;
                        break;
                    }
                }
                if (z2) {
                    return i;
                }
                if (i == c2) {
                    break;
                }
            }
        }
        return -1;
    }

    /* renamed from: h */
    public static /* synthetic */ int m9844h(CharSequence charSequence, String str, int i, boolean z, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return m9848d(charSequence, str, i, z);
    }

    /* renamed from: i */
    public static final boolean m9843i(CharSequence charSequence) {
        boolean z;
        C5964j.m2153e(charSequence, "<this>");
        if (charSequence.length() != 0) {
            C5964j.m2153e(charSequence, "<this>");
            Ranges cVar = new Ranges(0, charSequence.length() - 1);
            if (!(cVar instanceof Collection) || !((Collection) cVar).isEmpty()) {
                Iterator<Integer> it = cVar.iterator();
                while (((ProgressionIterators) it).f25605c) {
                    if (!RxJavaPlugins.m7683h(charSequence.charAt(((AbstractC4216g) it).mo1187a()))) {
                        z = false;
                        break;
                    }
                }
            }
            z = true;
            if (!z) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: j */
    public static int m9842j(CharSequence charSequence, String str, int i, boolean z, int i2) {
        if ((i2 & 2) != 0) {
            i = m9849c(charSequence);
        }
        int i3 = i;
        if ((i2 & 4) != 0) {
            z = false;
        }
        boolean z2 = z;
        C5964j.m2153e(charSequence, "<this>");
        C5964j.m2153e(str, "string");
        if (z2 || !(charSequence instanceof String)) {
            return m9847e(charSequence, str, i3, 0, z2, true);
        }
        return ((String) charSequence).lastIndexOf(str, i3);
    }

    /* renamed from: k */
    public static Sequence m9841k(CharSequence charSequence, String[] strArr, int i, boolean z, int i2, int i3) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        m9837o(i2);
        C5964j.m2153e(strArr, "<this>");
        List asList = Arrays.asList(strArr);
        C5964j.m2154d(asList, "asList(this)");
        return new Strings(charSequence, i, i2, new C0970f(asList, z));
    }

    /* renamed from: l */
    public static final boolean m9840l(String str, int i, String str2, int i2, int i3, boolean z) {
        C5964j.m2153e(str, "<this>");
        C5964j.m2153e(str2, "other");
        if (!z) {
            return str.regionMatches(i, str2, i2, i3);
        }
        return str.regionMatches(z, i, str2, i2, i3);
    }

    /* renamed from: m */
    public static final boolean m9839m(CharSequence charSequence, int i, CharSequence charSequence2, int i2, int i3, boolean z) {
        C5964j.m2153e(charSequence, "<this>");
        C5964j.m2153e(charSequence2, "other");
        if (i2 < 0 || i < 0 || i > charSequence.length() - i3 || i2 > charSequence2.length() - i3) {
            return false;
        }
        int i4 = 0;
        while (i4 < i3) {
            i4++;
            if (!RxJavaPlugins.m7687d(charSequence.charAt(i + i4), charSequence2.charAt(i4 + i2), z)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: n */
    public static String m9838n(String str, String str2, String str3, boolean z, int i) {
        int i2 = 0;
        if ((i & 4) != 0) {
            z = false;
        }
        C5964j.m2153e(str, "<this>");
        C5964j.m2153e(str2, "oldValue");
        C5964j.m2153e(str3, "newValue");
        int d = m9848d(str, str2, 0, z);
        if (d < 0) {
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
                sb.append((CharSequence) str, i2, d);
                sb.append(str3);
                i2 = d + length;
                if (d >= str.length()) {
                    break;
                }
                d = m9848d(str, str2, d + i3, z);
            } while (d > 0);
            sb.append((CharSequence) str, i2, str.length());
            String sb2 = sb.toString();
            C5964j.m2154d(sb2, "stringBuilder.append(this, i, length).toString()");
            return sb2;
        }
        throw new OutOfMemoryError();
    }

    /* renamed from: o */
    public static final void m9837o(int i) {
        if (!(i >= 0)) {
            throw new IllegalArgumentException(C5964j.m2149i("Limit must be non-negative, but was ", Integer.valueOf(i)).toString());
        }
    }

    /* renamed from: p */
    public static List m9836p(CharSequence charSequence, String[] strArr, boolean z, int i, int i2) {
        int i3 = 0;
        boolean z2 = (i2 & 2) != 0 ? false : z;
        int i4 = (i2 & 4) != 0 ? 0 : i;
        C5964j.m2153e(charSequence, "<this>");
        C5964j.m2153e(strArr, "delimiters");
        int i5 = 10;
        boolean z3 = true;
        if (strArr.length == 1) {
            String str = strArr[0];
            if (!(str.length() == 0)) {
                m9837o(i4);
                int d = m9848d(charSequence, str, 0, z2);
                if (d == -1 || i4 == 1) {
                    return RxJavaPlugins.m7681j(charSequence.toString());
                }
                if (i4 <= 0) {
                    z3 = false;
                }
                if (z3 && i4 <= 10) {
                    i5 = i4;
                }
                ArrayList arrayList = new ArrayList(i5);
                do {
                    arrayList.add(charSequence.subSequence(i3, d).toString());
                    i3 = str.length() + d;
                    if (z3 && arrayList.size() == i4 - 1) {
                        break;
                    }
                    d = m9848d(charSequence, str, i3, z2);
                } while (d != -1);
                arrayList.add(charSequence.subSequence(i3, charSequence.length()).toString());
                return arrayList;
            }
        }
        Sequence k = m9841k(charSequence, strArr, 0, z2, i4, 2);
        C5964j.m2153e(k, "<this>");
        Iterables bVar = new Iterables(k);
        ArrayList arrayList2 = new ArrayList(RxJavaPlugins.m7689b(bVar, 10));
        Iterator it = bVar.iterator();
        while (it.hasNext()) {
            arrayList2.add(m9835q(charSequence, (Ranges) it.next()));
        }
        return arrayList2;
    }

    /* renamed from: q */
    public static final String m9835q(CharSequence charSequence, Ranges cVar) {
        C5964j.m2153e(charSequence, "<this>");
        C5964j.m2153e(cVar, "range");
        return charSequence.subSequence(Integer.valueOf(cVar.f25600a).intValue(), Integer.valueOf(cVar.f25601b).intValue() + 1).toString();
    }

    /* renamed from: r */
    public static String m9834r(String str, char c, String str2, int i) {
        String str3 = (i & 2) != 0 ? str : null;
        C5964j.m2153e(str, "<this>");
        C5964j.m2153e(str3, "missingDelimiterValue");
        int c2 = m9849c(str);
        C5964j.m2153e(str, "<this>");
        int lastIndexOf = str.lastIndexOf(c, c2);
        if (lastIndexOf == -1) {
            return str3;
        }
        String substring = str.substring(lastIndexOf + 1, str.length());
        C5964j.m2154d(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    /* renamed from: s */
    public static String m9833s(String str, String str2, String str3, int i) {
        String str4 = (i & 2) != 0 ? str : null;
        C5964j.m2153e(str, "<this>");
        C5964j.m2153e(str2, "delimiter");
        C5964j.m2153e(str4, "missingDelimiterValue");
        int h = m9844h(str, str2, 0, false, 6);
        if (h == -1) {
            return str4;
        }
        String substring = str.substring(0, h);
        C5964j.m2154d(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    /* renamed from: t */
    public static String m9832t(String str, String str2, String str3, int i) {
        String str4 = (i & 2) != 0 ? str : null;
        C5964j.m2153e(str, "<this>");
        C5964j.m2153e(str2, "delimiter");
        C5964j.m2153e(str4, "missingDelimiterValue");
        int j = m9842j(str, str2, 0, false, 6);
        if (j == -1) {
            return str4;
        }
        String substring = str.substring(0, j);
        C5964j.m2154d(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }
}
