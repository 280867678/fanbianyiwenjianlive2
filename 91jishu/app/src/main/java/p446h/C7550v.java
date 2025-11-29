package p446h;

import com.arialyy.aria.core.inf.IOptionConstant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p421f.C7135j;
import p421f.C7142o;
import p421f.p424c0.C7122p;
import p421f.p424c0.C7123q;
import p421f.p425s.C7170l;
import p421f.p425s.C7175q;
import p421f.p435x.p437c.C7249b;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import p421f.p435x.p437c.p438v.AbstractC7272a;
import p421f.p441z.C7280a;
import p421f.p441z.C7283c;
import p421f.p441z.C7287f;
import p446h.p447i0.C7340b;

/* renamed from: h.v */
/* loaded from: classes2.dex */
public final class C7550v implements Iterable<C7135j<? extends String, ? extends String>>, AbstractC7272a {

    /* renamed from: a */
    public static final C7552b f30174a = new C7552b(null);

    /* renamed from: b */
    private final String[] f30175b;

    /* renamed from: h.v$a */
    /* loaded from: classes2.dex */
    public static final class C7551a {

        /* renamed from: a */
        private final List<String> f30176a = new ArrayList(20);

        /* renamed from: a */
        public final C7551a m795a(String str, String str2) {
            C7261l.m1863e(str, "name");
            C7261l.m1863e(str2, "value");
            C7552b c7552b = C7550v.f30174a;
            c7552b.m782d(str);
            c7552b.m781e(str2, str);
            m792d(str, str2);
            return this;
        }

        /* renamed from: b */
        public final C7551a m794b(C7550v c7550v) {
            C7261l.m1863e(c7550v, IOptionConstant.headers);
            int size = c7550v.size();
            for (int i = 0; i < size; i++) {
                m792d(c7550v.m800c(i), c7550v.m797f(i));
            }
            return this;
        }

        /* renamed from: c */
        public final C7551a m793c(String str) {
            int m2117O;
            C7261l.m1863e(str, "line");
            m2117O = C7123q.m2117O(str, ':', 1, false, 4, null);
            if (m2117O != -1) {
                String substring = str.substring(0, m2117O);
                C7261l.m1864d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                String substring2 = str.substring(m2117O + 1);
                C7261l.m1864d(substring2, "(this as java.lang.String).substring(startIndex)");
                m792d(substring, substring2);
            } else {
                if (str.charAt(0) == ':') {
                    str = str.substring(1);
                    C7261l.m1864d(str, "(this as java.lang.String).substring(startIndex)");
                }
                m792d("", str);
            }
            return this;
        }

        /* renamed from: d */
        public final C7551a m792d(String str, String str2) {
            CharSequence m2088r0;
            C7261l.m1863e(str, "name");
            C7261l.m1863e(str2, "value");
            this.f30176a.add(str);
            List<String> list = this.f30176a;
            m2088r0 = C7123q.m2088r0(str2);
            list.add(m2088r0.toString());
            return this;
        }

        /* renamed from: e */
        public final C7551a m791e(String str, String str2) {
            C7261l.m1863e(str, "name");
            C7261l.m1863e(str2, "value");
            C7550v.f30174a.m782d(str);
            m792d(str, str2);
            return this;
        }

        /* renamed from: f */
        public final C7550v m790f() {
            Object[] array = this.f30176a.toArray(new String[0]);
            Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
            return new C7550v((String[]) array, null);
        }

        /* JADX WARN: Incorrect condition in loop: B:8:0x0036 */
        /* renamed from: g */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final String m789g(String str) {
            C7280a m1799e;
            C7280a m1797g;
            boolean m2145m;
            C7261l.m1863e(str, "name");
            m1799e = C7287f.m1799e(this.f30176a.size() - 2, 0);
            m1797g = C7287f.m1797g(m1799e, 2);
            int m1820b = m1797g.m1820b();
            int m1819c = m1797g.m1819c();
            int m1818d = m1797g.m1818d();
            if (m1818d >= 0) {
                if (m1820b > m1819c) {
                    return null;
                }
            } else if (m1820b < m1819c) {
                return null;
            }
            while (!m2145m) {
                if (m1820b == m1819c) {
                    return null;
                }
                m1820b += m1818d;
            }
            return this.f30176a.get(m1820b + 1);
        }

        /* renamed from: h */
        public final List<String> m788h() {
            return this.f30176a;
        }

        /* renamed from: i */
        public final C7551a m787i(String str) {
            boolean m2145m;
            C7261l.m1863e(str, "name");
            int i = 0;
            while (i < this.f30176a.size()) {
                m2145m = C7122p.m2145m(str, this.f30176a.get(i), true);
                if (m2145m) {
                    this.f30176a.remove(i);
                    this.f30176a.remove(i);
                    i -= 2;
                }
                i += 2;
            }
            return this;
        }

        /* renamed from: j */
        public final C7551a m786j(String str, String str2) {
            C7261l.m1863e(str, "name");
            C7261l.m1863e(str2, "value");
            C7552b c7552b = C7550v.f30174a;
            c7552b.m782d(str);
            c7552b.m781e(str2, str);
            m787i(str);
            m792d(str, str2);
            return this;
        }
    }

    /* renamed from: h.v$b */
    /* loaded from: classes2.dex */
    public static final class C7552b {
        private C7552b() {
        }

        public /* synthetic */ C7552b(C7256g c7256g) {
            this();
        }

