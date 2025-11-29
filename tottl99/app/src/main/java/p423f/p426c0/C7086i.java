package p423f.p426c0;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import p423f.p427s.C7141j;
import p423f.p427s.C7143l;
import p423f.p427s.C7144m;
import p423f.p427s.C7151t;
import p423f.p437x.p438b.AbstractC7209l;
import p423f.p437x.p439c.AbstractC7236m;
import p423f.p437x.p439c.C7234l;

/* renamed from: f.c0.i */
/* loaded from: classes2.dex */
public class C7086i extends C7085h {

    /* renamed from: f.c0.i$a */
    /* loaded from: classes2.dex */
    public static final class C7087a extends AbstractC7236m implements AbstractC7209l<String, String> {

        /* renamed from: b */
        public static final C7087a f26276b = new C7087a();

        C7087a() {
            super(1);
        }

        @Override // p423f.p437x.p438b.AbstractC7209l
        /* renamed from: d */
        public final String mo21298a(String str) {
            C7234l.m30617e(str, "line");
            return str;
        }
    }

    /* renamed from: f.c0.i$b */
    /* loaded from: classes2.dex */
    public static final class C7088b extends AbstractC7236m implements AbstractC7209l<String, String> {

        /* renamed from: b */
        final /* synthetic */ String f26277b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7088b(String str) {
            super(1);
            this.f26277b = str;
        }

        @Override // p423f.p437x.p438b.AbstractC7209l
        /* renamed from: d */
        public final String mo21298a(String str) {
            C7234l.m30617e(str, "line");
            return this.f26277b + str;
        }
    }

    /* renamed from: b */
    private static final AbstractC7209l<String, String> m30300b(String str) {
        return str.length() == 0 ? C7087a.f26276b : new C7088b(str);
    }

    /* renamed from: c */
    private static final int m30301c(String str) {
        int length = str.length();
        int i = 0;
        while (true) {
            if (i >= length) {
                i = -1;
                break;
            } else if (!C7077b.m30258c(str.charAt(i))) {
                break;
            } else {
                i++;
            }
        }
        return i == -1 ? str.length() : i;
    }

    /* renamed from: d */
    public static final String m30302d(String str, String str2) {
        int m30495p;
        int m30487h;
        Appendable m30517y;
        String str3;
        String mo21298a;
        C7234l.m30617e(str, "$this$replaceIndent");
        C7234l.m30617e(str2, "newIndent");
        List<String> m30352X = C7096q.m30352X(str);
        ArrayList<String> arrayList = new ArrayList();
        for (Object obj : m30352X) {
            if (!C7095p.m30317o((String) obj)) {
                arrayList.add(obj);
            }
        }
        m30495p = C7144m.m30495p(arrayList, 10);
        ArrayList arrayList2 = new ArrayList(m30495p);
        for (String str4 : arrayList) {
            arrayList2.add(Integer.valueOf(m30301c(str4)));
        }
        Integer num = (Integer) C7141j.m30453C(arrayList2);
        int i = 0;
        int intValue = num != null ? num.intValue() : 0;
        int length = str.length() + (str2.length() * m30352X.size());
        AbstractC7209l<String, String> m30300b = m30300b(str2);
        m30487h = C7143l.m30487h(m30352X);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : m30352X) {
            int i2 = i + 1;
            if (i < 0) {
                C7143l.m30494o();
            }
            String str5 = (String) obj2;
            if ((i == 0 || i == m30487h) && C7095p.m30317o(str5)) {
                str3 = null;
            } else {
                String m30379s0 = C7101s.m30379s0(str5, intValue);
                if (m30379s0 != null && (mo21298a = m30300b.mo21298a(m30379s0)) != null) {
                    str5 = mo21298a;
                }
                str3 = str5;
            }
            if (str3 != null) {
                arrayList3.add(str3);
            }
            i = i2;
        }
        m30517y = C7151t.m30517y(arrayList3, new StringBuilder(length), "\n", null, null, 0, null, null, 124, null);
        String sb = ((StringBuilder) m30517y).toString();
        C7234l.m30616d(sb, "mapIndexedNotNull { inde…\"\\n\")\n        .toString()");
        return sb;
    }

    /* renamed from: e */
    public static final String m30303e(String str, String str2, String str3) {
        int m30487h;
        Appendable m30517y;
        int i;
        String mo21298a;
        boolean m30327y;
        C7234l.m30617e(str, "$this$replaceIndentByMargin");
        C7234l.m30617e(str2, "newIndent");
        C7234l.m30617e(str3, "marginPrefix");
        if (!C7095p.m30317o(str3)) {
            List<String> m30352X = C7096q.m30352X(str);
            int length = str.length() + (str2.length() * m30352X.size());
            AbstractC7209l<String, String> m30300b = m30300b(str2);
            m30487h = C7143l.m30487h(m30352X);
            ArrayList arrayList = new ArrayList();
            int i2 = 0;
            for (Object obj : m30352X) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    C7143l.m30494o();
                }
                String str4 = (String) obj;
                String str5 = null;
                if ((i2 != 0 && i2 != m30487h) || !C7095p.m30317o(str4)) {
                    int length2 = str4.length();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= length2) {
                            i = -1;
                            break;
                        } else if (!C7077b.m30258c(str4.charAt(i4))) {
                            i = i4;
                            break;
                        } else {
                            i4++;
                        }
                    }
                    if (i != -1) {
                        int i5 = i;
                        m30327y = C7095p.m30327y(str4, str3, i, false, 4, null);
                        if (m30327y) {
                            Objects.requireNonNull(str4, "null cannot be cast to non-null type java.lang.String");
                            str5 = str4.substring(i5 + str3.length());
                            C7234l.m30616d(str5, "(this as java.lang.String).substring(startIndex)");
                        }
                    }
                    if (str5 != null && (mo21298a = m30300b.mo21298a(str5)) != null) {
                        str4 = mo21298a;
                    }
                    str5 = str4;
                }
                if (str5 != null) {
                    arrayList.add(str5);
                }
                i2 = i3;
            }
            m30517y = C7151t.m30517y(arrayList, new StringBuilder(length), "\n", null, null, 0, null, null, 124, null);
            String sb = ((StringBuilder) m30517y).toString();
            C7234l.m30616d(sb, "mapIndexedNotNull { inde…\"\\n\")\n        .toString()");
            return sb;
        }
        throw new IllegalArgumentException("marginPrefix must be non-blank string.".toString());
    }

    /* renamed from: f */
    public static String m30304f(String str) {
        C7234l.m30617e(str, "$this$trimIndent");
        return m30302d(str, "");
    }

    /* renamed from: g */
    public static final String m30305g(String str, String str2) {
        C7234l.m30617e(str, "$this$trimMargin");
        C7234l.m30617e(str2, "marginPrefix");
        return m30303e(str, "", str2);
    }

    /* renamed from: h */
    public static /* synthetic */ String m30306h(String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str2 = "|";
        }
        return m30305g(str, str2);
    }
}
