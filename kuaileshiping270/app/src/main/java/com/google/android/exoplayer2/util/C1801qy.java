package com.google.android.exoplayer2.util;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.util.qy */
/* loaded from: classes5.dex */
public class C1801qy extends C1766py {

    /* renamed from: com.google.android.exoplayer2.util.qy$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o extends AbstractC1943uw implements AbstractC1227aw<CharSequence, Integer, C1795qs<? extends Integer, ? extends Integer>> {
        public final /* synthetic */ List OooO0Oo;
        public final /* synthetic */ boolean OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(List list, boolean z) {
            super(2);
            this.OooO0Oo = list;
            this.OooO0o0 = z;
        }

        public final C1795qs<Integer, Integer> OooO0O0(CharSequence charSequence, int i) {
            C1907tw.OooO0o0(charSequence, "$receiver");
            C1795qs OooOo0 = C1801qy.OooOo0(charSequence, this.OooO0Oo, i, this.OooO0o0, false);
            if (OooOo0 != null) {
                return C1976vs.OooO00o(OooOo0.OooO0OO(), Integer.valueOf(((String) OooOo0.OooO0Oo()).length()));
            }
            return null;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1227aw
        public /* bridge */ /* synthetic */ C1795qs<? extends Integer, ? extends Integer> invoke(CharSequence charSequence, Integer num) {
            return OooO0O0(charSequence, num.intValue());
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.qy$OooO0O0 */
    /* loaded from: classes5.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<C1479hx, String> {
        public final /* synthetic */ CharSequence OooO0Oo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0O0(CharSequence charSequence) {
            super(1);
            this.OooO0Oo = charSequence;
        }

        /* renamed from: OooO0O0 */
        public final String invoke(C1479hx hxVar) {
            C1907tw.OooO0o0(hxVar, "it");
            return C1801qy.OoooOO0(this.OooO0Oo, hxVar);
        }
    }

    public static final boolean OooOOoo(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        C1907tw.OooO0o0(charSequence, "$this$contains");
        C1907tw.OooO0o0(charSequence2, "other");
        if (charSequence2 instanceof String) {
            if (OooOoo(charSequence, (String) charSequence2, 0, z, 2, null) >= 0) {
                return true;
            }
        } else if (OooOoOO(charSequence, charSequence2, 0, charSequence.length(), z, false, 16, null) >= 0) {
            return true;
        }
        return false;
    }

    public static final int OooOo(CharSequence charSequence, char c, int i, boolean z) {
        C1907tw.OooO0o0(charSequence, "$this$indexOf");
        if (z || !(charSequence instanceof String)) {
            return OooOooO(charSequence, new char[]{c}, i, z);
        }
        return ((String) charSequence).indexOf(c, i);
    }

    public static final C1795qs<Integer, String> OooOo0(CharSequence charSequence, Collection<String> collection, int i, boolean z, boolean z2) {
        Object obj;
        Object obj2;
        if (z || collection.size() != 1) {
            C1410fx hxVar = !z2 ? new C1479hx(C1550jx.OooO00o(i, 0), charSequence.length()) : C1550jx.OooO0o(C1550jx.OooO0OO(i, OooOo0o(charSequence)), 0);
            if (charSequence instanceof String) {
                int OooO00o2 = hxVar.OooO00o();
                int OooO0O02 = hxVar.OooO0O0();
                int OooO0OO = hxVar.OooO0OO();
                if (OooO0OO < 0 ? OooO00o2 >= OooO0O02 : OooO00o2 <= OooO0O02) {
                    while (true) {
                        Iterator<T> it = collection.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                obj2 = null;
                                break;
                            }
                            obj2 = it.next();
                            String str = (String) obj2;
                            if (C1766py.OooOOO0(str, 0, (String) charSequence, OooO00o2, str.length(), z)) {
                                break;
                            }
                        }
                        String str2 = (String) obj2;
                        if (str2 == null) {
                            if (OooO00o2 == OooO0O02) {
                                break;
                            }
                            OooO00o2 += OooO0OO;
                        } else {
                            return C1976vs.OooO00o(Integer.valueOf(OooO00o2), str2);
                        }
                    }
                }
            } else {
                int OooO00o3 = hxVar.OooO00o();
                int OooO0O03 = hxVar.OooO0O0();
                int OooO0OO2 = hxVar.OooO0OO();
                if (OooO0OO2 < 0 ? OooO00o3 >= OooO0O03 : OooO00o3 <= OooO0O03) {
                    while (true) {
                        Iterator<T> it2 = collection.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                obj = null;
                                break;
                            }
                            obj = it2.next();
                            String str3 = (String) obj;
                            if (Oooo0oO(str3, 0, charSequence, OooO00o3, str3.length(), z)) {
                                break;
                            }
                        }
                        String str4 = (String) obj;
                        if (str4 == null) {
                            if (OooO00o3 == OooO0O03) {
                                break;
                            }
                            OooO00o3 += OooO0OO2;
                        } else {
                            return C1976vs.OooO00o(Integer.valueOf(OooO00o3), str4);
                        }
                    }
                }
            }
            return null;
        }
        String str5 = (String) C1832rt.OooOo00(collection);
        int OooOoo = !z2 ? OooOoo(charSequence, str5, i, false, 4, null) : Oooo00o(charSequence, str5, i, false, 4, null);
        if (OooOoo < 0) {
            return null;
        }
        return C1976vs.OooO00o(Integer.valueOf(OooOoo), str5);
    }

    public static /* synthetic */ boolean OooOo00(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return OooOOoo(charSequence, charSequence2, z);
    }

    public static final C1479hx OooOo0O(CharSequence charSequence) {
        C1907tw.OooO0o0(charSequence, "$this$indices");
        return new C1479hx(0, charSequence.length() - 1);
    }

    public static final int OooOo0o(CharSequence charSequence) {
        C1907tw.OooO0o0(charSequence, "$this$lastIndex");
        return charSequence.length() - 1;
    }

    public static final int OooOoO(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2) {
        C1410fx hxVar = !z2 ? new C1479hx(C1550jx.OooO00o(i, 0), C1550jx.OooO0OO(i2, charSequence.length())) : C1550jx.OooO0o(C1550jx.OooO0OO(i, OooOo0o(charSequence)), C1550jx.OooO00o(i2, 0));
        if (!(charSequence instanceof String) || !(charSequence2 instanceof String)) {
            int OooO00o2 = hxVar.OooO00o();
            int OooO0O02 = hxVar.OooO0O0();
            int OooO0OO = hxVar.OooO0OO();
            if (OooO0OO >= 0) {
                if (OooO00o2 > OooO0O02) {
                    return -1;
                }
            } else if (OooO00o2 < OooO0O02) {
                return -1;
            }
            while (!Oooo0oO(charSequence2, 0, charSequence, OooO00o2, charSequence2.length(), z)) {
                if (OooO00o2 == OooO0O02) {
                    return -1;
                }
                OooO00o2 += OooO0OO;
            }
            return OooO00o2;
        }
        int OooO00o3 = hxVar.OooO00o();
        int OooO0O03 = hxVar.OooO0O0();
        int OooO0OO2 = hxVar.OooO0OO();
        if (OooO0OO2 >= 0) {
            if (OooO00o3 > OooO0O03) {
                return -1;
            }
        } else if (OooO00o3 < OooO0O03) {
            return -1;
        }
        while (!C1766py.OooOOO0((String) charSequence2, 0, (String) charSequence, OooO00o3, charSequence2.length(), z)) {
            if (OooO00o3 == OooO0O03) {
                return -1;
            }
            OooO00o3 += OooO0OO2;
        }
        return OooO00o3;
    }

    public static final int OooOoO0(CharSequence charSequence, String str, int i, boolean z) {
        C1907tw.OooO0o0(charSequence, "$this$indexOf");
        C1907tw.OooO0o0(str, "string");
        if (z || !(charSequence instanceof String)) {
            return OooOoOO(charSequence, str, i, charSequence.length(), z, false, 16, null);
        }
        return ((String) charSequence).indexOf(str, i);
    }

    public static /* synthetic */ int OooOoOO(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2, int i3, Object obj) {
        return OooOoO(charSequence, charSequence2, i, i2, z, (i3 & 16) != 0 ? false : z2);
    }

    public static /* synthetic */ int OooOoo(CharSequence charSequence, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return OooOoO0(charSequence, str, i, z);
    }

    public static /* synthetic */ int OooOoo0(CharSequence charSequence, char c, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return OooOo(charSequence, c, i, z);
    }

    public static final int OooOooO(CharSequence charSequence, char[] cArr, int i, boolean z) {
        boolean z2;
        C1907tw.OooO0o0(charSequence, "$this$indexOfAny");
        C1907tw.OooO0o0(cArr, "chars");
        if (z || cArr.length != 1 || !(charSequence instanceof String)) {
            int OooO00o2 = C1550jx.OooO00o(i, 0);
            int OooOo0o = OooOo0o(charSequence);
            if (OooO00o2 > OooOo0o) {
                return -1;
            }
            while (true) {
                char charAt = charSequence.charAt(OooO00o2);
                int length = cArr.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        z2 = false;
                        break;
                    } else if (C1376ey.OooO0Oo(cArr[i2], charAt, z)) {
                        z2 = true;
                        break;
                    } else {
                        i2++;
                    }
                }
                if (z2) {
                    return OooO00o2;
                }
                if (OooO00o2 == OooOo0o) {
                    return -1;
                }
                OooO00o2++;
            }
        } else {
            return ((String) charSequence).indexOf(C1406ft.OooO0oO(cArr), i);
        }
    }

    public static final int OooOooo(CharSequence charSequence, char c, int i, boolean z) {
        C1907tw.OooO0o0(charSequence, "$this$lastIndexOf");
        if (z || !(charSequence instanceof String)) {
            return Oooo0(charSequence, new char[]{c}, i, z);
        }
        return ((String) charSequence).lastIndexOf(c, i);
    }

    public static final List<String> Oooo(CharSequence charSequence, String[] strArr, boolean z, int i) {
        C1907tw.OooO0o0(charSequence, "$this$split");
        C1907tw.OooO0o0(strArr, "delimiters");
        boolean z2 = true;
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() != 0) {
                z2 = false;
            }
            if (!z2) {
                return OoooO00(charSequence, str, z, i);
            }
        }
        Iterable<C1479hx> OooO0o = C1266by.OooO0o(Oooo0o(charSequence, strArr, 0, z, i, 2, null));
        ArrayList arrayList = new ArrayList(C1581kt.OooOO0O(OooO0o, 10));
        for (C1479hx hxVar : OooO0o) {
            arrayList.add(OoooOO0(charSequence, hxVar));
        }
        return arrayList;
    }

    public static final int Oooo0(CharSequence charSequence, char[] cArr, int i, boolean z) {
        C1907tw.OooO0o0(charSequence, "$this$lastIndexOfAny");
        C1907tw.OooO0o0(cArr, "chars");
        if (z || cArr.length != 1 || !(charSequence instanceof String)) {
            for (int OooO0OO = C1550jx.OooO0OO(i, OooOo0o(charSequence)); OooO0OO >= 0; OooO0OO--) {
                char charAt = charSequence.charAt(OooO0OO);
                int length = cArr.length;
                boolean z2 = false;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    } else if (C1376ey.OooO0Oo(cArr[i2], charAt, z)) {
                        z2 = true;
                        break;
                    } else {
                        i2++;
                    }
                }
                if (z2) {
                    return OooO0OO;
                }
            }
            return -1;
        }
        return ((String) charSequence).lastIndexOf(C1406ft.OooO0oO(cArr), i);
    }

    public static final int Oooo000(CharSequence charSequence, String str, int i, boolean z) {
        C1907tw.OooO0o0(charSequence, "$this$lastIndexOf");
        C1907tw.OooO0o0(str, "string");
        if (z || !(charSequence instanceof String)) {
            return OooOoO(charSequence, str, i, 0, z, true);
        }
        return ((String) charSequence).lastIndexOf(str, i);
    }

    public static /* synthetic */ int Oooo00O(CharSequence charSequence, char c, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = OooOo0o(charSequence);
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return OooOooo(charSequence, c, i, z);
    }

    public static /* synthetic */ int Oooo00o(CharSequence charSequence, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = OooOo0o(charSequence);
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return Oooo000(charSequence, str, i, z);
    }

    public static final AbstractC1944ux<String> Oooo0O0(CharSequence charSequence) {
        C1907tw.OooO0o0(charSequence, "$this$lineSequence");
        return OoooO(charSequence, new String[]{"\r\n", "\n", "\r"}, false, 0, 6, null);
    }

    public static final List<String> Oooo0OO(CharSequence charSequence) {
        C1907tw.OooO0o0(charSequence, "$this$lines");
        return C1266by.OooO(Oooo0O0(charSequence));
    }

    public static /* synthetic */ AbstractC1944ux Oooo0o(CharSequence charSequence, String[] strArr, int i, boolean z, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        return Oooo0o0(charSequence, strArr, i, z, i2);
    }

    public static final AbstractC1944ux<C1479hx> Oooo0o0(CharSequence charSequence, String[] strArr, int i, boolean z, int i2) {
        Oooo0oo(i2);
        return new C1446gy(charSequence, i, i2, new OooO00o(C1371et.OooO00o(strArr), z));
    }

    public static final boolean Oooo0oO(CharSequence charSequence, int i, CharSequence charSequence2, int i2, int i3, boolean z) {
        C1907tw.OooO0o0(charSequence, "$this$regionMatchesImpl");
        C1907tw.OooO0o0(charSequence2, "other");
        if (i2 < 0 || i < 0 || i > charSequence.length() - i3 || i2 > charSequence2.length() - i3) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (!C1376ey.OooO0Oo(charSequence.charAt(i + i4), charSequence2.charAt(i2 + i4), z)) {
                return false;
            }
        }
        return true;
    }

    public static final void Oooo0oo(int i) {
        if (!(i >= 0)) {
            throw new IllegalArgumentException(("Limit must be non-negative, but was " + i).toString());
        }
    }

    public static /* synthetic */ AbstractC1944ux OoooO(CharSequence charSequence, String[] strArr, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return OoooO0O(charSequence, strArr, z, i);
    }

    public static /* synthetic */ List OoooO0(CharSequence charSequence, String[] strArr, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return Oooo(charSequence, strArr, z, i);
    }

    public static final List<String> OoooO00(CharSequence charSequence, String str, boolean z, int i) {
        Oooo0oo(i);
        int i2 = 0;
        int OooOoO0 = OooOoO0(charSequence, str, 0, z);
        if (OooOoO0 == -1 || i == 1) {
            return C1510it.OooO0O0(charSequence.toString());
        }
        boolean z2 = i > 0;
        int i3 = 10;
        if (z2) {
            i3 = C1550jx.OooO0OO(i, 10);
        }
        ArrayList arrayList = new ArrayList(i3);
        do {
            arrayList.add(charSequence.subSequence(i2, OooOoO0).toString());
            i2 = str.length() + OooOoO0;
            if (z2 && arrayList.size() == i - 1) {
                break;
            }
            OooOoO0 = OooOoO0(charSequence, str, i2, z);
        } while (OooOoO0 != -1);
        arrayList.add(charSequence.subSequence(i2, charSequence.length()).toString());
        return arrayList;
    }

    public static final AbstractC1944ux<String> OoooO0O(CharSequence charSequence, String[] strArr, boolean z, int i) {
        C1907tw.OooO0o0(charSequence, "$this$splitToSequence");
        C1907tw.OooO0o0(strArr, "delimiters");
        return C1266by.OooO0oO(Oooo0o(charSequence, strArr, 0, z, i, 2, null), new OooO0O0(charSequence));
    }

    public static final String OoooOO0(CharSequence charSequence, C1479hx hxVar) {
        C1907tw.OooO0o0(charSequence, "$this$substring");
        C1907tw.OooO0o0(hxVar, "range");
        return charSequence.subSequence(hxVar.getStart().intValue(), hxVar.getEndInclusive().intValue() + 1).toString();
    }

    public static /* synthetic */ String OoooOOO(String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str3 = str;
        }
        return o000oOoO(str, str2, str3);
    }

    public static final String OoooOOo(String str, char c, String str2) {
        C1907tw.OooO0o0(str, "$this$substringAfterLast");
        C1907tw.OooO0o0(str2, "missingDelimiterValue");
        int Oooo00O = Oooo00O(str, c, 0, false, 6, null);
        if (Oooo00O == -1) {
            return str2;
        }
        String substring = str.substring(Oooo00O + 1, str.length());
        C1907tw.OooO0Oo(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }

    public static /* synthetic */ String OoooOo0(String str, char c, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = str;
        }
        return OoooOOo(str, c, str2);
    }

    public static final String OoooOoO(String str, char c, String str2) {
        C1907tw.OooO0o0(str, "$this$substringBefore");
        C1907tw.OooO0o0(str2, "missingDelimiterValue");
        int OooOoo0 = OooOoo0(str, c, 0, false, 6, null);
        if (OooOoo0 == -1) {
            return str2;
        }
        String substring = str.substring(0, OooOoo0);
        C1907tw.OooO0Oo(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }

    public static final String OoooOoo(String str, String str2, String str3) {
        C1907tw.OooO0o0(str, "$this$substringBefore");
        C1907tw.OooO0o0(str2, "delimiter");
        C1907tw.OooO0o0(str3, "missingDelimiterValue");
        int OooOoo = OooOoo(str, str2, 0, false, 6, null);
        if (OooOoo == -1) {
            return str3;
        }
        String substring = str.substring(0, OooOoo);
        C1907tw.OooO0Oo(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }

    public static /* synthetic */ String Ooooo00(String str, char c, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = str;
        }
        return OoooOoO(str, c, str2);
    }

    public static /* synthetic */ String Ooooo0o(String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str3 = str;
        }
        return OoooOoo(str, str2, str3);
    }

    public static final CharSequence OooooO0(CharSequence charSequence) {
        C1907tw.OooO0o0(charSequence, "$this$trim");
        int length = charSequence.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean OooO0OO = C1339dy.OooO0OO(charSequence.charAt(!z ? i : length));
            if (!z) {
                if (!OooO0OO) {
                    z = true;
                } else {
                    i++;
                }
            } else if (!OooO0OO) {
                break;
            } else {
                length--;
            }
        }
        return charSequence.subSequence(i, length + 1);
    }

    public static final String o000oOoO(String str, String str2, String str3) {
        C1907tw.OooO0o0(str, "$this$substringAfter");
        C1907tw.OooO0o0(str2, "delimiter");
        C1907tw.OooO0o0(str3, "missingDelimiterValue");
        int OooOoo = OooOoo(str, str2, 0, false, 6, null);
        if (OooOoo == -1) {
            return str3;
        }
        String substring = str.substring(OooOoo + str2.length(), str.length());
        C1907tw.OooO0Oo(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }
}
