package kotlin.text;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Tuples;
import kotlin.TuplesKt;
import kotlin.collections.CharIterator;
import kotlin.collections.CollectionsJVM;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections._Arrays;
import kotlin.collections._ArraysJvm;
import kotlin.collections._Collections;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.IntRange;
import kotlin.ranges._Ranges;
import kotlin.sequences.Sequence;
import kotlin.sequences._Sequences;
import org.jetbrains.annotations.NotNull;

/* compiled from: Strings.kt */
/* loaded from: classes.dex */
public class StringsKt__StringsKt extends StringsJVM {
    @NotNull
    /* renamed from: b */
    public static final IntRange m3681b(@NotNull CharSequence indices) {
        Intrinsics.m3923c(indices, "$this$indices");
        return new IntRange(0, indices.length() - 1);
    }

    /* renamed from: c */
    public static final int m3672c(@NotNull CharSequence lastIndex) {
        Intrinsics.m3923c(lastIndex, "$this$lastIndex");
        return lastIndex.length() - 1;
    }

    @NotNull
    /* renamed from: d */
    public static final CharIterator m3669d(@NotNull final CharSequence iterator) {
        Intrinsics.m3923c(iterator, "$this$iterator");
        return new CharIterator() { // from class: kotlin.text.StringsKt__StringsKt$iterator$1

            /* renamed from: a */
            public int f40950a;

            @Override // kotlin.collections.CharIterator
            /* renamed from: a */
            public char mo3668a() {
                CharSequence charSequence = iterator;
                int i = this.f40950a;
                this.f40950a = i + 1;
                return charSequence.charAt(i);
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f40950a < iterator.length();
            }
        };
    }

    @NotNull
    /* renamed from: a */
    public static final String m3691a(@NotNull CharSequence substring, @NotNull IntRange range) {
        Intrinsics.m3923c(substring, "$this$substring");
        Intrinsics.m3923c(range, "range");
        return substring.subSequence(range.mo3832a().intValue(), range.mo3831e().intValue() + 1).toString();
    }

