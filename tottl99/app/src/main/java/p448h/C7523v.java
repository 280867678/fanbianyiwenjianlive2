package p448h;

import com.arialyy.aria.core.inf.IOptionConstant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p423f.C7108j;
import p423f.C7115o;
import p423f.p426c0.C7095p;
import p423f.p426c0.C7096q;
import p423f.p427s.C7143l;
import p423f.p427s.C7148q;
import p423f.p437x.p439c.C7222b;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p423f.p437x.p439c.p440v.AbstractC7245a;
import p423f.p443z.C7253a;
import p423f.p443z.C7256c;
import p423f.p443z.C7260f;
import p448h.p449i0.C7313b;

/* renamed from: h.v */
/* loaded from: classes2.dex */
public final class C7523v implements Iterable<C7108j<? extends String, ? extends String>>, AbstractC7245a {

    /* renamed from: a */
    public static final C7525b f27325a = new C7525b(null);

    /* renamed from: b */
    private final String[] f27326b;

    /* renamed from: h.v$a */
    /* loaded from: classes2.dex */
    public static final class C7524a {

        /* renamed from: a */
        private final List<String> f27327a = new ArrayList(20);

        /* renamed from: a */
        public final C7524a mo25874a(String str, String str2) {
            C7234l.m30617e(str, "name");
            C7234l.m30617e(str2, "value");
            C7525b c7525b = C7523v.f27325a;
            c7525b.m31891d(str);
            c7525b.m31892e(str2, str);
            mo25877d(str, str2);
            return this;
        }

        /* renamed from: b */
        public final C7524a mo25875b(C7523v c7523v) {
            C7234l.m30617e(c7523v, IOptionConstant.headers);
            int size = c7523v.size();
            for (int i = 0; i < size; i++) {
                mo25877d(c7523v.mo25865c(i), c7523v.mo25868f(i));
            }
            return this;
        }

        /* renamed from: c */
        public final C7524a mo25876c(String str) {
            int m30343O;
            C7234l.m30617e(str, "line");
            m30343O = C7096q.m30343O(str, ':', 1, false, 4, null);
            if (m30343O != -1) {
                String substring = str.substring(0, m30343O);
                C7234l.m30616d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                String substring2 = str.substring(m30343O + 1);
                C7234l.m30616d(substring2, "(this as java.lang.String).substring(startIndex)");
                mo25877d(substring, substring2);
            } else {
                if (str.charAt(0) == ':') {
                    str = str.substring(1);
                    C7234l.m30616d(str, "(this as java.lang.String).substring(startIndex)");
                }
                mo25877d("", str);
            }
            return this;
        }

        /* renamed from: d */
        public final C7524a mo25877d(String str, String str2) {
            CharSequence m30372r0;
            C7234l.m30617e(str, "name");
            C7234l.m30617e(str2, "value");
            this.f27327a.add(str);
            List<String> list = this.f27327a;
            m30372r0 = C7096q.m30372r0(str2);
            list.add(m30372r0.toString());
            return this;
        }

        /* renamed from: e */
        public final C7524a mo25878e(String str, String str2) {
            C7234l.m30617e(str, "name");
            C7234l.m30617e(str2, "value");
            C7523v.f27325a.m31891d(str);
            mo25877d(str, str2);
            return this;
        }

        /* renamed from: f */
        public final C7523v mo25879f() {
            Object[] array = this.f27327a.toArray(new String[0]);
            Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
            return new C7523v((String[]) array, null);
        }

        /* JADX WARN: Incorrect condition in loop: B:8:0x0036 */
        /* renamed from: g */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final String mo25880g(String str) {
            C7253a m30691e;
            C7253a m30693g;
            boolean m30315m;
            C7234l.m30617e(str, "name");
            m30691e = C7260f.m30691e(this.f27327a.size() - 2, 0);
            m30693g = C7260f.m30693g(m30691e, 2);
            int mo25046b = m30693g.mo25046b();
            int mo25047c = m30693g.mo25047c();
            int mo25048d = m30693g.mo25048d();
            if (mo25048d >= 0) {
                if (mo25046b > mo25047c) {
                    return null;
                }
            } else if (mo25046b < mo25047c) {
                return null;
            }
            while (!m30315m) {
                if (mo25046b == mo25047c) {
                    return null;
                }
                mo25046b += mo25048d;
            }
            return this.f27327a.get(mo25046b + 1);
        }

        /* renamed from: h */
        public final List<String> mo25881h() {
            return this.f27327a;
        }

        /* renamed from: i */
        public final C7524a mo25882i(String str) {
            boolean m30315m;
            C7234l.m30617e(str, "name");
            int i = 0;
            while (i < this.f27327a.size()) {
                m30315m = C7095p.m30315m(str, this.f27327a.get(i), true);
                if (m30315m) {
                    this.f27327a.remove(i);
                    this.f27327a.remove(i);
                    i -= 2;
                }
                i += 2;
            }
            return this;
        }

        /* renamed from: j */
        public final C7524a mo25883j(String str, String str2) {
            C7234l.m30617e(str, "name");
            C7234l.m30617e(str2, "value");
            C7525b c7525b = C7523v.f27325a;
            c7525b.m31891d(str);
            c7525b.m31892e(str2, str);
            mo25882i(str);
            mo25877d(str, str2);
            return this;
        }
    }

    /* renamed from: h.v$b */
    /* loaded from: classes2.dex */
    public static final class C7525b {
        private C7525b() {
        }

