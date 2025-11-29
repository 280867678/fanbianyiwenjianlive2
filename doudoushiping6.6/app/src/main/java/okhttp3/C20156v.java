package okhttp3;

import com.fasterxml.jackson.core.C4781d;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;
import kotlin.text.C19749ac;
import okhttp3.internal.C20026c;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;
import okio.C20173c;
import org.eclipse.jetty.util.C20977w;
import org.slf4j.Marker;

/* renamed from: okhttp3.v */
/* loaded from: classes3.dex */
public final class C20156v {

    /* renamed from: a */
    static final String f62263a = " \"':;<=>@[]^`{}|/\\?#";

    /* renamed from: b */
    static final String f62264b = " \"':;<=>@[]^`{}|/\\?#";

    /* renamed from: c */
    static final String f62265c = " \"<>^`{}|/\\?#";

    /* renamed from: d */
    static final String f62266d = "[]";

    /* renamed from: e */
    static final String f62267e = " \"'<>#";

    /* renamed from: f */
    static final String f62268f = " \"'<>#&=";

    /* renamed from: g */
    static final String f62269g = " !\"#$&'(),/:;<=>?@[]\\^`{|}~";

    /* renamed from: h */
    static final String f62270h = "\\^`{|}";

    /* renamed from: i */
    static final String f62271i = " \"':;<=>@[]^`{}|/\\?#&!$(),~";

    /* renamed from: j */
    static final String f62272j = "";

    /* renamed from: k */
    static final String f62273k = " \"#<>\\^`{|}";

    /* renamed from: o */
    private static final char[] f62274o = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: l */
    final String f62275l;

    /* renamed from: m */
    final String f62276m;

    /* renamed from: n */
    final int f62277n;

    /* renamed from: p */
    private final String f62278p;

    /* renamed from: q */
    private final String f62279q;

    /* renamed from: r */
    private final List<String> f62280r;
    @Nullable

    /* renamed from: s */
    private final List<String> f62281s;
    @Nullable

    /* renamed from: t */
    private final String f62282t;

    /* renamed from: u */
    private final String f62283u;

    C20156v(C20157a aVar) {
        this.f62275l = aVar.f62285a;
        this.f62278p = m7715a(aVar.f62286b, false);
        this.f62279q = m7715a(aVar.f62287c, false);
        this.f62276m = aVar.f62288d;
        this.f62277n = aVar.m7677a();
        this.f62280r = m7711a(aVar.f62290f, false);
        String str = null;
        this.f62281s = aVar.f62291g != null ? m7711a(aVar.f62291g, true) : null;
        this.f62282t = aVar.f62292h != null ? m7715a(aVar.f62292h, false) : str;
        this.f62283u = aVar.toString();
    }

