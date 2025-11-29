package p426f.p429c0;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import p426f.p430s.C7510j;
import p426f.p430s.C7512l;
import p426f.p430s.C7513m;
import p426f.p430s.C7520t;
import p426f.p440x.p441b.AbstractC7578l;
import p426f.p440x.p442c.AbstractC7605m;
import p426f.p440x.p442c.C7603l;

/* renamed from: f.c0.i */
/* loaded from: classes2.dex */
public class C7455i extends C7454h {

    /* renamed from: f.c0.i$a */
    /* loaded from: classes2.dex */
    public static final class C7456a extends AbstractC7605m implements AbstractC7578l<String, String> {

        /* renamed from: b */
        public static final C7456a f29883b = new C7456a();

        C7456a() {
            super(1);
        }

        @Override // p426f.p440x.p441b.AbstractC7578l
        /* renamed from: d */
        public final String mo368a(String str) {
            C7603l.m1980e(str, "line");
            return str;
        }
    }

    /* renamed from: f.c0.i$b */
    /* loaded from: classes2.dex */
    public static final class C7457b extends AbstractC7605m implements AbstractC7578l<String, String> {

        /* renamed from: b */
        final /* synthetic */ String f29884b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7457b(String str) {
            super(1);
            this.f29884b = str;
        }

        @Override // p426f.p440x.p441b.AbstractC7578l
        /* renamed from: d */
        public final String mo368a(String str) {
            C7603l.m1980e(str, "line");
            return this.f29884b + str;
        }
    }

    /* renamed from: b */
    private static final AbstractC7578l<String, String> m2285b(String str) {
        return str.length() == 0 ? C7456a.f29883b : new C7457b(str);
    }

    /* renamed from: c */
    private static final int m2284c(String str) {
        int length = str.length();
        int i = 0;
        while (true) {
            if (i >= length) {
                i = -1;
                break;
            } else if (!C7446b.m2329c(str.charAt(i))) {
                break;
            } else {
                i++;
            }
        }
        return i == -1 ? str.length() : i;
    }

    /* renamed from: d */
    public static final String m2283d(String str, String str2) {
        int m2090q;
        int m2098i;
        Appendable m2085A;
        String str3;
        String mo368a;
        C7603l.m1980e(str, "$this$replaceIndent");
        C7603l.m1980e(str2, "newIndent");
        List<String> m2234Y = C7465q.m2234Y(str);
        ArrayList<String> arrayList = new ArrayList();
        for (Object obj : m2234Y) {
            if (!C7464p.m2268p((String) obj)) {
                arrayList.add(obj);
            }
        }
        m2090q = C7513m.m2090q(arrayList, 10);
        ArrayList arrayList2 = new ArrayList(m2090q);
        for (String str4 : arrayList) {
            arrayList2.add(Integer.valueOf(m2284c(str4)));
        }
        Integer num = (Integer) C7510j.m2135E(arrayList2);
        int i = 0;
        int intValue = num != null ? num.intValue() : 0;
        int length = str.length() + (str2.length() * m2234Y.size());
        AbstractC7578l<String, String> m2285b = m2285b(str2);
        m2098i = C7512l.m2098i(m2234Y);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : m2234Y) {
            int i2 = i + 1;
            if (i < 0) {
                C7512l.m2091p();
            }
            String str5 = (String) obj2;
            if ((i == 0 || i == m2098i) && C7464p.m2268p(str5)) {
                str3 = null;
            } else {
                String m2208v0 = C7470s.m2208v0(str5, intValue);
                if (m2208v0 != null && (mo368a = m2285b.mo368a(m2208v0)) != null) {
                    str5 = mo368a;
                }
                str3 = str5;
            }
            if (str3 != null) {
                arrayList3.add(str3);
            }
            i = i2;
        }
        m2085A = C7520t.m2085A(arrayList3, new StringBuilder(length), "\n", null, null, 0, null, null, 124, null);
        String sb = ((StringBuilder) m2085A).toString();
        C7603l.m1981d(sb, "mapIndexedNotNull { inde…\"\\n\")\n        .toString()");
        return sb;
    }

    /* renamed from: e */
    public static final String m2282e(String str, String str2, String str3) {
        int m2098i;
        Appendable m2085A;
        int i;
        String mo368a;
        boolean m2258z;
        C7603l.m1980e(str, "$this$replaceIndentByMargin");
        C7603l.m1980e(str2, "newIndent");
        C7603l.m1980e(str3, "marginPrefix");
        if (!C7464p.m2268p(str3)) {
            List<String> m2234Y = C7465q.m2234Y(str);
            int length = str.length() + (str2.length() * m2234Y.size());
            AbstractC7578l<String, String> m2285b = m2285b(str2);
            m2098i = C7512l.m2098i(m2234Y);
            ArrayList arrayList = new ArrayList();
            int i2 = 0;
            for (Object obj : m2234Y) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    C7512l.m2091p();
                }
                String str4 = (String) obj;
                String str5 = null;
                if ((i2 != 0 && i2 != m2098i) || !C7464p.m2268p(str4)) {
                    int length2 = str4.length();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= length2) {
                            i = -1;
                            break;
                        } else if (!C7446b.m2329c(str4.charAt(i4))) {
                            i = i4;
                            break;
                        } else {
                            i4++;
                        }
                    }
                    if (i != -1) {
                        int i5 = i;
                        m2258z = C7464p.m2258z(str4, str3, i, false, 4, null);
                        if (m2258z) {
                            Objects.requireNonNull(str4, "null cannot be cast to non-null type java.lang.String");
                            str5 = str4.substring(i5 + str3.length());
                            C7603l.m1981d(str5, "(this as java.lang.String).substring(startIndex)");
                        }
                    }
                    if (str5 != null && (mo368a = m2285b.mo368a(str5)) != null) {
                        str4 = mo368a;
                    }
                    str5 = str4;
                }
                if (str5 != null) {
                    arrayList.add(str5);
                }
                i2 = i3;
            }
            m2085A = C7520t.m2085A(arrayList, new StringBuilder(length), "\n", null, null, 0, null, null, 124, null);
            String sb = ((StringBuilder) m2085A).toString();
            C7603l.m1981d(sb, "mapIndexedNotNull { inde…\"\\n\")\n        .toString()");
            return sb;
        }
        throw new IllegalArgumentException("marginPrefix must be non-blank string.".toString());
    }

    /* renamed from: f */
    public static String m2281f(String str) {
        C7603l.m1980e(str, "$this$trimIndent");
        return m2283d(str, "");
    }

    /* renamed from: g */
    public static final String m2280g(String str, String str2) {
        C7603l.m1980e(str, "$this$trimMargin");
        C7603l.m1980e(str2, "marginPrefix");
        return m2282e(str, "", str2);
    }

    /* renamed from: h */
    public static /* synthetic */ String m2279h(String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str2 = "|";
        }
        return m2280g(str, str2);
    }
}
