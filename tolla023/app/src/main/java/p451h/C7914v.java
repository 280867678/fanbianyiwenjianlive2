package p451h;

import com.arialyy.aria.core.inf.IOptionConstant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p426f.C7477j;
import p426f.C7484o;
import p426f.p429c0.C7464p;
import p426f.p429c0.C7465q;
import p426f.p430s.C7512l;
import p426f.p430s.C7517q;
import p426f.p440x.p442c.C7591b;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p426f.p440x.p442c.p443w.AbstractC7615a;
import p426f.p446z.C7623a;
import p426f.p446z.C7626c;
import p426f.p446z.C7630f;
import p451h.p452k0.C7687b;

/* renamed from: h.v */
/* loaded from: classes2.dex */
public final class C7914v implements Iterable<C7477j<? extends String, ? extends String>>, AbstractC7615a {

    /* renamed from: a */
    public static final C7916b f31036a = new C7916b(null);

    /* renamed from: b */
    private final String[] f31037b;

    /* renamed from: h.v$a */
    /* loaded from: classes2.dex */
    public static final class C7915a {

        /* renamed from: a */
        private final List<String> f31038a = new ArrayList(20);

        /* renamed from: a */
        public final C7915a m843a(String str, String str2) {
            C7603l.m1980e(str, "name");
            C7603l.m1980e(str2, "value");
            C7916b c7916b = C7914v.f31036a;
            c7916b.m830d(str);
            c7916b.m829e(str2, str);
            m840d(str, str2);
            return this;
        }

        /* renamed from: b */
        public final C7915a m842b(C7914v c7914v) {
            C7603l.m1980e(c7914v, IOptionConstant.headers);
            int size = c7914v.size();
            for (int i = 0; i < size; i++) {
                m840d(c7914v.m848c(i), c7914v.m845f(i));
            }
            return this;
        }

        /* renamed from: c */
        public final C7915a m841c(String str) {
            int m2243P;
            C7603l.m1980e(str, "line");
            m2243P = C7465q.m2243P(str, ':', 1, false, 4, null);
            if (m2243P != -1) {
                String substring = str.substring(0, m2243P);
                C7603l.m1981d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                String substring2 = str.substring(m2243P + 1);
                C7603l.m1981d(substring2, "(this as java.lang.String).substring(startIndex)");
                m840d(substring, substring2);
            } else {
                if (str.charAt(0) == ':') {
                    str = str.substring(1);
                    C7603l.m1981d(str, "(this as java.lang.String).substring(startIndex)");
                }
                m840d("", str);
            }
            return this;
        }

        /* renamed from: d */
        public final C7915a m840d(String str, String str2) {
            CharSequence m2212u0;
            C7603l.m1980e(str, "name");
            C7603l.m1980e(str2, "value");
            this.f31038a.add(str);
            List<String> list = this.f31038a;
            m2212u0 = C7465q.m2212u0(str2);
            list.add(m2212u0.toString());
            return this;
        }

        /* renamed from: e */
        public final C7915a m839e(String str, String str2) {
            C7603l.m1980e(str, "name");
            C7603l.m1980e(str2, "value");
            C7914v.f31036a.m830d(str);
            m840d(str, str2);
            return this;
        }

        /* renamed from: f */
        public final C7914v m838f() {
            Object[] array = this.f31038a.toArray(new String[0]);
            Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
            return new C7914v((String[]) array, null);
        }

        /* JADX WARN: Incorrect condition in loop: B:8:0x0036 */
        /* renamed from: g */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final String m837g(String str) {
            C7623a m1916e;
            C7623a m1914g;
            boolean m2271m;
            C7603l.m1980e(str, "name");
            m1916e = C7630f.m1916e(this.f31038a.size() - 2, 0);
            m1914g = C7630f.m1914g(m1916e, 2);
            int m1937b = m1914g.m1937b();
            int m1936c = m1914g.m1936c();
            int m1935d = m1914g.m1935d();
            if (m1935d >= 0) {
                if (m1937b > m1936c) {
                    return null;
                }
            } else if (m1937b < m1936c) {
                return null;
            }
            while (!m2271m) {
                if (m1937b == m1936c) {
                    return null;
                }
                m1937b += m1935d;
            }
            return this.f31038a.get(m1937b + 1);
        }

        /* renamed from: h */
        public final List<String> m836h() {
            return this.f31038a;
        }

        /* renamed from: i */
        public final C7915a m835i(String str) {
            boolean m2271m;
            C7603l.m1980e(str, "name");
            int i = 0;
            while (i < this.f31038a.size()) {
                m2271m = C7464p.m2271m(str, this.f31038a.get(i), true);
                if (m2271m) {
                    this.f31038a.remove(i);
                    this.f31038a.remove(i);
                    i -= 2;
                }
                i += 2;
            }
            return this;
        }

        /* renamed from: j */
        public final C7915a m834j(String str, String str2) {
            C7603l.m1980e(str, "name");
            C7603l.m1980e(str2, "value");
            C7916b c7916b = C7914v.f31036a;
            c7916b.m830d(str);
            c7916b.m829e(str2, str);
            m835i(str);
            m840d(str, str2);
            return this;
        }
    }

    /* renamed from: h.v$b */
    /* loaded from: classes2.dex */
    public static final class C7916b {
        private C7916b() {
        }