        /* renamed from: d */
        public final void m782d(String str) {
            if (str.length() > 0) {
                int length = str.length();
                for (int i = 0; i < length; i++) {
                    char charAt = str.charAt(i);
                    if (!('!' <= charAt && '~' >= charAt)) {
                        throw new IllegalArgumentException(C7340b.m1499q("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(charAt), Integer.valueOf(i), str).toString());
                    }
                }
                return;
            }
            throw new IllegalArgumentException("name is empty".toString());
        }

        /* renamed from: e */
        public final void m781e(String str, String str2) {
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char charAt = str.charAt(i);
                if (!(charAt == '\t' || (' ' <= charAt && '~' >= charAt))) {
                    throw new IllegalArgumentException(C7340b.m1499q("Unexpected char %#04x at %d in %s value: %s", Integer.valueOf(charAt), Integer.valueOf(i), str2, str).toString());
                }
            }
        }

        /* JADX WARN: Incorrect condition in loop: B:8:0x0026 */
        /* renamed from: f */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final String m780f(String[] strArr, String str) {
            C7280a m1799e;
            C7280a m1797g;
            boolean m2145m;
            m1799e = C7287f.m1799e(strArr.length - 2, 0);
            m1797g = C7287f.m1797g(m1799e, 2);
            int m1820b = m1797g.m1820b();
            int m1819c = m1797g.m1819c();
            int m1818d = m1797g.m1818d();
            if (m1818d >= 0) {
                if (m1820b > m1819c) {
                    return null;
                }
            } else if (m1820b < m1819c) {
                return null;
            }
            while (!m2145m) {
                if (m1820b == m1819c) {
                    return null;
                }
                m1820b += m1818d;
            }
            return strArr[m1820b + 1];
        }

        /* renamed from: g */
        public final C7550v m779g(String... strArr) {
            C7283c m1796h;
            C7280a m1797g;
            CharSequence m2088r0;
            C7261l.m1863e(strArr, "namesAndValues");
            if (strArr.length % 2 == 0) {
                Object clone = strArr.clone();
                Objects.requireNonNull(clone, "null cannot be cast to non-null type kotlin.Array<kotlin.String>");
                String[] strArr2 = (String[]) clone;
                int length = strArr2.length;
                for (int i = 0; i < length; i++) {
                    if (!(strArr2[i] != null)) {
                        throw new IllegalArgumentException("Headers cannot be null".toString());
                    }
                    String str = strArr2[i];
                    Objects.requireNonNull(str, "null cannot be cast to non-null type kotlin.CharSequence");
                    m2088r0 = C7123q.m2088r0(str);
                    strArr2[i] = m2088r0.toString();
                }
                m1796h = C7287f.m1796h(0, strArr2.length);
                m1797g = C7287f.m1797g(m1796h, 2);
                int m1820b = m1797g.m1820b();
                int m1819c = m1797g.m1819c();
                int m1818d = m1797g.m1818d();
                if (m1818d < 0 ? m1820b >= m1819c : m1820b <= m1819c) {
                    while (true) {
                        String str2 = strArr2[m1820b];
                        String str3 = strArr2[m1820b + 1];
                        m782d(str2);
                        m781e(str3, str2);
                        if (m1820b == m1819c) {
                            break;
                        }
                        m1820b += m1818d;
                    }
                }
                return new C7550v(strArr2, null);
            }
            throw new IllegalArgumentException("Expected alternating header names and values".toString());
        }
    }

    private C7550v(String[] strArr) {
        this.f30175b = strArr;
    }

    public /* synthetic */ C7550v(String[] strArr, C7256g c7256g) {
        this(strArr);
    }

    /* renamed from: e */
    public static final C7550v m798e(String... strArr) {
        return f30174a.m779g(strArr);
    }

    /* renamed from: b */
    public final String m801b(String str) {
        C7261l.m1863e(str, "name");
        return f30174a.m780f(this.f30175b, str);
    }

    /* renamed from: c */
    public final String m800c(int i) {
        return this.f30175b[i * 2];
    }

    /* renamed from: d */
    public final C7551a m799d() {
        C7551a c7551a = new C7551a();
        C7175q.m1968s(c7551a.m788h(), this.f30175b);
        return c7551a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C7550v) && Arrays.equals(this.f30175b, ((C7550v) obj).f30175b);
    }

    /* renamed from: f */
    public final String m797f(int i) {
        return this.f30175b[(i * 2) + 1];
    }

    /* renamed from: g */
    public final List<String> m796g(String str) {
        List<String> m1981f;
        boolean m2145m;
        C7261l.m1863e(str, "name");
        int size = size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            m2145m = C7122p.m2145m(str, m800c(i), true);
            if (m2145m) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(m797f(i));
            }
        }
        if (arrayList == null) {
            m1981f = C7170l.m1981f();
            return m1981f;
        }
        List<String> unmodifiableList = Collections.unmodifiableList(arrayList);
        C7261l.m1864d(unmodifiableList, "Collections.unmodifiableList(result)");
        return unmodifiableList;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f30175b);
    }

    @Override // java.lang.Iterable
    public Iterator<C7135j<? extends String, ? extends String>> iterator() {
        int size = size();
        C7135j[] c7135jArr = new C7135j[size];
        for (int i = 0; i < size; i++) {
            c7135jArr[i] = C7142o.m2069a(m800c(i), m797f(i));
        }
        return C7249b.m1879a(c7135jArr);
    }

    public final int size() {
        return this.f30175b.length / 2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int size = size();
        for (int i = 0; i < size; i++) {
            sb.append(m800c(i));
            sb.append(": ");
            sb.append(m797f(i));
            sb.append("\n");
        }
        String sb2 = sb.toString();
        C7261l.m1864d(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }
}
