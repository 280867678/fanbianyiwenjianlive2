package okhttp3;

import com.alipay.sdk.p106a.C1423b;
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
import kotlin.text.Typography;
import okhttp3.internal.C6448c;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;
import okio.C6525c;

/* renamed from: okhttp3.v */
/* loaded from: classes2.dex */
public final class HttpUrl {

    /* renamed from: a */
    static final String f33791a = " \"':;<=>@[]^`{}|/\\?#";

    /* renamed from: b */
    static final String f33792b = " \"':;<=>@[]^`{}|/\\?#";

    /* renamed from: c */
    static final String f33793c = " \"<>^`{}|/\\?#";

    /* renamed from: d */
    static final String f33794d = "[]";

    /* renamed from: e */
    static final String f33795e = " \"'<>#";

    /* renamed from: f */
    static final String f33796f = " \"'<>#&=";

    /* renamed from: g */
    static final String f33797g = " !\"#$&'(),/:;<=>?@[]\\^`{|}~";

    /* renamed from: h */
    static final String f33798h = "\\^`{|}";

    /* renamed from: i */
    static final String f33799i = " \"':;<=>@[]^`{}|/\\?#&!$(),~";

    /* renamed from: j */
    static final String f33800j = "";

    /* renamed from: k */
    static final String f33801k = " \"#<>\\^`{|}";

    /* renamed from: o */
    private static final char[] f33802o = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: l */
    final String f33803l;

    /* renamed from: m */
    final String f33804m;

    /* renamed from: n */
    final int f33805n;

    /* renamed from: p */
    private final String f33806p;

    /* renamed from: q */
    private final String f33807q;

    /* renamed from: r */
    private final List<String> f33808r;
    @Nullable

    /* renamed from: s */
    private final List<String> f33809s;
    @Nullable

    /* renamed from: t */
    private final String f33810t;

    /* renamed from: u */
    private final String f33811u;

    HttpUrl(C6514a aVar) {
        this.f33803l = aVar.f33813a;
        this.f33806p = m1030a(aVar.f33814b, false);
        this.f33807q = m1030a(aVar.f33815c, false);
        this.f33804m = aVar.f33816d;
        this.f33805n = aVar.m992a();
        this.f33808r = m1026a(aVar.f33818f, false);
        String str = null;
        this.f33809s = aVar.f33819g != null ? m1026a(aVar.f33819g, true) : null;
        this.f33810t = aVar.f33820h != null ? m1030a(aVar.f33820h, false) : str;
        this.f33811u = aVar.toString();
    }