        public /* synthetic */ C7525b(C7229g c7229g) {
            this();
        }

        /* renamed from: d */
        public final void m31891d(String str) {
            if (str.length() > 0) {
                int length = str.length();
                for (int i = 0; i < length; i++) {
                    char charAt = str.charAt(i);
                    if (!('!' <= charAt && '~' >= charAt)) {
                        throw new IllegalArgumentException(C7313b.m31015q("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(charAt), Integer.valueOf(i), str).toString());
                    }
                }
                return;
            }
            throw new IllegalArgumentException("name is empty".toString());
        }

        /* renamed from: e */
        public final void m31892e(String str, String str2) {
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char charAt = str.charAt(i);
                if (!(charAt == '\t' || (' ' <= charAt && '~' >= charAt))) {
                    throw new IllegalArgumentException(C7313b.m31015q("Unexpected char %#04x at %d in %s value: %s", Integer.valueOf(charAt), Integer.valueOf(i), str2, str).toString());
                }
            }
        }

        /* JADX WARN: Incorrect condition in loop: B:8:0x0026 */
        /* renamed from: f */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final String m31893f(String[] strArr, String str) {
            C7253a m30691e;
            C7253a m30693g;
            boolean m30315m;
            m30691e = C7260f.m30691e(strArr.length - 2, 0);
            m30693g = C7260f.m30693g(m30691e, 2);
            int mo25046b = m30693g.mo25046b();
            int mo25047c = m30693g.mo25047c();
            int mo25048d = m30693g.mo25048d();
            if (mo25048d >= 0) {
                if (mo25046b > mo25047c) {
                    return null;
                }
            } else if (mo25046b < mo25047c) {
                return null;
            }
            while (!m30315m) {
                if (mo25046b == mo25047c) {
                    return null;
                }
                mo25046b += mo25048d;
            }
            return strArr[mo25046b + 1];
        }

        /* renamed from: g */
        public final C7523v mo25884g(String... strArr) {
            C7256c m30694h;
            C7253a m30693g;
            CharSequence m30372r0;
            C7234l.m30617e(strArr, "namesAndValues");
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
                    m30372r0 = C7096q.m30372r0(str);
                    strArr2[i] = m30372r0.toString();
                }
                m30694h = C7260f.m30694h(0, strArr2.length);
                m30693g = C7260f.m30693g(m30694h, 2);
                int mo25046b = m30693g.mo25046b();
                int mo25047c = m30693g.mo25047c();
                int mo25048d = m30693g.mo25048d();
                if (mo25048d < 0 ? mo25046b >= mo25047c : mo25046b <= mo25047c) {
                    while (true) {
                        String str2 = strArr2[mo25046b];
                        String str3 = strArr2[mo25046b + 1];
                        m31891d(str2);
                        m31892e(str3, str2);
                        if (mo25046b == mo25047c) {
                            break;
                        }
                        mo25046b += mo25048d;
                    }
                }
                return new C7523v(strArr2, null);
            }
            throw new IllegalArgumentException("Expected alternating header names and values".toString());
        }
    }

    private C7523v(String[] strArr) {
        this.f27326b = strArr;
    }

    public /* synthetic */ C7523v(String[] strArr, C7229g c7229g) {
        this(strArr);
    }

    /* renamed from: e */
    public static final C7523v m31872e(String... strArr) {
        return f27325a.mo25884g(strArr);
    }

    /* renamed from: b */
    public final String mo25864b(String str) {
        C7234l.m30617e(str, "name");
        return f27325a.m31893f(this.f27326b, str);
    }

    /* renamed from: c */
    public final String mo25865c(int i) {
        return this.f27326b[i * 2];
    }

    /* renamed from: d */
    public final C7524a mo25866d() {
        C7524a c7524a = new C7524a();
        C7148q.m30498s(c7524a.mo25881h(), this.f27326b);
        return c7524a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C7523v) && Arrays.equals(this.f27326b, ((C7523v) obj).f27326b);
    }

    /* renamed from: f */
    public final String mo25868f(int i) {
        return this.f27326b[(i * 2) + 1];
    }

    /* renamed from: g */
    public final List<String> mo25869g(String str) {
        List<String> m30485f;
        boolean m30315m;
        C7234l.m30617e(str, "name");
        int size = size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            m30315m = C7095p.m30315m(str, mo25865c(i), true);
            if (m30315m) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(mo25868f(i));
            }
        }
        if (arrayList == null) {
            m30485f = C7143l.m30485f();
            return m30485f;
        }
        List<String> unmodifiableList = Collections.unmodifiableList(arrayList);
        C7234l.m30616d(unmodifiableList, "Collections.unmodifiableList(result)");
        return unmodifiableList;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f27326b);
    }

    @Override // java.lang.Iterable
    public Iterator<C7108j<? extends String, ? extends String>> iterator() {
        int size = size();
        C7108j[] c7108jArr = new C7108j[size];
        for (int i = 0; i < size; i++) {
            c7108jArr[i] = C7115o.m30394a(mo25865c(i), mo25868f(i));
        }
        return C7222b.m30598a(c7108jArr);
    }

    public final int size() {
        return this.f27326b.length / 2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int size = size();
        for (int i = 0; i < size; i++) {
            sb.append(mo25865c(i));
            sb.append(": ");
            sb.append(mo25868f(i));
            sb.append("\n");
        }
        String sb2 = sb.toString();
        C7234l.m30616d(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }
}