        public /* synthetic */ C7916b(C7598g c7598g) {
            this();
        }

        /* renamed from: d */
        public final void m830d(String str) {
            if (str.length() > 0) {
                int length = str.length();
                for (int i = 0; i < length; i++) {
                    char charAt = str.charAt(i);
                    if (!('!' <= charAt && '~' >= charAt)) {
                        throw new IllegalArgumentException(C7687b.m1601q("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(charAt), Integer.valueOf(i), str).toString());
                    }
                }
                return;
            }
            throw new IllegalArgumentException("name is empty".toString());
        }

        /* renamed from: e */
        public final void m829e(String str, String str2) {
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char charAt = str.charAt(i);
                if (!(charAt == '\t' || (' ' <= charAt && '~' >= charAt))) {
                    throw new IllegalArgumentException(C7687b.m1601q("Unexpected char %#04x at %d in %s value: %s", Integer.valueOf(charAt), Integer.valueOf(i), str2, str).toString());
                }
            }
        }

        /* JADX WARN: Incorrect condition in loop: B:8:0x0026 */
        /* renamed from: f */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final String m828f(String[] strArr, String str) {
            C7623a m1916e;
            C7623a m1914g;
            boolean m2271m;
            m1916e = C7630f.m1916e(strArr.length - 2, 0);
            m1914g = C7630f.m1914g(m1916e, 2);
            int m1937b = m1914g.m1937b();
            int m1936c = m1914g.m1936c();
            int m1935d = m1914g.m1935d();
            if (m1935d >= 0) {
                if (m1937b > m1936c) {
                    return null;
                }
            } else if (m1937b < m1936c) {
                return null;
            }
            while (!m2271m) {
                if (m1937b == m1936c) {
                    return null;
                }
                m1937b += m1935d;
            }
            return strArr[m1937b + 1];
        }

        /* renamed from: g */
        public final C7914v m827g(String... strArr) {
            C7626c m1913h;
            C7623a m1914g;
            CharSequence m2212u0;
            C7603l.m1980e(strArr, "namesAndValues");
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
                    m2212u0 = C7465q.m2212u0(str);
                    strArr2[i] = m2212u0.toString();
                }
                m1913h = C7630f.m1913h(0, strArr2.length);
                m1914g = C7630f.m1914g(m1913h, 2);
                int m1937b = m1914g.m1937b();
                int m1936c = m1914g.m1936c();
                int m1935d = m1914g.m1935d();
                if (m1935d < 0 ? m1937b >= m1936c : m1937b <= m1936c) {
                    while (true) {
                        String str2 = strArr2[m1937b];
                        String str3 = strArr2[m1937b + 1];
                        m830d(str2);
                        m829e(str3, str2);
                        if (m1937b == m1936c) {
                            break;
                        }
                        m1937b += m1935d;
                    }
                }
                return new C7914v(strArr2, null);
            }
            throw new IllegalArgumentException("Expected alternating header names and values".toString());
        }
    }

    private C7914v(String[] strArr) {
        this.f31037b = strArr;
    }

    public /* synthetic */ C7914v(String[] strArr, C7598g c7598g) {
        this(strArr);
    }

    /* renamed from: e */
    public static final C7914v m846e(String... strArr) {
        return f31036a.m827g(strArr);
    }

    /* renamed from: b */
    public final String m849b(String str) {
        C7603l.m1980e(str, "name");
        return f31036a.m828f(this.f31037b, str);
    }

    /* renamed from: c */
    public final String m848c(int i) {
        return this.f31037b[i * 2];
    }

    /* renamed from: d */
    public final C7915a m847d() {
        C7915a c7915a = new C7915a();
        C7517q.m2086u(c7915a.m836h(), this.f31037b);
        return c7915a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C7914v) && Arrays.equals(this.f31037b, ((C7914v) obj).f31037b);
    }

    /* renamed from: f */
    public final String m845f(int i) {
        return this.f31037b[(i * 2) + 1];
    }

    /* renamed from: g */
    public final List<String> m844g(String str) {
        List<String> m2100g;
        boolean m2271m;
        C7603l.m1980e(str, "name");
        int size = size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            m2271m = C7464p.m2271m(str, m848c(i), true);
            if (m2271m) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(m845f(i));
            }
        }
        if (arrayList == null) {
            m2100g = C7512l.m2100g();
            return m2100g;
        }
        List<String> unmodifiableList = Collections.unmodifiableList(arrayList);
        C7603l.m1981d(unmodifiableList, "Collections.unmodifiableList(result)");
        return unmodifiableList;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f31037b);
    }

    @Override // java.lang.Iterable
    public Iterator<C7477j<? extends String, ? extends String>> iterator() {
        int size = size();
        C7477j[] c7477jArr = new C7477j[size];
        for (int i = 0; i < size; i++) {
            c7477jArr[i] = C7484o.m2193a(m848c(i), m845f(i));
        }
        return C7591b.m1996a(c7477jArr);
    }

    public final int size() {
        return this.f31037b.length / 2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int size = size();
        for (int i = 0; i < size; i++) {
            sb.append(m848c(i));
            sb.append(": ");
            sb.append(m845f(i));
            sb.append("\n");
        }
        String sb2 = sb.toString();
        C7603l.m1981d(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }
}
