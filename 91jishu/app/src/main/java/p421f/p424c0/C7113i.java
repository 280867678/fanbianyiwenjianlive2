package p421f.p424c0;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import p421f.p425s.C7168j;
import p421f.p425s.C7170l;
import p421f.p425s.C7171m;
import p421f.p425s.C7178t;
import p421f.p435x.p436b.AbstractC7236l;
import p421f.p435x.p437c.AbstractC7263m;
import p421f.p435x.p437c.C7261l;

/* renamed from: f.c0.i */
/* loaded from: classes2.dex */
public class C7113i extends C7112h {

    /* renamed from: f.c0.i$a */
    /* loaded from: classes2.dex */
    public static final class C7114a extends AbstractC7263m implements AbstractC7236l<String, String> {

        /* renamed from: b */
        public static final C7114a f29125b = new C7114a();

        C7114a() {
            super(1);
        }

        @Override // p421f.p435x.p436b.AbstractC7236l
        /* renamed from: d */
        public final String mo336a(String str) {
            C7261l.m1863e(str, "line");
            return str;
        }
    }

    /* renamed from: f.c0.i$b */
    /* loaded from: classes2.dex */
    public static final class C7115b extends AbstractC7263m implements AbstractC7236l<String, String> {

        /* renamed from: b */
        final /* synthetic */ String f29126b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7115b(String str) {
            super(1);
            this.f29126b = str;
        }

        @Override // p421f.p435x.p436b.AbstractC7236l
        /* renamed from: d */
        public final String mo336a(String str) {
            C7261l.m1863e(str, "line");
            return this.f29126b + str;
        }
    }

    /* renamed from: b */
    private static final AbstractC7236l<String, String> m2158b(String str) {
        return str.length() == 0 ? C7114a.f29125b : new C7115b(str);
    }

    /* renamed from: c */
    private static final int m2157c(String str) {
        int length = str.length();
        int i = 0;
        while (true) {
            if (i >= length) {
                i = -1;
                break;
            } else if (!C7104b.m2200c(str.charAt(i))) {
                break;
            } else {
                i++;
            }
        }
        return i == -1 ? str.length() : i;
    }

    /* renamed from: d */
    public static final String m2156d(String str, String str2) {
        int m1971p;
        int m1979h;
        Appendable m1949y;
        String str3;
        String mo336a;
        C7261l.m1863e(str, "$this$replaceIndent");
        C7261l.m1863e(str2, "newIndent");
        List<String> m2108X = C7123q.m2108X(str);
        ArrayList<String> arrayList = new ArrayList();
        for (Object obj : m2108X) {
            if (!C7122p.m2143o((String) obj)) {
                arrayList.add(obj);
            }
        }
        m1971p = C7171m.m1971p(arrayList, 10);
        ArrayList arrayList2 = new ArrayList(m1971p);
        for (String str4 : arrayList) {
            arrayList2.add(Integer.valueOf(m2157c(str4)));
        }
        Integer num = (Integer) C7168j.m2013C(arrayList2);
        int i = 0;
        int intValue = num != null ? num.intValue() : 0;
        int length = str.length() + (str2.length() * m2108X.size());
        AbstractC7236l<String, String> m2158b = m2158b(str2);
        m1979h = C7170l.m1979h(m2108X);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : m2108X) {
            int i2 = i + 1;
            if (i < 0) {
                C7170l.m1972o();
            }
            String str5 = (String) obj2;
            if ((i == 0 || i == m1979h) && C7122p.m2143o(str5)) {
                str3 = null;
            } else {
                String m2084s0 = C7128s.m2084s0(str5, intValue);
                if (m2084s0 != null && (mo336a = m2158b.mo336a(m2084s0)) != null) {
                    str5 = mo336a;
                }
                str3 = str5;
            }
            if (str3 != null) {
                arrayList3.add(str3);
            }
            i = i2;
        }
        m1949y = C7178t.m1949y(arrayList3, new StringBuilder(length), "\n", null, null, 0, null, null, 124, null);
        String sb = ((StringBuilder) m1949y).toString();
        C7261l.m1864d(sb, "mapIndexedNotNull { inde…\"\\n\")\n        .toString()");
        return sb;
    }

    /* renamed from: e */
    public static final String m2155e(String str, String str2, String str3) {
        int m1979h;
        Appendable m1949y;
        int i;
        String mo336a;
        boolean m2133y;
        C7261l.m1863e(str, "$this$replaceIndentByMargin");
        C7261l.m1863e(str2, "newIndent");
        C7261l.m1863e(str3, "marginPrefix");
        if (!C7122p.m2143o(str3)) {
            List<String> m2108X = C7123q.m2108X(str);
            int length = str.length() + (str2.length() * m2108X.size());
            AbstractC7236l<String, String> m2158b = m2158b(str2);
            m1979h = C7170l.m1979h(m2108X);
            ArrayList arrayList = new ArrayList();
            int i2 = 0;
            for (Object obj : m2108X) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    C7170l.m1972o();
                }
                String str4 = (String) obj;
                String str5 = null;
                if ((i2 != 0 && i2 != m1979h) || !C7122p.m2143o(str4)) {
                    int length2 = str4.length();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= length2) {
                            i = -1;
                            break;
                        } else if (!C7104b.m2200c(str4.charAt(i4))) {
                            i = i4;
                            break;
                        } else {
                            i4++;
                        }
                    }
                    if (i != -1) {
                        int i5 = i;
                        m2133y = C7122p.m2133y(str4, str3, i, false, 4, null);
                        if (m2133y) {
                            Objects.requireNonNull(str4, "null cannot be cast to non-null type java.lang.String");
                            str5 = str4.substring(i5 + str3.length());
                            C7261l.m1864d(str5, "(this as java.lang.String).substring(startIndex)");
                        }
                    }
                    if (str5 != null && (mo336a = m2158b.mo336a(str5)) != null) {
                        str4 = mo336a;
                    }
                    str5 = str4;
                }
                if (str5 != null) {
                    arrayList.add(str5);
                }
                i2 = i3;
            }
            m1949y = C7178t.m1949y(arrayList, new StringBuilder(length), "\n", null, null, 0, null, null, 124, null);
            String sb = ((StringBuilder) m1949y).toString();
            C7261l.m1864d(sb, "mapIndexedNotNull { inde…\"\\n\")\n        .toString()");
            return sb;
        }
        throw new IllegalArgumentException("marginPrefix must be non-blank string.".toString());
    }

    /* renamed from: f */
    public static String m2154f(String str) {
        C7261l.m1863e(str, "$this$trimIndent");
        return m2156d(str, "");
    }

    /* renamed from: g */
    public static final String m2153g(String str, String str2) {
        C7261l.m1863e(str, "$this$trimMargin");
        C7261l.m1863e(str2, "marginPrefix");
        return m2155e(str, "", str2);
    }

    /* renamed from: h */
    public static /* synthetic */ String m2152h(String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str2 = "|";
        }
        return m2153g(str, str2);
    }
}
