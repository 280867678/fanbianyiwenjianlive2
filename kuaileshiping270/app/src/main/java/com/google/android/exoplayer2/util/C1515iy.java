package com.google.android.exoplayer2.util;

import java.util.ArrayList;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.util.iy */
/* loaded from: classes5.dex */
public class C1515iy extends C1480hy {

    /* renamed from: com.google.android.exoplayer2.util.iy$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<String, String> {
        public static final OooO00o OooO0Oo = new OooO00o();

        public OooO00o() {
            super(1);
        }

        public final String OooO0O0(String str) {
            C1907tw.OooO0o0(str, "line");
            return str;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ String invoke(String str) {
            String str2 = str;
            OooO0O0(str2);
            return str2;
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.iy$OooO0O0 */
    /* loaded from: classes5.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<String, String> {
        public final /* synthetic */ String OooO0Oo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0O0(String str) {
            super(1);
            this.OooO0Oo = str;
        }

        /* renamed from: OooO0O0 */
        public final String invoke(String str) {
            C1907tw.OooO0o0(str, "line");
            return this.OooO0Oo + str;
        }
    }

    public static final AbstractC2015wv<String, String> OooO0O0(String str) {
        return str.length() == 0 ? OooO00o.OooO0Oo : new OooO0O0(str);
    }

    public static final int OooO0OO(String str) {
        int length = str.length();
        int i = 0;
        while (true) {
            if (i >= length) {
                i = -1;
                break;
            } else if (!C1339dy.OooO0OO(str.charAt(i))) {
                break;
            } else {
                i++;
            }
        }
        return i == -1 ? str.length() : i;
    }

    public static final String OooO0Oo(String str, String str2) {
        String invoke;
        C1907tw.OooO0o0(str, "$this$replaceIndent");
        C1907tw.OooO0o0(str2, "newIndent");
        List<String> Oooo0OO = C1801qy.Oooo0OO(str);
        ArrayList<String> arrayList = new ArrayList();
        for (Object obj : Oooo0OO) {
            if (!C1766py.OooOO0o((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(C1581kt.OooOO0O(arrayList, 10));
        for (String str3 : arrayList) {
            arrayList2.add(Integer.valueOf(OooO0OO(str3)));
        }
        Integer num = (Integer) C1832rt.OooOOo(arrayList2);
        int i = 0;
        int intValue = num != null ? num.intValue() : 0;
        int length = str.length() + (str2.length() * Oooo0OO.size());
        AbstractC2015wv<String, String> OooO0O02 = OooO0O0(str2);
        int OooO0o = C1546jt.OooO0o(Oooo0OO);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : Oooo0OO) {
            i++;
            String str4 = null;
            if (i >= 0) {
                String str5 = (String) obj2;
                if (!(i == 0 || i == OooO0o) || !C1766py.OooOO0o(str5)) {
                    String OooooOO = C1874sy.OooooOO(str5, intValue);
                    str4 = (OooooOO == null || (invoke = OooO0O02.invoke(OooooOO)) == null) ? str5 : invoke;
                }
                if (str4 != null) {
                    arrayList3.add(str4);
                }
            } else {
                C1546jt.OooOO0();
                throw null;
            }
        }
        StringBuilder sb = new StringBuilder(length);
        C1832rt.OooOOOo(arrayList3, sb, "\n", null, null, 0, null, null, 124, null);
        String sb2 = sb.toString();
        C1907tw.OooO0Oo(sb2, "mapIndexedNotNull { inde…\"\\n\")\n        .toString()");
        return sb2;
    }

    public static final String OooO0o0(String str) {
        C1907tw.OooO0o0(str, "$this$trimIndent");
        return OooO0Oo(str, "");
    }
}