    /* renamed from: a */
    public URL m7723a() {
        try {
            return new URL(this.f62283u);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: b */
    public URI m7708b() {
        String aVar = m7679v().m7668b().toString();
        try {
            return new URI(aVar);
        } catch (URISyntaxException e) {
            try {
                return URI.create(aVar.replaceAll("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]", ""));
            } catch (Exception unused) {
                throw new RuntimeException(e);
            }
        }
    }

    /* renamed from: c */
    public String m7704c() {
        return this.f62275l;
    }

    /* renamed from: d */
    public boolean m7702d() {
        return this.f62275l.equals("https");
    }

    /* renamed from: e */
    public String m7700e() {
        if (this.f62278p.isEmpty()) {
            return "";
        }
        int length = this.f62275l.length() + 3;
        String str = this.f62283u;
        return this.f62283u.substring(length, C20026c.m8330a(str, length, str.length(), ":@"));
    }

    /* renamed from: f */
    public String m7698f() {
        return this.f62278p;
    }

    /* renamed from: g */
    public String m7696g() {
        if (this.f62279q.isEmpty()) {
            return "";
        }
        int indexOf = this.f62283u.indexOf(64);
        return this.f62283u.substring(this.f62283u.indexOf(58, this.f62275l.length() + 3) + 1, indexOf);
    }

    /* renamed from: h */
    public String m7694h() {
        return this.f62279q;
    }

    /* renamed from: i */
    public String m7692i() {
        return this.f62276m;
    }

    /* renamed from: j */
    public int m7691j() {
        return this.f62277n;
    }

    /* renamed from: a */
    public static int m7721a(String str) {
        if (str.equals("http")) {
            return 80;
        }
        return str.equals("https") ? 443 : -1;
    }

    /* renamed from: k */
    public int m7690k() {
        return this.f62280r.size();
    }

    /* renamed from: l */
    public String m7689l() {
        int indexOf = this.f62283u.indexOf(47, this.f62275l.length() + 3);
        String str = this.f62283u;
        return this.f62283u.substring(indexOf, C20026c.m8330a(str, indexOf, str.length(), "?#"));
    }

    /* renamed from: a */
    static void m7714a(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            sb.append(C4781d.f14060a);
            sb.append(list.get(i));
        }
    }

    /* renamed from: m */
    public List<String> m7688m() {
        int indexOf = this.f62283u.indexOf(47, this.f62275l.length() + 3);
        String str = this.f62283u;
        int a = C20026c.m8330a(str, indexOf, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (indexOf < a) {
            int i = indexOf + 1;
            int a2 = C20026c.m8331a(this.f62283u, i, a, (char) C4781d.f14060a);
            arrayList.add(this.f62283u.substring(i, a2));
            indexOf = a2;
        }
        return arrayList;
    }

    /* renamed from: n */
    public List<String> m7687n() {
        return this.f62280r;
    }

    @Nullable
    /* renamed from: o */
    public String m7686o() {
        if (this.f62281s == null) {
            return null;
        }
        int indexOf = this.f62283u.indexOf(63) + 1;
        String str = this.f62283u;
        return this.f62283u.substring(indexOf, C20026c.m8331a(str, indexOf, str.length(), '#'));
    }

    /* renamed from: b */
    static void m7705b(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i = 0; i < size; i += 2) {
            String str = list.get(i);
            String str2 = list.get(i + 1);
            if (i > 0) {
                sb.append(C19749ac.f60353c);
            }
            sb.append(str);
            if (str2 != null) {
                sb.append('=');
                sb.append(str2);
            }
        }
    }

    /* renamed from: b */
    static List<String> m7706b(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i <= str.length()) {
            int indexOf = str.indexOf(38, i);
            if (indexOf == -1) {
                indexOf = str.length();
            }
            int indexOf2 = str.indexOf(61, i);
            if (indexOf2 == -1 || indexOf2 > indexOf) {
                arrayList.add(str.substring(i, indexOf));
                arrayList.add(null);
            } else {
                arrayList.add(str.substring(i, indexOf2));
                arrayList.add(str.substring(indexOf2 + 1, indexOf));
            }
            i = indexOf + 1;
        }
        return arrayList;
    }

