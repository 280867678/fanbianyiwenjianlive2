package com.google.android.exoplayer2.util;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.util.kh */
/* loaded from: classes6.dex */
public final class C1571kh {
    public static final OooO00o OooO00o = new OooO00o();

    /* renamed from: com.google.android.exoplayer2.util.kh$OooO00o */
    /* loaded from: classes6.dex */
    public static final class OooO00o implements Comparator<s80> {
        /* renamed from: OooO00o */
        public int compare(s80 s80Var, s80 s80Var2) {
            if (s80Var.getStart() == s80Var2.getStart()) {
                if (s80Var.OooO00o() < s80Var2.OooO00o()) {
                    return 1;
                }
                return s80Var.OooO00o() == s80Var2.OooO00o() ? 0 : -1;
            } else if (s80Var.getStart() < s80Var2.getStart()) {
                return -1;
            } else {
                return s80Var.getStart() == s80Var2.getStart() ? 0 : 1;
            }
        }
    }

    public static String[] OooO00o(String str, List<AbstractC1786qh> list) {
        if (list != null) {
            for (AbstractC1786qh qhVar : list) {
                if (!(qhVar == null || qhVar.OooO00o() == null || !qhVar.OooO00o().contains(str))) {
                    return qhVar.OooO0O0(str);
                }
            }
        }
        throw new IllegalArgumentException("No pinyin dict contains word: " + str);
    }

    public static String OooO0O0(String str, t80 t80Var, List<AbstractC1786qh> list, String str2, AbstractC1821rh rhVar) {
        if (str == null || str.length() == 0) {
            return str;
        }
        if (t80Var == null || rhVar == null) {
            StringBuffer stringBuffer = new StringBuffer();
            for (int i = 0; i < str.length(); i++) {
                stringBuffer.append(C1606lh.OooO0Oo(str.charAt(i)));
                if (i != str.length() - 1) {
                    stringBuffer.append(str2);
                }
            }
            return stringBuffer.toString();
        }
        List<s80> OooO00o2 = rhVar.OooO00o(t80Var.OooO00o(str));
        Collections.sort(OooO00o2, OooO00o);
        StringBuffer stringBuffer2 = new StringBuffer();
        int i2 = 0;
        int i3 = 0;
        while (i2 < str.length()) {
            if (i3 >= OooO00o2.size() || i2 != OooO00o2.get(i3).getStart()) {
                stringBuffer2.append(C1606lh.OooO0Oo(str.charAt(i2)));
                i2++;
            } else {
                String[] OooO00o3 = OooO00o(OooO00o2.get(i3).OooO0O0(), list);
                for (int i4 = 0; i4 < OooO00o3.length; i4++) {
                    stringBuffer2.append(OooO00o3[i4].toUpperCase());
                    if (i4 != OooO00o3.length - 1) {
                        stringBuffer2.append(str2);
                    }
                }
                i2 += OooO00o2.get(i3).OooO00o();
                i3++;
            }
            if (i2 != str.length()) {
                stringBuffer2.append(str2);
            }
        }
        return stringBuffer2.toString();
    }
}