    /* renamed from: b */
    public static /* synthetic */ String m3673b(String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str3 = str;
        }
        return m3674b(str, str2, str3);
    }

    /* renamed from: c */
    public static /* synthetic */ String m3670c(String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str3 = str;
        }
        return m3671c(str, str2, str3);
    }

    /* renamed from: a */
    public static /* synthetic */ String m3682a(String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str3 = str;
        }
        return m3683a(str, str2, str3);
    }

    @NotNull
    /* renamed from: b */
    public static final String m3674b(@NotNull String substringBefore, @NotNull String delimiter, @NotNull String missingDelimiterValue) {
        Intrinsics.m3923c(substringBefore, "$this$substringBefore");
        Intrinsics.m3923c(delimiter, "delimiter");
        Intrinsics.m3923c(missingDelimiterValue, "missingDelimiterValue");
        int a = m3694a((CharSequence) substringBefore, delimiter, 0, false, 6, (Object) null);
        if (a == -1) {
            return missingDelimiterValue;
        }
        String substring = substringBefore.substring(0, a);
        Intrinsics.m3926b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }

    @NotNull
    /* renamed from: c */
    public static final String m3671c(@NotNull String substringBeforeLast, @NotNull String delimiter, @NotNull String missingDelimiterValue) {
        Intrinsics.m3923c(substringBeforeLast, "$this$substringBeforeLast");
        Intrinsics.m3923c(delimiter, "delimiter");
        Intrinsics.m3923c(missingDelimiterValue, "missingDelimiterValue");
        int b = m3677b((CharSequence) substringBeforeLast, delimiter, 0, false, 6, (Object) null);
        if (b == -1) {
            return missingDelimiterValue;
        }
        String substring = substringBeforeLast.substring(0, b);
        Intrinsics.m3926b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }

    @NotNull
    /* renamed from: a */
    public static final String m3683a(@NotNull String substringAfter, @NotNull String delimiter, @NotNull String missingDelimiterValue) {
        Intrinsics.m3923c(substringAfter, "$this$substringAfter");
        Intrinsics.m3923c(delimiter, "delimiter");
        Intrinsics.m3923c(missingDelimiterValue, "missingDelimiterValue");
        int a = m3694a((CharSequence) substringAfter, delimiter, 0, false, 6, (Object) null);
        if (a == -1) {
            return missingDelimiterValue;
        }
        String substring = substringAfter.substring(a + delimiter.length(), substringAfter.length());
        Intrinsics.m3926b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }

    /* renamed from: b */
    public static final int m3675b(@NotNull CharSequence lastIndexOfAny, @NotNull char[] chars, int i, boolean z) {
        Intrinsics.m3923c(lastIndexOfAny, "$this$lastIndexOfAny");
        Intrinsics.m3923c(chars, "chars");
        if (z || chars.length != 1 || !(lastIndexOfAny instanceof String)) {
            for (int b = _Ranges.m3843b(i, m3672c(lastIndexOfAny)); b >= 0; b--) {
                char charAt = lastIndexOfAny.charAt(b);
                int length = chars.length;
                boolean z2 = false;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    } else if (Char.m3738a(chars[i2], charAt, z)) {
                        z2 = true;
                        break;
                    } else {
                        i2++;
                    }
                }
                if (z2) {
                    return b;
                }
            }
            return -1;
        }
        return ((String) lastIndexOfAny).lastIndexOf(_Arrays.m4243a(chars), i);
    }

    /* renamed from: a */
    public static /* synthetic */ String m3684a(String str, char c, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = str;
        }
        return m3685a(str, c, str2);
    }

    @NotNull
    /* renamed from: a */
    public static final String m3685a(@NotNull String substringAfterLast, char c, @NotNull String missingDelimiterValue) {
        Intrinsics.m3923c(substringAfterLast, "$this$substringAfterLast");
        Intrinsics.m3923c(missingDelimiterValue, "missingDelimiterValue");
        int b = m3679b((CharSequence) substringAfterLast, c, 0, false, 6, (Object) null);
        if (b == -1) {
            return missingDelimiterValue;
        }
        String substring = substringAfterLast.substring(b + 1, substringAfterLast.length());
        Intrinsics.m3926b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }

    /* renamed from: a */
    public static final boolean m3700a(@NotNull CharSequence regionMatchesImpl, int i, @NotNull CharSequence other, int i2, int i3, boolean z) {
        Intrinsics.m3923c(regionMatchesImpl, "$this$regionMatchesImpl");
        Intrinsics.m3923c(other, "other");
        if (i2 < 0 || i < 0 || i > regionMatchesImpl.length() - i3 || i2 > other.length() - i3) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (!Char.m3738a(regionMatchesImpl.charAt(i + i4), other.charAt(i2 + i4), z)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public static final int m3690a(@NotNull CharSequence indexOfAny, @NotNull char[] chars, int i, boolean z) {
        boolean z2;
        Intrinsics.m3923c(indexOfAny, "$this$indexOfAny");
        Intrinsics.m3923c(chars, "chars");
        if (z || chars.length != 1 || !(indexOfAny instanceof String)) {
            int a = _Ranges.m3845a(i, 0);
            int c = m3672c(indexOfAny);
            if (a > c) {
                return -1;
            }
            while (true) {
                char charAt = indexOfAny.charAt(a);
                int length = chars.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        z2 = false;
                        break;
                    } else if (Char.m3738a(chars[i2], charAt, z)) {
                        z2 = true;
                        break;
                    } else {
                        i2++;
                    }
                }
                if (z2) {
                    return a;
                }
                if (a == c) {
                    return -1;
                }
                a++;
            }
        } else {
            return ((String) indexOfAny).indexOf(_Arrays.m4243a(chars), i);
        }
    }

    /* renamed from: b */
    public static final Tuples<Integer, String> m3676b(CharSequence charSequence, Collection<String> collection, int i, boolean z, boolean z2) {
        Object obj;
        Object obj2;
        if (z || collection.size() != 1) {
            IntProgression intRange = !z2 ? new IntRange(_Ranges.m3845a(i, 0), charSequence.length()) : _Ranges.m3842c(_Ranges.m3843b(i, m3672c(charSequence)), 0);
            if (charSequence instanceof String) {
                int first = intRange.getFirst();
                int last = intRange.getLast();
                int h = intRange.m3849h();
                if (h < 0 ? first >= last : first <= last) {
                    while (true) {
                        Iterator<T> it = collection.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                obj2 = null;
                                break;
                            }
                            obj2 = it.next();
                            String str = (String) obj2;
                            if (StringsJVM.m3709a(str, 0, (String) charSequence, first, str.length(), z)) {
                                break;
                            }
                        }
                        String str2 = (String) obj2;
                        if (str2 == null) {
                            if (first == last) {
                                break;
                            }
                            first += h;
                        } else {
                            return TuplesKt.m4405a(Integer.valueOf(first), str2);
                        }
                    }
                }
            } else {
                int first2 = intRange.getFirst();
                int last2 = intRange.getLast();
                int h2 = intRange.m3849h();
                if (h2 < 0 ? first2 >= last2 : first2 <= last2) {
                    while (true) {
                        Iterator<T> it2 = collection.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                obj = null;
                                break;
                            }
                            obj = it2.next();
                            String str3 = (String) obj;
                            if (m3700a(str3, 0, charSequence, first2, str3.length(), z)) {
                                break;
                            }
                        }
                        String str4 = (String) obj;
                        if (str4 == null) {
                            if (first2 == last2) {
                                break;
                            }
                            first2 += h2;
                        } else {
                            return TuplesKt.m4405a(Integer.valueOf(first2), str4);
                        }
                    }
                }
            }
            return null;
        }
        String str5 = (String) _Collections.m4188d(collection);
        int a = !z2 ? m3694a(charSequence, str5, i, false, 4, (Object) null) : m3677b(charSequence, str5, i, false, 4, (Object) null);
        if (a < 0) {
            return null;
        }
        return TuplesKt.m4405a(Integer.valueOf(a), str5);
    }

    /* renamed from: a */
    public static /* synthetic */ int m3698a(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2, int i3, Object obj) {
        return m3699a(charSequence, charSequence2, i, i2, z, (i3 & 16) != 0 ? false : z2);
    }

    /* renamed from: a */
    public static final int m3699a(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2) {
        IntProgression intRange = !z2 ? new IntRange(_Ranges.m3845a(i, 0), _Ranges.m3843b(i2, charSequence.length())) : _Ranges.m3842c(_Ranges.m3843b(i, m3672c(charSequence)), _Ranges.m3845a(i2, 0));
        if (!(charSequence instanceof String) || !(charSequence2 instanceof String)) {
            int first = intRange.getFirst();
            int last = intRange.getLast();
            int h = intRange.m3849h();
            if (h >= 0) {
                if (first > last) {
                    return -1;
                }
            } else if (first < last) {
                return -1;
            }
            while (!m3700a(charSequence2, 0, charSequence, first, charSequence2.length(), z)) {
                if (first == last) {
                    return -1;
                }
                first += h;
            }
            return first;
        }
        int first2 = intRange.getFirst();
        int last2 = intRange.getLast();
        int h2 = intRange.m3849h();
        if (h2 >= 0) {
            if (first2 > last2) {
                return -1;
            }
        } else if (first2 < last2) {
            return -1;
        }
        while (!StringsJVM.m3709a((String) charSequence2, 0, (String) charSequence, first2, charSequence2.length(), z)) {
            if (first2 == last2) {
                return -1;
            }
            first2 += h2;
        }
        return first2;
    }

    /* renamed from: a */
    public static /* synthetic */ int m3701a(CharSequence charSequence, char c, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return m3702a(charSequence, c, i, z);
    }

    /* renamed from: b */
    public static /* synthetic */ int m3679b(CharSequence charSequence, char c, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = m3672c(charSequence);
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return m3680b(charSequence, c, i, z);
    }

    /* renamed from: a */
    public static final int m3702a(@NotNull CharSequence indexOf, char c, int i, boolean z) {
        Intrinsics.m3923c(indexOf, "$this$indexOf");
        return (z || !(indexOf instanceof String)) ? m3690a(indexOf, new char[]{c}, i, z) : ((String) indexOf).indexOf(c, i);
    }

    /* renamed from: b */
    public static final int m3680b(@NotNull CharSequence lastIndexOf, char c, int i, boolean z) {
        Intrinsics.m3923c(lastIndexOf, "$this$lastIndexOf");
        return (z || !(lastIndexOf instanceof String)) ? m3675b(lastIndexOf, new char[]{c}, i, z) : ((String) lastIndexOf).lastIndexOf(c, i);
    }

    /* renamed from: a */
    public static /* synthetic */ int m3694a(CharSequence charSequence, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return m3695a(charSequence, str, i, z);
    }

    /* renamed from: b */
    public static /* synthetic */ int m3677b(CharSequence charSequence, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = m3672c(charSequence);
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return m3678b(charSequence, str, i, z);
    }

    /* renamed from: a */
    public static final int m3695a(@NotNull CharSequence indexOf, @NotNull String string, int i, boolean z) {
        Intrinsics.m3923c(indexOf, "$this$indexOf");
        Intrinsics.m3923c(string, "string");
        if (z || !(indexOf instanceof String)) {
            return m3698a(indexOf, string, i, indexOf.length(), z, false, 16, null);
        }
        return ((String) indexOf).indexOf(string, i);
    }

    /* renamed from: b */
    public static final int m3678b(@NotNull CharSequence lastIndexOf, @NotNull String string, int i, boolean z) {
        Intrinsics.m3923c(lastIndexOf, "$this$lastIndexOf");
        Intrinsics.m3923c(string, "string");
        if (z || !(lastIndexOf instanceof String)) {
            return m3699a(lastIndexOf, (CharSequence) string, i, 0, z, true);
        }
        return ((String) lastIndexOf).lastIndexOf(string, i);
    }

    /* renamed from: a */
    public static /* synthetic */ boolean m3696a(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return m3697a(charSequence, charSequence2, z);
    }

    /* renamed from: a */
    public static final boolean m3697a(@NotNull CharSequence contains, @NotNull CharSequence other, boolean z) {
        Intrinsics.m3923c(contains, "$this$contains");
        Intrinsics.m3923c(other, "other");
        if (other instanceof String) {
            if (m3694a(contains, (String) other, 0, z, 2, (Object) null) >= 0) {
                return true;
            }
        } else if (m3698a(contains, other, 0, contains.length(), z, false, 16, null) >= 0) {
            return true;
        }
        return false;
    }

    /* renamed from: a */
    public static /* synthetic */ Sequence m3688a(CharSequence charSequence, String[] strArr, int i, boolean z, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        return m3689a(charSequence, strArr, i, z, i2);
    }

    /* renamed from: a */
    public static final Sequence<IntRange> m3689a(CharSequence charSequence, String[] strArr, int i, boolean z, int i2) {
        if (i2 >= 0) {
            return new Strings(charSequence, i, i2, new StringsKt__StringsKt$rangesDelimitedBy$4(_ArraysJvm.m4273a(strArr), z));
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i2 + '.').toString());
    }

    /* renamed from: a */
    public static /* synthetic */ List m3686a(CharSequence charSequence, String[] strArr, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return m3687a(charSequence, strArr, z, i);
    }

    @NotNull
    /* renamed from: a */
    public static final List<String> m3687a(@NotNull CharSequence split, @NotNull String[] delimiters, boolean z, int i) {
        Intrinsics.m3923c(split, "$this$split");
        Intrinsics.m3923c(delimiters, "delimiters");
        if (delimiters.length == 1) {
            boolean z2 = false;
            String str = delimiters[0];
            if (str.length() == 0) {
                z2 = true;
            }
            if (!z2) {
                return m3693a(split, str, z, i);
            }
        }
        Iterable<IntRange> a = _Sequences.m3772a(m3688a(split, delimiters, 0, z, i, 2, null));
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.m4204a(a, 10));
        for (IntRange intRange : a) {
            arrayList.add(m3691a(split, intRange));
        }
        return arrayList;
    }

    /* renamed from: a */
    public static final List<String> m3693a(CharSequence charSequence, String str, boolean z, int i) {
        int i2 = 0;
        if (i >= 0) {
            int a = m3695a(charSequence, str, 0, z);
            if (a == -1 || i == 1) {
                return CollectionsJVM.m4215a(charSequence.toString());
            }
            boolean z2 = i > 0;
            int i3 = 10;
            if (z2) {
                i3 = _Ranges.m3843b(i, 10);
            }
            ArrayList arrayList = new ArrayList(i3);
            do {
                arrayList.add(charSequence.subSequence(i2, a).toString());
                i2 = str.length() + a;
                if (z2 && arrayList.size() == i - 1) {
                    break;
                }
                a = m3695a(charSequence, str, i2, z);
            } while (a != -1);
            arrayList.add(charSequence.subSequence(i2, charSequence.length()).toString());
            return arrayList;
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i + '.').toString());
    }
}