    @Nullable
    /* renamed from: p */
    public String m7685p() {
        if (this.f62281s == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        m7705b(sb, this.f62281s);
        return sb.toString();
    }

    /* renamed from: q */
    public int m7684q() {
        List<String> list = this.f62281s;
        if (list != null) {
            return list.size() / 2;
        }
        return 0;
    }

    @Nullable
    /* renamed from: c */
    public String m7703c(String str) {
        List<String> list = this.f62281s;
        if (list == null) {
            return null;
        }
        int size = list.size();
        for (int i = 0; i < size; i += 2) {
            if (str.equals(this.f62281s.get(i))) {
                return this.f62281s.get(i + 1);
            }
        }
        return null;
    }

    /* renamed from: r */
    public Set<String> m7683r() {
        if (this.f62281s == null) {
            return Collections.emptySet();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = this.f62281s.size();
        for (int i = 0; i < size; i += 2) {
            linkedHashSet.add(this.f62281s.get(i));
        }
        return Collections.unmodifiableSet(linkedHashSet);
    }

    /* renamed from: d */
    public List<String> m7701d(String str) {
        if (this.f62281s == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        int size = this.f62281s.size();
        for (int i = 0; i < size; i += 2) {
            if (str.equals(this.f62281s.get(i))) {
                arrayList.add(this.f62281s.get(i + 1));
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* renamed from: a */
    public String m7722a(int i) {
        List<String> list = this.f62281s;
        if (list != null) {
            return list.get(i * 2);
        }
        throw new IndexOutOfBoundsException();
    }

    /* renamed from: b */
    public String m7707b(int i) {
        List<String> list = this.f62281s;
        if (list != null) {
            return list.get((i * 2) + 1);
        }
        throw new IndexOutOfBoundsException();
    }

    @Nullable
    /* renamed from: s */
    public String m7682s() {
        if (this.f62282t == null) {
            return null;
        }
        return this.f62283u.substring(this.f62283u.indexOf(35) + 1);
    }

    @Nullable
    /* renamed from: t */
    public String m7681t() {
        return this.f62282t;
    }

    /* renamed from: u */
    public String m7680u() {
        return m7697f("/...").m7665b("").m7657d("").m7662c().toString();
    }

    @Nullable
    /* renamed from: e */
    public C20156v m7699e(String str) {
        C20157a f = m7697f(str);
        if (f != null) {
            return f.m7662c();
        }
        return null;
    }

    /* renamed from: v */
    public C20157a m7679v() {
        C20157a aVar = new C20157a();
        aVar.f62285a = this.f62275l;
        aVar.f62286b = m7700e();
        aVar.f62287c = m7696g();
        aVar.f62288d = this.f62276m;
        aVar.f62289e = this.f62277n != m7721a(this.f62275l) ? this.f62277n : -1;
        aVar.f62290f.clear();
        aVar.f62290f.addAll(m7688m());
        aVar.m7644m(m7686o());
        aVar.f62292h = m7682s();
        return aVar;
    }

    @Nullable
    /* renamed from: f */
    public C20157a m7697f(String str) {
        try {
            return new C20157a().m7669a(this, str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    @Nullable
    /* renamed from: g */
    public static C20156v m7695g(String str) {
        try {
            return m7693h(str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    /* renamed from: h */
    public static C20156v m7693h(String str) {
        return new C20157a().m7669a((C20156v) null, str).m7662c();
    }

    @Nullable
    /* renamed from: a */
    public static C20156v m7712a(URL url) {
        return m7695g(url.toString());
    }

    @Nullable
    /* renamed from: a */
    public static C20156v m7713a(URI uri) {
        return m7695g(uri.toString());
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof C20156v) && ((C20156v) obj).f62283u.equals(this.f62283u);
    }

    public int hashCode() {
        return this.f62283u.hashCode();
    }

    public String toString() {
        return this.f62283u;
    }

    @Nullable
    /* renamed from: w */
    public String m7678w() {
        if (C20026c.m8306c(this.f62276m)) {
            return null;
        }
        return PublicSuffixDatabase.m7882a().m7881a(this.f62276m);
    }

    /* renamed from: okhttp3.v$a */
    /* loaded from: classes3.dex */
    public static final class C20157a {

        /* renamed from: i */
        static final String f62284i = "Invalid URL host";
        @Nullable

        /* renamed from: a */
        String f62285a;
        @Nullable

        /* renamed from: d */
        String f62288d;
        @Nullable

        /* renamed from: g */
        List<String> f62291g;
        @Nullable

        /* renamed from: h */
        String f62292h;

        /* renamed from: b */
        String f62286b = "";

        /* renamed from: c */
        String f62287c = "";

        /* renamed from: e */
        int f62289e = -1;

        /* renamed from: f */
        final List<String> f62290f = new ArrayList();

        public C20157a() {
            this.f62290f.add("");
        }

        /* renamed from: a */
        public C20157a m7674a(String str) {
            if (str != null) {
                if (str.equalsIgnoreCase("http")) {
                    this.f62285a = "http";
                } else if (str.equalsIgnoreCase("https")) {
                    this.f62285a = "https";
                } else {
                    throw new IllegalArgumentException("unexpected scheme: " + str);
                }
                return this;
            }
            throw new NullPointerException("scheme == null");
        }

        /* renamed from: b */
        public C20157a m7665b(String str) {
            if (str != null) {
                this.f62286b = C20156v.m7717a(str, " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
                return this;
            }
            throw new NullPointerException("username == null");
        }

        /* renamed from: c */
        public C20157a m7661c(String str) {
            if (str != null) {
                this.f62286b = C20156v.m7717a(str, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true);
                return this;
            }
            throw new NullPointerException("encodedUsername == null");
        }

        /* renamed from: d */
        public C20157a m7657d(String str) {
            if (str != null) {
                this.f62287c = C20156v.m7717a(str, " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
                return this;
            }
            throw new NullPointerException("password == null");
        }

        /* renamed from: e */
        public C20157a m7654e(String str) {
            if (str != null) {
                this.f62287c = C20156v.m7717a(str, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true);
                return this;
            }
            throw new NullPointerException("encodedPassword == null");
        }

        /* renamed from: f */
        public C20157a m7652f(String str) {
            if (str != null) {
                String e = m7653e(str, 0, str.length());
                if (e != null) {
                    this.f62288d = e;
                    return this;
                }
                throw new IllegalArgumentException("unexpected host: " + str);
            }
            throw new NullPointerException("host == null");
        }

        /* renamed from: a */
        public C20157a m7676a(int i) {
            if (i <= 0 || i > 65535) {
                throw new IllegalArgumentException("unexpected port: " + i);
            }
            this.f62289e = i;
            return this;
        }

        /* renamed from: a */
        int m7677a() {
            int i = this.f62289e;
            return i != -1 ? i : C20156v.m7721a(this.f62285a);
        }

        /* renamed from: g */
        public C20157a m7650g(String str) {
            if (str != null) {
                m7672a(str, 0, str.length(), false, false);
                return this;
            }
            throw new NullPointerException("pathSegment == null");
        }

        /* renamed from: h */
        public C20157a m7649h(String str) {
            if (str != null) {
                return m7670a(str, false);
            }
            throw new NullPointerException("pathSegments == null");
        }

        /* renamed from: i */
        public C20157a m7648i(String str) {
            if (str != null) {
                m7672a(str, 0, str.length(), false, true);
                return this;
            }
            throw new NullPointerException("encodedPathSegment == null");
        }

        /* renamed from: j */
        public C20157a m7647j(String str) {
            if (str != null) {
                return m7670a(str, true);
            }
            throw new NullPointerException("encodedPathSegments == null");
        }

        /* renamed from: a */
        private C20157a m7670a(String str, boolean z) {
            int i = 0;
            do {
                int a = C20026c.m8330a(str, i, str.length(), "/\\");
                m7672a(str, i, a, a < str.length(), z);
                i = a + 1;
            } while (i <= str.length());
            return this;
        }

        /* renamed from: a */
        public C20157a m7675a(int i, String str) {
            if (str != null) {
                String a = C20156v.m7719a(str, 0, str.length(), C20156v.f62265c, false, false, false, true, null);
                if (m7638s(a) || m7637t(a)) {
                    throw new IllegalArgumentException("unexpected path segment: " + str);
                }
                this.f62290f.set(i, a);
                return this;
            }
            throw new NullPointerException("pathSegment == null");
        }

        /* renamed from: b */
        public C20157a m7666b(int i, String str) {
            if (str != null) {
                String a = C20156v.m7719a(str, 0, str.length(), C20156v.f62265c, true, false, false, true, null);
                this.f62290f.set(i, a);
                if (!m7638s(a) && !m7637t(a)) {
                    return this;
                }
                throw new IllegalArgumentException("unexpected path segment: " + str);
            }
            throw new NullPointerException("encodedPathSegment == null");
        }

        /* renamed from: b */
        public C20157a m7667b(int i) {
            this.f62290f.remove(i);
            if (this.f62290f.isEmpty()) {
                this.f62290f.add("");
            }
            return this;
        }

        /* renamed from: k */
        public C20157a m7646k(String str) {
            if (str == null) {
                throw new NullPointerException("encodedPath == null");
            } else if (str.startsWith("/")) {
                m7673a(str, 0, str.length());
                return this;
            } else {
                throw new IllegalArgumentException("unexpected encodedPath: " + str);
            }
        }

        /* renamed from: l */
        public C20157a m7645l(@Nullable String str) {
            this.f62291g = str != null ? C20156v.m7706b(C20156v.m7717a(str, C20156v.f62267e, false, false, true, true)) : null;
            return this;
        }

        /* renamed from: m */
        public C20157a m7644m(@Nullable String str) {
            this.f62291g = str != null ? C20156v.m7706b(C20156v.m7717a(str, C20156v.f62267e, true, false, true, true)) : null;
            return this;
        }

        /* renamed from: a */
        public C20157a m7671a(String str, @Nullable String str2) {
            if (str != null) {
                if (this.f62291g == null) {
                    this.f62291g = new ArrayList();
                }
                this.f62291g.add(C20156v.m7717a(str, C20156v.f62269g, false, false, true, true));
                this.f62291g.add(str2 != null ? C20156v.m7717a(str2, C20156v.f62269g, false, false, true, true) : null);
                return this;
            }
            throw new NullPointerException("name == null");
        }

        /* renamed from: b */
        public C20157a m7663b(String str, @Nullable String str2) {
            if (str != null) {
                if (this.f62291g == null) {
                    this.f62291g = new ArrayList();
                }
                this.f62291g.add(C20156v.m7717a(str, C20156v.f62268f, true, false, true, true));
                this.f62291g.add(str2 != null ? C20156v.m7717a(str2, C20156v.f62268f, true, false, true, true) : null);
                return this;
            }
            throw new NullPointerException("encodedName == null");
        }

        /* renamed from: c */
        public C20157a m7659c(String str, @Nullable String str2) {
            m7643n(str);
            m7671a(str, str2);
            return this;
        }

        /* renamed from: d */
        public C20157a m7655d(String str, @Nullable String str2) {
            m7642o(str);
            m7663b(str, str2);
            return this;
        }

        /* renamed from: n */
        public C20157a m7643n(String str) {
            if (str == null) {
                throw new NullPointerException("name == null");
            } else if (this.f62291g == null) {
                return this;
            } else {
                m7639r(C20156v.m7717a(str, C20156v.f62269g, false, false, true, true));
                return this;
            }
        }

        /* renamed from: o */
        public C20157a m7642o(String str) {
            if (str == null) {
                throw new NullPointerException("encodedName == null");
            } else if (this.f62291g == null) {
                return this;
            } else {
                m7639r(C20156v.m7717a(str, C20156v.f62268f, true, false, true, true));
                return this;
            }
        }

        /* renamed from: r */
        private void m7639r(String str) {
            for (int size = this.f62291g.size() - 2; size >= 0; size -= 2) {
                if (str.equals(this.f62291g.get(size))) {
                    this.f62291g.remove(size + 1);
                    this.f62291g.remove(size);
                    if (this.f62291g.isEmpty()) {
                        this.f62291g = null;
                        return;
                    }
                }
            }
        }

        /* renamed from: p */
        public C20157a m7641p(@Nullable String str) {
            this.f62292h = str != null ? C20156v.m7717a(str, "", false, false, false, false) : null;
            return this;
        }

        /* renamed from: q */
        public C20157a m7640q(@Nullable String str) {
            this.f62292h = str != null ? C20156v.m7717a(str, "", true, false, false, false) : null;
            return this;
        }

        /* renamed from: b */
        C20157a m7668b() {
            int size = this.f62290f.size();
            for (int i = 0; i < size; i++) {
                this.f62290f.set(i, C20156v.m7717a(this.f62290f.get(i), C20156v.f62266d, true, true, false, true));
            }
            List<String> list = this.f62291g;
            if (list != null) {
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    String str = this.f62291g.get(i2);
                    if (str != null) {
                        this.f62291g.set(i2, C20156v.m7717a(str, C20156v.f62270h, true, true, true, true));
                    }
                }
            }
            String str2 = this.f62292h;
            if (str2 != null) {
                this.f62292h = C20156v.m7717a(str2, C20156v.f62273k, true, true, false, false);
            }
            return this;
        }

        /* renamed from: c */
        public C20156v m7662c() {
            if (this.f62285a == null) {
                throw new IllegalStateException("scheme == null");
            } else if (this.f62288d != null) {
                return new C20156v(this);
            } else {
                throw new IllegalStateException("host == null");
            }
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            String str = this.f62285a;
            if (str != null) {
                sb.append(str);
                sb.append("://");
            } else {
                sb.append("//");
            }
            if (!this.f62286b.isEmpty() || !this.f62287c.isEmpty()) {
                sb.append(this.f62286b);
                if (!this.f62287c.isEmpty()) {
                    sb.append(':');
                    sb.append(this.f62287c);
                }
                sb.append('@');
            }
            String str2 = this.f62288d;
            if (str2 != null) {
                if (str2.indexOf(58) != -1) {
                    sb.append('[');
                    sb.append(this.f62288d);
                    sb.append(']');
                } else {
                    sb.append(this.f62288d);
                }
            }
            if (!(this.f62289e == -1 && this.f62285a == null)) {
                int a = m7677a();
                String str3 = this.f62285a;
                if (str3 == null || a != C20156v.m7721a(str3)) {
                    sb.append(':');
                    sb.append(a);
                }
            }
            C20156v.m7714a(sb, this.f62290f);
            if (this.f62291g != null) {
                sb.append('?');
                C20156v.m7705b(sb, this.f62291g);
            }
            if (this.f62292h != null) {
                sb.append('#');
                sb.append(this.f62292h);
            }
            return sb.toString();
        }

        /* renamed from: a */
        C20157a m7669a(@Nullable C20156v vVar, String str) {
            int b;
            int a;
            int i;
            int a2 = C20026c.m8332a(str, 0, str.length());
            int b2 = C20026c.m8310b(str, a2, str.length());
            if (m7664b(str, a2, b2) != -1) {
                if (str.regionMatches(true, a2, C20977w.f65413e, 0, 6)) {
                    this.f62285a = "https";
                    a2 += 6;
                } else if (str.regionMatches(true, a2, C20977w.f65411c, 0, 5)) {
                    this.f62285a = "http";
                    a2 += 5;
                } else {
                    throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but was '" + str.substring(0, b) + "'");
                }
            } else if (vVar != null) {
                this.f62285a = vVar.f62275l;
            } else {
                throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but no colon was found");
            }
            int c = m7660c(str, a2, b2);
            char c2 = '?';
            char c3 = '#';
            if (c >= 2 || vVar == null || !vVar.f62275l.equals(this.f62285a)) {
                int i2 = a2 + c;
                boolean z = false;
                boolean z2 = false;
                while (true) {
                    a = C20026c.m8330a(str, i2, b2, "@/\\?#");
                    char charAt = a != b2 ? str.charAt(a) : (char) 65535;
                    if (charAt == 65535 || charAt == c3 || charAt == '/' || charAt == '\\' || charAt == c2) {
                        break;
                    }
                    if (charAt == '@') {
                        if (!z) {
                            int a3 = C20026c.m8331a(str, i2, a, ':');
                            i = a;
                            String a4 = C20156v.m7719a(str, i2, a3, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                            if (z2) {
                                a4 = this.f62286b + "%40" + a4;
                            }
                            this.f62286b = a4;
                            if (a3 != i) {
                                this.f62287c = C20156v.m7719a(str, a3 + 1, i, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                                z = true;
                            }
                            z2 = true;
                        } else {
                            i = a;
                            this.f62287c += "%40" + C20156v.m7719a(str, i2, i, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                        }
                        i2 = i + 1;
                    }
                    c2 = '?';
                    c3 = '#';
                }
                int d = m7656d(str, i2, a);
                int i3 = d + 1;
                if (i3 < a) {
                    this.f62288d = m7653e(str, i2, d);
                    this.f62289e = m7651f(str, i3, a);
                    if (this.f62289e == -1) {
                        throw new IllegalArgumentException("Invalid URL port: \"" + str.substring(i3, a) + C19749ac.f60351a);
                    }
                } else {
                    this.f62288d = m7653e(str, i2, d);
                    this.f62289e = C20156v.m7721a(this.f62285a);
                }
                if (this.f62288d != null) {
                    a2 = a;
                } else {
                    throw new IllegalArgumentException("Invalid URL host: \"" + str.substring(i2, d) + C19749ac.f60351a);
                }
            } else {
                this.f62286b = vVar.m7700e();
                this.f62287c = vVar.m7696g();
                this.f62288d = vVar.f62276m;
                this.f62289e = vVar.f62277n;
                this.f62290f.clear();
                this.f62290f.addAll(vVar.m7688m());
                if (a2 == b2 || str.charAt(a2) == '#') {
                    m7644m(vVar.m7686o());
                }
            }
            int a5 = C20026c.m8330a(str, a2, b2, "?#");
            m7673a(str, a2, a5);
            if (a5 < b2 && str.charAt(a5) == '?') {
                int a6 = C20026c.m8331a(str, a5, b2, '#');
                this.f62291g = C20156v.m7706b(C20156v.m7719a(str, a5 + 1, a6, C20156v.f62267e, true, false, true, true, null));
                a5 = a6;
            }
            if (a5 < b2 && str.charAt(a5) == '#') {
                this.f62292h = C20156v.m7719a(str, 1 + a5, b2, "", true, false, false, false, null);
            }
            return this;
        }

        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:56)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:30)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:18)
            */
        /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0044 A[SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0041 -> B:10:0x0029). Please submit an issue!!! */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private void m7673a(java.lang.String r11, int r12, int r13) {
            /*
                r10 = this;
                if (r12 != r13) goto L3
                return
            L3:
                char r0 = r11.charAt(r12)
                r1 = 47
                java.lang.String r2 = ""
                r3 = 1
                if (r0 == r1) goto L1e
                r1 = 92
                if (r0 != r1) goto L13
                goto L1e
            L13:
                java.util.List<java.lang.String> r0 = r10.f62290f
                int r1 = r0.size()
                int r1 = r1 - r3
                r0.set(r1, r2)
                goto L29
            L1e:
                java.util.List<java.lang.String> r0 = r10.f62290f
                r0.clear()
                java.util.List<java.lang.String> r0 = r10.f62290f
                r0.add(r2)
                goto L41
            L29:
                r6 = r12
                if (r6 >= r13) goto L44
                java.lang.String r12 = "/\\"
                int r12 = okhttp3.internal.C20026c.m8330a(r11, r6, r13, r12)
                if (r12 >= r13) goto L36
                r0 = 1
                goto L37
            L36:
                r0 = 0
            L37:
                r9 = 1
                r4 = r10
                r5 = r11
                r7 = r12
                r8 = r0
                r4.m7672a(r5, r6, r7, r8, r9)
                if (r0 == 0) goto L29
            L41:
                int r12 = r12 + 1
                goto L29
            L44:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.C20156v.C20157a.m7673a(java.lang.String, int, int):void");
        }

        /* renamed from: a */
        private void m7672a(String str, int i, int i2, boolean z, boolean z2) {
            String a = C20156v.m7719a(str, i, i2, C20156v.f62265c, z2, false, false, true, null);
            if (!m7638s(a)) {
                if (m7637t(a)) {
                    m7658d();
                    return;
                }
                List<String> list = this.f62290f;
                if (list.get(list.size() - 1).isEmpty()) {
                    List<String> list2 = this.f62290f;
                    list2.set(list2.size() - 1, a);
                } else {
                    this.f62290f.add(a);
                }
                if (z) {
                    this.f62290f.add("");
                }
            }
        }

        /* renamed from: s */
        private boolean m7638s(String str) {
            return str.equals(".") || str.equalsIgnoreCase("%2e");
        }

        /* renamed from: t */
        private boolean m7637t(String str) {
            return str.equals("..") || str.equalsIgnoreCase("%2e.") || str.equalsIgnoreCase(".%2e") || str.equalsIgnoreCase("%2e%2e");
        }

        /* renamed from: d */
        private void m7658d() {
            List<String> list = this.f62290f;
            if (!list.remove(list.size() - 1).isEmpty() || this.f62290f.isEmpty()) {
                this.f62290f.add("");
                return;
            }
            List<String> list2 = this.f62290f;
            list2.set(list2.size() - 1, "");
        }

        /* renamed from: b */
        private static int m7664b(String str, int i, int i2) {
            if (i2 - i < 2) {
                return -1;
            }
            char charAt = str.charAt(i);
            if ((charAt >= 'a' && charAt <= 'z') || (charAt >= 'A' && charAt <= 'Z')) {
                while (true) {
                    i++;
                    if (i >= i2) {
                        break;
                    }
                    char charAt2 = str.charAt(i);
                    if (charAt2 < 'a' || charAt2 > 'z') {
                        if (charAt2 < 'A' || charAt2 > 'Z') {
                            if (charAt2 < '0' || charAt2 > '9') {
                                if (!(charAt2 == '+' || charAt2 == '-' || charAt2 == '.')) {
                                    if (charAt2 == ':') {
                                        return i;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return -1;
        }

        /* renamed from: c */
        private static int m7660c(String str, int i, int i2) {
            int i3 = 0;
            while (i < i2) {
                char charAt = str.charAt(i);
                if (charAt != '\\' && charAt != '/') {
                    break;
                }
                i3++;
                i++;
            }
            return i3;
        }

        /* renamed from: d */
        private static int m7656d(String str, int i, int i2) {
            while (i < i2) {
                char charAt = str.charAt(i);
                if (charAt == ':') {
                    return i;
                }
                if (charAt == '[') {
                    do {
                        i++;
                        if (i < i2) {
                        }
                    } while (str.charAt(i) != ']');
                }
                i++;
            }
            return i2;
        }

        /* renamed from: e */
        private static String m7653e(String str, int i, int i2) {
            return C20026c.m8333a(C20156v.m7718a(str, i, i2, false));
        }

        /* renamed from: f */
        private static int m7651f(String str, int i, int i2) {
            int parseInt;
            try {
                parseInt = Integer.parseInt(C20156v.m7719a(str, i, i2, "", false, false, false, true, null));
            } catch (NumberFormatException unused) {
            }
            if (parseInt <= 0 || parseInt > 65535) {
                return -1;
            }
            return parseInt;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m7715a(String str, boolean z) {
        return m7718a(str, 0, str.length(), z);
    }

    /* renamed from: a */
    private List<String> m7711a(List<String> list, boolean z) {
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            String str = list.get(i);
            arrayList.add(str != null ? m7715a(str, z) : null);
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* renamed from: a */
    static String m7718a(String str, int i, int i2, boolean z) {
        for (int i3 = i; i3 < i2; i3++) {
            char charAt = str.charAt(i3);
            if (charAt == '%' || (charAt == '+' && z)) {
                C20173c cVar = new C20173c();
                cVar.mo7383b(str, i, i3);
                m7709a(cVar, str, i3, i2, z);
                return cVar.mo7328s();
            }
        }
        return str.substring(i, i2);
    }

    /* renamed from: a */
    static void m7709a(C20173c cVar, String str, int i, int i2, boolean z) {
        int i3;
        while (i < i2) {
            int codePointAt = str.codePointAt(i);
            if (codePointAt != 37 || (i3 = i + 2) >= i2) {
                if (codePointAt == 43 && z) {
                    cVar.mo7371m(32);
                    i += Character.charCount(codePointAt);
                }
                cVar.mo7370n(codePointAt);
                i += Character.charCount(codePointAt);
            } else {
                int a = C20026c.m8338a(str.charAt(i + 1));
                int a2 = C20026c.m8338a(str.charAt(i3));
                if (!(a == -1 || a2 == -1)) {
                    cVar.mo7371m((a << 4) + a2);
                    i = i3;
                    i += Character.charCount(codePointAt);
                }
                cVar.mo7370n(codePointAt);
                i += Character.charCount(codePointAt);
            }
        }
    }

    /* renamed from: a */
    static boolean m7720a(String str, int i, int i2) {
        int i3 = i + 2;
        return i3 < i2 && str.charAt(i) == '%' && C20026c.m8338a(str.charAt(i + 1)) != -1 && C20026c.m8338a(str.charAt(i3)) != -1;
    }

    /* renamed from: a */
    static String m7719a(String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
        int i3 = i;
        while (i3 < i2) {
            int codePointAt = str.codePointAt(i3);
            if (codePointAt >= 32 && codePointAt != 127 && (codePointAt < 128 || !z4)) {
                if (str2.indexOf(codePointAt) == -1 && ((codePointAt != 37 || (z && (!z2 || m7720a(str, i3, i2)))) && (codePointAt != 43 || !z3))) {
                    i3 += Character.charCount(codePointAt);
                }
            }
            C20173c cVar = new C20173c();
            cVar.mo7383b(str, i, i3);
            m7710a(cVar, str, i3, i2, str2, z, z2, z3, z4, charset);
            return cVar.mo7328s();
        }
        return str.substring(i, i2);
    }

    /* renamed from: a */
    static void m7710a(C20173c cVar, String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
        C20173c cVar2 = null;
        while (i < i2) {
            int codePointAt = str.codePointAt(i);
            if (!z || !(codePointAt == 9 || codePointAt == 10 || codePointAt == 12 || codePointAt == 13)) {
                if (codePointAt == 43 && z3) {
                    cVar.mo7384b(z ? Marker.ANY_NON_NULL_MARKER : "%2B");
                } else if (codePointAt < 32 || codePointAt == 127 || ((codePointAt >= 128 && z4) || str2.indexOf(codePointAt) != -1 || (codePointAt == 37 && (!z || (z2 && !m7720a(str, i, i2)))))) {
                    if (cVar2 == null) {
                        cVar2 = new C20173c();
                    }
                    if (charset == null || charset.equals(C20026c.f61678e)) {
                        cVar2.mo7370n(codePointAt);
                    } else {
                        cVar2.mo7382b(str, i, Character.charCount(codePointAt) + i, charset);
                    }
                    while (!cVar2.mo7343f()) {
                        int i3 = cVar2.mo7339i() & 255;
                        cVar.mo7371m(37);
                        cVar.mo7371m((int) f62274o[(i3 >> 4) & 15]);
                        cVar.mo7371m((int) f62274o[i3 & 15]);
                    }
                } else {
                    cVar.mo7370n(codePointAt);
                }
            }
            i += Character.charCount(codePointAt);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m7716a(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
        return m7719a(str, 0, str.length(), str2, z, z2, z3, z4, charset);
    }

    /* renamed from: a */
    static String m7717a(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4) {
        return m7719a(str, 0, str.length(), str2, z, z2, z3, z4, null);
    }
}