    /* renamed from: a */
    public URL m1038a() {
        try {
            return new URL(this.f33811u);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: b */
    public URI m1023b() {
        String aVar = m994v().m983b().toString();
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
    public String m1019c() {
        return this.f33803l;
    }

    /* renamed from: d */
    public boolean m1017d() {
        return this.f33803l.equals(C1423b.f9588a);
    }

    /* renamed from: e */
    public String m1015e() {
        if (this.f33806p.isEmpty()) {
            return "";
        }
        int length = this.f33803l.length() + 3;
        String str = this.f33811u;
        return this.f33811u.substring(length, C6448c.m1635a(str, length, str.length(), ":@"));
    }

    /* renamed from: f */
    public String m1013f() {
        return this.f33806p;
    }

    /* renamed from: g */
    public String m1011g() {
        if (this.f33807q.isEmpty()) {
            return "";
        }
        int indexOf = this.f33811u.indexOf(64);
        return this.f33811u.substring(this.f33811u.indexOf(58, this.f33803l.length() + 3) + 1, indexOf);
    }

    /* renamed from: h */
    public String m1009h() {
        return this.f33807q;
    }

    /* renamed from: i */
    public String m1007i() {
        return this.f33804m;
    }

    /* renamed from: j */
    public int m1006j() {
        return this.f33805n;
    }

    /* renamed from: a */
    public static int m1036a(String str) {
        if (str.equals("http")) {
            return 80;
        }
        return str.equals(C1423b.f9588a) ? 443 : -1;
    }

    /* renamed from: k */
    public int m1005k() {
        return this.f33808r.size();
    }

    /* renamed from: l */
    public String m1004l() {
        int indexOf = this.f33811u.indexOf(47, this.f33803l.length() + 3);
        String str = this.f33811u;
        return this.f33811u.substring(indexOf, C6448c.m1635a(str, indexOf, str.length(), "?#"));
    }

    /* renamed from: a */
    static void m1029a(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            sb.append('/');
            sb.append(list.get(i));
        }
    }

    /* renamed from: m */
    public List<String> m1003m() {
        int indexOf = this.f33811u.indexOf(47, this.f33803l.length() + 3);
        String str = this.f33811u;
        int a = C6448c.m1635a(str, indexOf, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (indexOf < a) {
            int i = indexOf + 1;
            int a2 = C6448c.m1636a(this.f33811u, i, a, '/');
            arrayList.add(this.f33811u.substring(i, a2));
            indexOf = a2;
        }
        return arrayList;
    }

    /* renamed from: n */
    public List<String> m1002n() {
        return this.f33808r;
    }

    @Nullable
    /* renamed from: o */
    public String m1001o() {
        if (this.f33809s == null) {
            return null;
        }
        int indexOf = this.f33811u.indexOf(63) + 1;
        String str = this.f33811u;
        return this.f33811u.substring(indexOf, C6448c.m1636a(str, indexOf, str.length(), '#'));
    }

    /* renamed from: b */
    static void m1020b(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i = 0; i < size; i += 2) {
            String str = list.get(i);
            String str2 = list.get(i + 1);
            if (i > 0) {
                sb.append(Typography.amp);
            }
            sb.append(str);
            if (str2 != null) {
                sb.append('=');
                sb.append(str2);
            }
        }
    }

    /* renamed from: b */
    static List<String> m1021b(String str) {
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
    public String m1000p() {
        if (this.f33809s == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        m1020b(sb, this.f33809s);
        return sb.toString();
    }

    /* renamed from: q */
    public int m999q() {
        List<String> list = this.f33809s;
        if (list != null) {
            return list.size() / 2;
        }
        return 0;
    }

    @Nullable
    /* renamed from: c */
    public String m1018c(String str) {
        List<String> list = this.f33809s;
        if (list == null) {
            return null;
        }
        int size = list.size();
        for (int i = 0; i < size; i += 2) {
            if (str.equals(this.f33809s.get(i))) {
                return this.f33809s.get(i + 1);
            }
        }
        return null;
    }

    /* renamed from: r */
    public Set<String> m998r() {
        if (this.f33809s == null) {
            return Collections.emptySet();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = this.f33809s.size();
        for (int i = 0; i < size; i += 2) {
            linkedHashSet.add(this.f33809s.get(i));
        }
        return Collections.unmodifiableSet(linkedHashSet);
    }

    /* renamed from: d */
    public List<String> m1016d(String str) {
        if (this.f33809s == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        int size = this.f33809s.size();
        for (int i = 0; i < size; i += 2) {
            if (str.equals(this.f33809s.get(i))) {
                arrayList.add(this.f33809s.get(i + 1));
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* renamed from: a */
    public String m1037a(int i) {
        List<String> list = this.f33809s;
        if (list != null) {
            return list.get(i * 2);
        }
        throw new IndexOutOfBoundsException();
    }

    /* renamed from: b */
    public String m1022b(int i) {
        List<String> list = this.f33809s;
        if (list != null) {
            return list.get((i * 2) + 1);
        }
        throw new IndexOutOfBoundsException();
    }

    @Nullable
    /* renamed from: s */
    public String m997s() {
        if (this.f33810t == null) {
            return null;
        }
        return this.f33811u.substring(this.f33811u.indexOf(35) + 1);
    }

    @Nullable
    /* renamed from: t */
    public String m996t() {
        return this.f33810t;
    }

    /* renamed from: u */
    public String m995u() {
        return m1012f("/...").m980b("").m972d("").m977c().toString();
    }

    @Nullable
    /* renamed from: e */
    public HttpUrl m1014e(String str) {
        C6514a f = m1012f(str);
        if (f != null) {
            return f.m977c();
        }
        return null;
    }

    /* renamed from: v */
    public C6514a m994v() {
        C6514a aVar = new C6514a();
        aVar.f33813a = this.f33803l;
        aVar.f33814b = m1015e();
        aVar.f33815c = m1011g();
        aVar.f33816d = this.f33804m;
        aVar.f33817e = this.f33805n != m1036a(this.f33803l) ? this.f33805n : -1;
        aVar.f33818f.clear();
        aVar.f33818f.addAll(m1003m());
        aVar.m959m(m1001o());
        aVar.f33820h = m997s();
        return aVar;
    }

    @Nullable
    /* renamed from: f */
    public C6514a m1012f(String str) {
        try {
            return new C6514a().m984a(this, str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    @Nullable
    /* renamed from: g */
    public static HttpUrl m1010g(String str) {
        try {
            return m1008h(str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    /* renamed from: h */
    public static HttpUrl m1008h(String str) {
        return new C6514a().m984a((HttpUrl) null, str).m977c();
    }

    @Nullable
    /* renamed from: a */
    public static HttpUrl m1027a(URL url) {
        return m1010g(url.toString());
    }

    @Nullable
    /* renamed from: a */
    public static HttpUrl m1028a(URI uri) {
        return m1010g(uri.toString());
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof HttpUrl) && ((HttpUrl) obj).f33811u.equals(this.f33811u);
    }

    public int hashCode() {
        return this.f33811u.hashCode();
    }

    public String toString() {
        return this.f33811u;
    }

    @Nullable
    /* renamed from: w */
    public String m993w() {
        if (C6448c.m1611c(this.f33804m)) {
            return null;
        }
        return PublicSuffixDatabase.m1192a().m1191a(this.f33804m);
    }

    /* compiled from: HttpUrl.java */
    /* renamed from: okhttp3.v$a */
    /* loaded from: classes2.dex */
    public static final class C6514a {

        /* renamed from: i */
        static final String f33812i = "Invalid URL host";
        @Nullable

        /* renamed from: a */
        String f33813a;
        @Nullable

        /* renamed from: d */
        String f33816d;
        @Nullable

        /* renamed from: g */
        List<String> f33819g;
        @Nullable

        /* renamed from: h */
        String f33820h;

        /* renamed from: b */
        String f33814b = "";

        /* renamed from: c */
        String f33815c = "";

        /* renamed from: e */
        int f33817e = -1;

        /* renamed from: f */
        final List<String> f33818f = new ArrayList();

        public C6514a() {
            this.f33818f.add("");
        }

        /* renamed from: a */
        public C6514a m989a(String str) {
            if (str != null) {
                if (str.equalsIgnoreCase("http")) {
                    this.f33813a = "http";
                } else if (str.equalsIgnoreCase(C1423b.f9588a)) {
                    this.f33813a = C1423b.f9588a;
                } else {
                    throw new IllegalArgumentException("unexpected scheme: " + str);
                }
                return this;
            }
            throw new NullPointerException("scheme == null");
        }

        /* renamed from: b */
        public C6514a m980b(String str) {
            if (str != null) {
                this.f33814b = HttpUrl.m1032a(str, " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
                return this;
            }
            throw new NullPointerException("username == null");
        }

        /* renamed from: c */
        public C6514a m976c(String str) {
            if (str != null) {
                this.f33814b = HttpUrl.m1032a(str, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true);
                return this;
            }
            throw new NullPointerException("encodedUsername == null");
        }

        /* renamed from: d */
        public C6514a m972d(String str) {
            if (str != null) {
                this.f33815c = HttpUrl.m1032a(str, " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
                return this;
            }
            throw new NullPointerException("password == null");
        }

        /* renamed from: e */
        public C6514a m969e(String str) {
            if (str != null) {
                this.f33815c = HttpUrl.m1032a(str, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true);
                return this;
            }
            throw new NullPointerException("encodedPassword == null");
        }

        /* renamed from: f */
        public C6514a m967f(String str) {
            if (str != null) {
                String e = m968e(str, 0, str.length());
                if (e != null) {
                    this.f33816d = e;
                    return this;
                }
                throw new IllegalArgumentException("unexpected host: " + str);
            }
            throw new NullPointerException("host == null");
        }

        /* renamed from: a */
        public C6514a m991a(int i) {
            if (i <= 0 || i > 65535) {
                throw new IllegalArgumentException("unexpected port: " + i);
            }
            this.f33817e = i;
            return this;
        }

        /* renamed from: a */
        int m992a() {
            int i = this.f33817e;
            return i != -1 ? i : HttpUrl.m1036a(this.f33813a);
        }

        /* renamed from: g */
        public C6514a m965g(String str) {
            if (str != null) {
                m987a(str, 0, str.length(), false, false);
                return this;
            }
            throw new NullPointerException("pathSegment == null");
        }

        /* renamed from: h */
        public C6514a m964h(String str) {
            if (str != null) {
                return m985a(str, false);
            }
            throw new NullPointerException("pathSegments == null");
        }

        /* renamed from: i */
        public C6514a m963i(String str) {
            if (str != null) {
                m987a(str, 0, str.length(), false, true);
                return this;
            }
            throw new NullPointerException("encodedPathSegment == null");
        }

        /* renamed from: j */
        public C6514a m962j(String str) {
            if (str != null) {
                return m985a(str, true);
            }
            throw new NullPointerException("encodedPathSegments == null");
        }

        /* renamed from: a */
        private C6514a m985a(String str, boolean z) {
            int i = 0;
            do {
                int a = C6448c.m1635a(str, i, str.length(), "/\\");
                m987a(str, i, a, a < str.length(), z);
                i = a + 1;
            } while (i <= str.length());
            return this;
        }

        /* renamed from: a */
        public C6514a m990a(int i, String str) {
            if (str != null) {
                String a = HttpUrl.m1034a(str, 0, str.length(), HttpUrl.f33793c, false, false, false, true, null);
                if (m953s(a) || m952t(a)) {
                    throw new IllegalArgumentException("unexpected path segment: " + str);
                }
                this.f33818f.set(i, a);
                return this;
            }
            throw new NullPointerException("pathSegment == null");
        }

        /* renamed from: b */
        public C6514a m981b(int i, String str) {
            if (str != null) {
                String a = HttpUrl.m1034a(str, 0, str.length(), HttpUrl.f33793c, true, false, false, true, null);
                this.f33818f.set(i, a);
                if (!m953s(a) && !m952t(a)) {
                    return this;
                }
                throw new IllegalArgumentException("unexpected path segment: " + str);
            }
            throw new NullPointerException("encodedPathSegment == null");
        }

        /* renamed from: b */
        public C6514a m982b(int i) {
            this.f33818f.remove(i);
            if (this.f33818f.isEmpty()) {
                this.f33818f.add("");
            }
            return this;
        }

        /* renamed from: k */
        public C6514a m961k(String str) {
            if (str == null) {
                throw new NullPointerException("encodedPath == null");
            } else if (str.startsWith("/")) {
                m988a(str, 0, str.length());
                return this;
            } else {
                throw new IllegalArgumentException("unexpected encodedPath: " + str);
            }
        }

        /* renamed from: l */
        public C6514a m960l(@Nullable String str) {
            this.f33819g = str != null ? HttpUrl.m1021b(HttpUrl.m1032a(str, HttpUrl.f33795e, false, false, true, true)) : null;
            return this;
        }

        /* renamed from: m */
        public C6514a m959m(@Nullable String str) {
            this.f33819g = str != null ? HttpUrl.m1021b(HttpUrl.m1032a(str, HttpUrl.f33795e, true, false, true, true)) : null;
            return this;
        }

        /* renamed from: a */
        public C6514a m986a(String str, @Nullable String str2) {
            if (str != null) {
                if (this.f33819g == null) {
                    this.f33819g = new ArrayList();
                }
                this.f33819g.add(HttpUrl.m1032a(str, HttpUrl.f33797g, false, false, true, true));
                this.f33819g.add(str2 != null ? HttpUrl.m1032a(str2, HttpUrl.f33797g, false, false, true, true) : null);
                return this;
            }
            throw new NullPointerException("name == null");
        }

        /* renamed from: b */
        public C6514a m978b(String str, @Nullable String str2) {
            if (str != null) {
                if (this.f33819g == null) {
                    this.f33819g = new ArrayList();
                }
                this.f33819g.add(HttpUrl.m1032a(str, HttpUrl.f33796f, true, false, true, true));
                this.f33819g.add(str2 != null ? HttpUrl.m1032a(str2, HttpUrl.f33796f, true, false, true, true) : null);
                return this;
            }
            throw new NullPointerException("encodedName == null");
        }

        /* renamed from: c */
        public C6514a m974c(String str, @Nullable String str2) {
            m958n(str);
            m986a(str, str2);
            return this;
        }

        /* renamed from: d */
        public C6514a m970d(String str, @Nullable String str2) {
            m957o(str);
            m978b(str, str2);
            return this;
        }

        /* renamed from: n */
        public C6514a m958n(String str) {
            if (str == null) {
                throw new NullPointerException("name == null");
            } else if (this.f33819g == null) {
                return this;
            } else {
                m954r(HttpUrl.m1032a(str, HttpUrl.f33797g, false, false, true, true));
                return this;
            }
        }

        /* renamed from: o */
        public C6514a m957o(String str) {
            if (str == null) {
                throw new NullPointerException("encodedName == null");
            } else if (this.f33819g == null) {
                return this;
            } else {
                m954r(HttpUrl.m1032a(str, HttpUrl.f33796f, true, false, true, true));
                return this;
            }
        }

        /* renamed from: r */
        private void m954r(String str) {
            for (int size = this.f33819g.size() - 2; size >= 0; size -= 2) {
                if (str.equals(this.f33819g.get(size))) {
                    this.f33819g.remove(size + 1);
                    this.f33819g.remove(size);
                    if (this.f33819g.isEmpty()) {
                        this.f33819g = null;
                        return;
                    }
                }
            }
        }

        /* renamed from: p */
        public C6514a m956p(@Nullable String str) {
            this.f33820h = str != null ? HttpUrl.m1032a(str, "", false, false, false, false) : null;
            return this;
        }

        /* renamed from: q */
        public C6514a m955q(@Nullable String str) {
            this.f33820h = str != null ? HttpUrl.m1032a(str, "", true, false, false, false) : null;
            return this;
        }

        /* renamed from: b */
        C6514a m983b() {
            int size = this.f33818f.size();
            for (int i = 0; i < size; i++) {
                this.f33818f.set(i, HttpUrl.m1032a(this.f33818f.get(i), HttpUrl.f33794d, true, true, false, true));
            }
            List<String> list = this.f33819g;
            if (list != null) {
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    String str = this.f33819g.get(i2);
                    if (str != null) {
                        this.f33819g.set(i2, HttpUrl.m1032a(str, HttpUrl.f33798h, true, true, true, true));
                    }
                }
            }
            String str2 = this.f33820h;
            if (str2 != null) {
                this.f33820h = HttpUrl.m1032a(str2, HttpUrl.f33801k, true, true, false, false);
            }
            return this;
        }

        /* renamed from: c */
        public HttpUrl m977c() {
            if (this.f33813a == null) {
                throw new IllegalStateException("scheme == null");
            } else if (this.f33816d != null) {
                return new HttpUrl(this);
            } else {
                throw new IllegalStateException("host == null");
            }
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            String str = this.f33813a;
            if (str != null) {
                sb.append(str);
                sb.append("://");
            } else {
                sb.append("//");
            }
            if (!this.f33814b.isEmpty() || !this.f33815c.isEmpty()) {
                sb.append(this.f33814b);
                if (!this.f33815c.isEmpty()) {
                    sb.append(':');
                    sb.append(this.f33815c);
                }
                sb.append('@');
            }
            String str2 = this.f33816d;
            if (str2 != null) {
                if (str2.indexOf(58) != -1) {
                    sb.append('[');
                    sb.append(this.f33816d);
                    sb.append(']');
                } else {
                    sb.append(this.f33816d);
                }
            }
            if (!(this.f33817e == -1 && this.f33813a == null)) {
                int a = m992a();
                String str3 = this.f33813a;
                if (str3 == null || a != HttpUrl.m1036a(str3)) {
                    sb.append(':');
                    sb.append(a);
                }
            }
            HttpUrl.m1029a(sb, this.f33818f);
            if (this.f33819g != null) {
                sb.append('?');
                HttpUrl.m1020b(sb, this.f33819g);
            }
            if (this.f33820h != null) {
                sb.append('#');
                sb.append(this.f33820h);
            }
            return sb.toString();
        }

        /* renamed from: a */
        C6514a m984a(@Nullable HttpUrl vVar, String str) {
            int b;
            int a;
            int i;
            int a2 = C6448c.m1637a(str, 0, str.length());
            int b2 = C6448c.m1615b(str, a2, str.length());
            if (m979b(str, a2, b2) != -1) {
                if (str.regionMatches(true, a2, "https:", 0, 6)) {
                    this.f33813a = C1423b.f9588a;
                    a2 += 6;
                } else if (str.regionMatches(true, a2, "http:", 0, 5)) {
                    this.f33813a = "http";
                    a2 += 5;
                } else {
                    throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but was '" + str.substring(0, b) + "'");
                }
            } else if (vVar != null) {
                this.f33813a = vVar.f33803l;
            } else {
                throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but no colon was found");
            }
            int c = m975c(str, a2, b2);
            char c2 = '#';
            if (c >= 2 || vVar == null || !vVar.f33803l.equals(this.f33813a)) {
                int i2 = a2 + c;
                boolean z = false;
                boolean z2 = false;
                while (true) {
                    a = C6448c.m1635a(str, i2, b2, "@/\\?#");
                    char charAt = a != b2 ? str.charAt(a) : (char) 65535;
                    if (!(charAt == 65535 || charAt == c2 || charAt == '/' || charAt == '\\')) {
                        switch (charAt) {
                            case '@':
                                if (!z) {
                                    int a3 = C6448c.m1636a(str, i2, a, ':');
                                    i = a;
                                    String a4 = HttpUrl.m1034a(str, i2, a3, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                                    if (z2) {
                                        a4 = this.f33814b + "%40" + a4;
                                    }
                                    this.f33814b = a4;
                                    if (a3 != i) {
                                        this.f33815c = HttpUrl.m1034a(str, a3 + 1, i, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                                        z = true;
                                    }
                                    z2 = true;
                                } else {
                                    i = a;
                                    this.f33815c += "%40" + HttpUrl.m1034a(str, i2, i, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                                }
                                i2 = i + 1;
                                break;
                        }
                        c2 = '#';
                    }
                }
                int d = m971d(str, i2, a);
                int i3 = d + 1;
                if (i3 < a) {
                    this.f33816d = m968e(str, i2, d);
                    this.f33817e = m966f(str, i3, a);
                    if (this.f33817e == -1) {
                        throw new IllegalArgumentException("Invalid URL port: \"" + str.substring(i3, a) + Typography.quote);
                    }
                } else {
                    this.f33816d = m968e(str, i2, d);
                    this.f33817e = HttpUrl.m1036a(this.f33813a);
                }
                if (this.f33816d != null) {
                    a2 = a;
                } else {
                    throw new IllegalArgumentException("Invalid URL host: \"" + str.substring(i2, d) + Typography.quote);
                }
            } else {
                this.f33814b = vVar.m1015e();
                this.f33815c = vVar.m1011g();
                this.f33816d = vVar.f33804m;
                this.f33817e = vVar.f33805n;
                this.f33818f.clear();
                this.f33818f.addAll(vVar.m1003m());
                if (a2 == b2 || str.charAt(a2) == '#') {
                    m959m(vVar.m1001o());
                }
            }
            int a5 = C6448c.m1635a(str, a2, b2, "?#");
            m988a(str, a2, a5);
            if (a5 < b2 && str.charAt(a5) == '?') {
                int a6 = C6448c.m1636a(str, a5, b2, '#');
                this.f33819g = HttpUrl.m1021b(HttpUrl.m1034a(str, a5 + 1, a6, HttpUrl.f33795e, true, false, true, true, null));
                a5 = a6;
            }
            if (a5 < b2 && str.charAt(a5) == '#') {
                this.f33820h = HttpUrl.m1034a(str, 1 + a5, b2, "", true, false, false, false, null);
            }
            return this;
        }

        /* renamed from: a */
        private void m988a(String str, int i, int i2) {
            if (i != i2) {
                char charAt = str.charAt(i);
                if (charAt == '/' || charAt == '\\') {
                    this.f33818f.clear();
                    this.f33818f.add("");
                    i++;
                } else {
                    List<String> list = this.f33818f;
                    list.set(list.size() - 1, "");
                }
                while (i < i2) {
                    i = C6448c.m1635a(str, i, i2, "/\\");
                    boolean z = i < i2;
                    m987a(str, i, i, z, true);
                    if (z) {
                        i++;
                    }
                }
            }
        }

        /* renamed from: a */
        private void m987a(String str, int i, int i2, boolean z, boolean z2) {
            String a = HttpUrl.m1034a(str, i, i2, HttpUrl.f33793c, z2, false, false, true, null);
            if (!m953s(a)) {
                if (m952t(a)) {
                    m973d();
                    return;
                }
                List<String> list = this.f33818f;
                if (list.get(list.size() - 1).isEmpty()) {
                    List<String> list2 = this.f33818f;
                    list2.set(list2.size() - 1, a);
                } else {
                    this.f33818f.add(a);
                }
                if (z) {
                    this.f33818f.add("");
                }
            }
        }

        /* renamed from: s */
        private boolean m953s(String str) {
            return str.equals(".") || str.equalsIgnoreCase("%2e");
        }

        /* renamed from: t */
        private boolean m952t(String str) {
            return str.equals("..") || str.equalsIgnoreCase("%2e.") || str.equalsIgnoreCase(".%2e") || str.equalsIgnoreCase("%2e%2e");
        }

        /* renamed from: d */
        private void m973d() {
            List<String> list = this.f33818f;
            if (!list.remove(list.size() - 1).isEmpty() || this.f33818f.isEmpty()) {
                this.f33818f.add("");
                return;
            }
            List<String> list2 = this.f33818f;
            list2.set(list2.size() - 1, "");
        }

        /* renamed from: b */
        private static int m979b(String str, int i, int i2) {
            if (i2 - i < 2) {
                return -1;
            }
            char charAt = str.charAt(i);
            if ((charAt < 'a' || charAt > 'z') && (charAt < 'A' || charAt > 'Z')) {
                return -1;
            }
            while (true) {
                i++;
                if (i >= i2) {
                    return -1;
                }
                char charAt2 = str.charAt(i);
                if (charAt2 < 'a' || charAt2 > 'z') {
                    if (charAt2 < 'A' || charAt2 > 'Z') {
                        if (charAt2 < '0' || charAt2 > '9') {
                            if (!(charAt2 == '+' || charAt2 == '-' || charAt2 == '.')) {
                                if (charAt2 == ':') {
                                    return i;
                                }
                                return -1;
                            }
                        }
                    }
                }
            }
        }

        /* renamed from: c */
        private static int m975c(String str, int i, int i2) {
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
        private static int m971d(String str, int i, int i2) {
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
        private static String m968e(String str, int i, int i2) {
            return C6448c.m1638a(HttpUrl.m1033a(str, i, i2, false));
        }

        /* renamed from: f */
        private static int m966f(String str, int i, int i2) {
            try {
                int parseInt = Integer.parseInt(HttpUrl.m1034a(str, i, i2, "", false, false, false, true, null));
                if (parseInt <= 0 || parseInt > 65535) {
                    return -1;
                }
                return parseInt;
            } catch (NumberFormatException unused) {
                return -1;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m1030a(String str, boolean z) {
        return m1033a(str, 0, str.length(), z);
    }

    /* renamed from: a */
    private List<String> m1026a(List<String> list, boolean z) {
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            String str = list.get(i);
            arrayList.add(str != null ? m1030a(str, z) : null);
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* renamed from: a */
    static String m1033a(String str, int i, int i2, boolean z) {
        for (int i3 = i; i3 < i2; i3++) {
            char charAt = str.charAt(i3);
            if (charAt == '%' || (charAt == '+' && z)) {
                C6525c cVar = new C6525c();
                cVar.mo689b(str, i, i3);
                m1024a(cVar, str, i3, i2, z);
                return cVar.mo634t();
            }
        }
        return str.substring(i, i2);
    }

    /* renamed from: a */
    static void m1024a(C6525c cVar, String str, int i, int i2, boolean z) {
        int i3;
        while (i < i2) {
            int codePointAt = str.codePointAt(i);
            if (codePointAt != 37 || (i3 = i + 2) >= i2) {
                if (codePointAt == 43 && z) {
                    cVar.mo677m(32);
                    i += Character.charCount(codePointAt);
                }
                cVar.mo676n(codePointAt);
                i += Character.charCount(codePointAt);
            } else {
                int a = C6448c.m1643a(str.charAt(i + 1));
                int a2 = C6448c.m1643a(str.charAt(i3));
                if (!(a == -1 || a2 == -1)) {
                    cVar.mo677m((a << 4) + a2);
                    i = i3;
                    i += Character.charCount(codePointAt);
                }
                cVar.mo676n(codePointAt);
                i += Character.charCount(codePointAt);
            }
        }
    }

    /* renamed from: a */
    static boolean m1035a(String str, int i, int i2) {
        int i3 = i + 2;
        return i3 < i2 && str.charAt(i) == '%' && C6448c.m1643a(str.charAt(i + 1)) != -1 && C6448c.m1643a(str.charAt(i3)) != -1;
    }

    /* renamed from: a */
    static String m1034a(String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
        int i3 = i;
        while (i3 < i2) {
            int codePointAt = str.codePointAt(i3);
            if (codePointAt >= 32 && codePointAt != 127 && (codePointAt < 128 || !z4)) {
                if (str2.indexOf(codePointAt) == -1 && ((codePointAt != 37 || (z && (!z2 || m1035a(str, i3, i2)))) && (codePointAt != 43 || !z3))) {
                    i3 += Character.charCount(codePointAt);
                }
            }
            C6525c cVar = new C6525c();
            cVar.mo689b(str, i, i3);
            m1025a(cVar, str, i3, i2, str2, z, z2, z3, z4, charset);
            return cVar.mo634t();
        }
        return str.substring(i, i2);
    }

    /* renamed from: a */
    static void m1025a(C6525c cVar, String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
        C6525c cVar2 = null;
        while (i < i2) {
            int codePointAt = str.codePointAt(i);
            if (!z || !(codePointAt == 9 || codePointAt == 10 || codePointAt == 12 || codePointAt == 13)) {
                if (codePointAt == 43 && z3) {
                    cVar.mo690b(z ? "+" : "%2B");
                } else if (codePointAt < 32 || codePointAt == 127 || ((codePointAt >= 128 && z4) || str2.indexOf(codePointAt) != -1 || (codePointAt == 37 && (!z || (z2 && !m1035a(str, i, i2)))))) {
                    if (cVar2 == null) {
                        cVar2 = new C6525c();
                    }
                    if (charset == null || charset.equals(C6448c.f33231e)) {
                        cVar2.mo676n(codePointAt);
                    } else {
                        cVar2.mo688b(str, i, Character.charCount(codePointAt) + i, charset);
                    }
                    while (!cVar2.mo648g()) {
                        int j = cVar2.mo644j() & 255;
                        cVar.mo677m(37);
                        cVar.mo677m((int) f33802o[(j >> 4) & 15]);
                        cVar.mo677m((int) f33802o[j & 15]);
                    }
                } else {
                    cVar.mo676n(codePointAt);
                }
            }
            i += Character.charCount(codePointAt);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m1031a(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
        return m1034a(str, 0, str.length(), str2, z, z2, z3, z4, charset);
    }

    /* renamed from: a */
    static String m1032a(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4) {
        return m1034a(str, 0, str.length(), str2, z, z2, z3, z4, null);
    }
}
