package p054c;

import com.tencent.qcloud.core.http.HttpConstants;
import com.tencent.qcloud.core.util.IOUtils;
import java.net.InetAddress;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;
import org.slf4j.Marker;
import p054c.p055a.Util;
import p462d.Buffer;

/* renamed from: c.t */
/* loaded from: classes.dex */
public final class HttpUrl {

    /* renamed from: d */
    private static final char[] f5067d = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: a */
    final String f5068a;

    /* renamed from: b */
    final String f5069b;

    /* renamed from: c */
    final int f5070c;

    /* renamed from: e */
    private final String f5071e;

    /* renamed from: f */
    private final String f5072f;

    /* renamed from: g */
    private final List<String> f5073g;
    @Nullable

    /* renamed from: h */
    private final List<String> f5074h;
    @Nullable

    /* renamed from: i */
    private final String f5075i;

    /* renamed from: j */
    private final String f5076j;

    /* renamed from: a */
    static int m21031a(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        }
        if (c >= 'a' && c <= 'f') {
            return (c - 'a') + 10;
        }
        if (c < 'A' || c > 'F') {
            return -1;
        }
        return (c - 'A') + 10;
    }

    HttpUrl(C0893a aVar) {
        this.f5068a = aVar.f5077a;
        this.f5071e = m21023a(aVar.f5078b, false);
        this.f5072f = m21023a(aVar.f5079c, false);
        this.f5069b = aVar.f5080d;
        this.f5070c = aVar.m21000a();
        this.f5073g = m21020a(aVar.f5082f, false);
        String str = null;
        this.f5074h = aVar.f5083g != null ? m21020a(aVar.f5083g, true) : null;
        this.f5075i = aVar.f5084h != null ? m21023a(aVar.f5084h, false) : str;
        this.f5076j = aVar.toString();
    }

    /* renamed from: a */
    public URL m21032a() {
        try {
            return new URL(this.f5076j);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: b */
    public URI m21019b() {
        String aVar = m21001o().m20990b().toString();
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
    public String m21016c() {
        return this.f5068a;
    }

    /* renamed from: d */
    public boolean m21014d() {
        return this.f5068a.equals(HttpConstants.Scheme.HTTPS);
    }

    /* renamed from: e */
    public String m21012e() {
        if (this.f5071e.isEmpty()) {
            return "";
        }
        int length = this.f5068a.length() + 3;
        String str = this.f5076j;
        return this.f5076j.substring(length, Util.m21473a(str, length, str.length(), ":@"));
    }

    /* renamed from: f */
    public String m21010f() {
        if (this.f5072f.isEmpty()) {
            return "";
        }
        int indexOf = this.f5076j.indexOf(64);
        return this.f5076j.substring(this.f5076j.indexOf(58, this.f5068a.length() + 3) + 1, indexOf);
    }

    /* renamed from: g */
    public String m21009g() {
        return this.f5069b;
    }

    /* renamed from: h */
    public int m21008h() {
        return this.f5070c;
    }

    /* renamed from: a */
    public static int m21028a(String str) {
        if (str.equals("http")) {
            return 80;
        }
        return str.equals(HttpConstants.Scheme.HTTPS) ? 443 : -1;
    }

    /* renamed from: i */
    public String m21007i() {
        int indexOf = this.f5076j.indexOf(47, this.f5068a.length() + 3);
        String str = this.f5076j;
        return this.f5076j.substring(indexOf, Util.m21473a(str, indexOf, str.length(), "?#"));
    }

    /* renamed from: a */
    static void m21022a(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            sb.append(IOUtils.DIR_SEPARATOR_UNIX);
            sb.append(list.get(i));
        }
    }

    /* renamed from: j */
    public List<String> m21006j() {
        int indexOf = this.f5076j.indexOf(47, this.f5068a.length() + 3);
        String str = this.f5076j;
        int a = Util.m21473a(str, indexOf, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (indexOf < a) {
            int i = indexOf + 1;
            int a2 = Util.m21474a(this.f5076j, i, a, (char) IOUtils.DIR_SEPARATOR_UNIX);
            arrayList.add(this.f5076j.substring(i, a2));
            indexOf = a2;
        }
        return arrayList;
    }

    @Nullable
    /* renamed from: k */
    public String m21005k() {
        if (this.f5074h == null) {
            return null;
        }
        int indexOf = this.f5076j.indexOf(63) + 1;
        String str = this.f5076j;
        return this.f5076j.substring(indexOf, Util.m21474a(str, indexOf + 1, str.length(), '#'));
    }

    /* renamed from: b */
    static void m21017b(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i = 0; i < size; i += 2) {
            String str = list.get(i);
            String str2 = list.get(i + 1);
            if (i > 0) {
                sb.append('&');
            }
            sb.append(str);
            if (str2 != null) {
                sb.append('=');
                sb.append(str2);
            }
        }
    }

    /* renamed from: b */
    static List<String> m21018b(String str) {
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
    /* renamed from: l */
    public String m21004l() {
        if (this.f5074h == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        m21017b(sb, this.f5074h);
        return sb.toString();
    }

    @Nullable
    /* renamed from: m */
    public String m21003m() {
        if (this.f5075i == null) {
            return null;
        }
        return this.f5076j.substring(this.f5076j.indexOf(35) + 1);
    }

    /* renamed from: n */
    public String m21002n() {
        return m21013d("/...").m20989b("").m20985c("").m20986c().toString();
    }

    @Nullable
    /* renamed from: c */
    public HttpUrl m21015c(String str) {
        C0893a d = m21013d(str);
        if (d != null) {
            return d.m20986c();
        }
        return null;
    }

    /* renamed from: o */
    public C0893a m21001o() {
        C0893a aVar = new C0893a();
        aVar.f5077a = this.f5068a;
        aVar.f5078b = m21012e();
        aVar.f5079c = m21010f();
        aVar.f5080d = this.f5069b;
        aVar.f5081e = this.f5070c != m21028a(this.f5068a) ? this.f5070c : -1;
        aVar.f5082f.clear();
        aVar.f5082f.addAll(m21006j());
        aVar.m20978f(m21005k());
        aVar.f5084h = m21003m();
        return aVar;
    }

    @Nullable
    /* renamed from: d */
    public C0893a m21013d(String str) {
        C0893a aVar = new C0893a();
        if (aVar.m20998a(this, str) == C0893a.EnumC0894a.SUCCESS) {
            return aVar;
        }
        return null;
    }

    @Nullable
    /* renamed from: e */
    public static HttpUrl m21011e(String str) {
        C0893a aVar = new C0893a();
        if (aVar.m20998a((HttpUrl) null, str) == C0893a.EnumC0894a.SUCCESS) {
            return aVar.m20986c();
        }
        return null;
    }

    @Nullable
    /* renamed from: a */
    public static HttpUrl m21021a(URL url) {
        return m21011e(url.toString());
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof HttpUrl) && ((HttpUrl) obj).f5076j.equals(this.f5076j);
    }

    public int hashCode() {
        return this.f5076j.hashCode();
    }

    public String toString() {
        return this.f5076j;
    }

    /* compiled from: HttpUrl.java */
    /* renamed from: c.t$a */
    /* loaded from: classes.dex */
    public static final class C0893a {
        @Nullable

        /* renamed from: a */
        String f5077a;
        @Nullable

        /* renamed from: d */
        String f5080d;
        @Nullable

        /* renamed from: g */
        List<String> f5083g;
        @Nullable

        /* renamed from: h */
        String f5084h;

        /* renamed from: b */
        String f5078b = "";

        /* renamed from: c */
        String f5079c = "";

        /* renamed from: e */
        int f5081e = -1;

        /* renamed from: f */
        final List<String> f5082f = new ArrayList();

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: HttpUrl.java */
        /* renamed from: c.t$a$a */
        /* loaded from: classes.dex */
        public enum EnumC0894a {
            SUCCESS,
            MISSING_SCHEME,
            UNSUPPORTED_SCHEME,
            INVALID_PORT,
            INVALID_HOST
        }

        public C0893a() {
            this.f5082f.add("");
        }

        /* renamed from: a */
        public C0893a m20997a(String str) {
            if (str != null) {
                if (str.equalsIgnoreCase("http")) {
                    this.f5077a = "http";
                } else if (str.equalsIgnoreCase(HttpConstants.Scheme.HTTPS)) {
                    this.f5077a = HttpConstants.Scheme.HTTPS;
                } else {
                    throw new IllegalArgumentException("unexpected scheme: " + str);
                }
                return this;
            }
            throw new NullPointerException("scheme == null");
        }

        /* renamed from: b */
        public C0893a m20989b(String str) {
            if (str != null) {
                this.f5078b = HttpUrl.m21024a(str, " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
                return this;
            }
            throw new NullPointerException("username == null");
        }

        /* renamed from: c */
        public C0893a m20985c(String str) {
            if (str != null) {
                this.f5079c = HttpUrl.m21024a(str, " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
                return this;
            }
            throw new NullPointerException("password == null");
        }

        /* renamed from: d */
        public C0893a m20982d(String str) {
            if (str != null) {
                String e = m20979e(str, 0, str.length());
                if (e != null) {
                    this.f5080d = e;
                    return this;
                }
                throw new IllegalArgumentException("unexpected host: " + str);
            }
            throw new NullPointerException("host == null");
        }

        /* renamed from: a */
        public C0893a m20999a(int i) {
            if (i <= 0 || i > 65535) {
                throw new IllegalArgumentException("unexpected port: " + i);
            }
            this.f5081e = i;
            return this;
        }

        /* renamed from: a */
        int m21000a() {
            int i = this.f5081e;
            return i != -1 ? i : HttpUrl.m21028a(this.f5077a);
        }

        /* renamed from: e */
        public C0893a m20980e(String str) {
            if (str != null) {
                return m20992a(str, false);
            }
            throw new NullPointerException("pathSegments == null");
        }

        /* renamed from: a */
        private C0893a m20992a(String str, boolean z) {
            int i = 0;
            do {
                int a = Util.m21473a(str, i, str.length(), "/\\");
                m20995a(str, i, a, a < str.length(), z);
                i = a + 1;
            } while (i <= str.length());
            return this;
        }

        /* renamed from: f */
        public C0893a m20978f(@Nullable String str) {
            this.f5083g = str != null ? HttpUrl.m21018b(HttpUrl.m21024a(str, " \"'<>#", true, false, true, true)) : null;
            return this;
        }

        /* renamed from: a */
        public C0893a m20993a(String str, @Nullable String str2) {
            if (str != null) {
                if (this.f5083g == null) {
                    this.f5083g = new ArrayList();
                }
                this.f5083g.add(HttpUrl.m21024a(str, " \"'<>#&=", false, false, true, true));
                this.f5083g.add(str2 != null ? HttpUrl.m21024a(str2, " \"'<>#&=", false, false, true, true) : null);
                return this;
            }
            throw new NullPointerException("name == null");
        }

        /* renamed from: b */
        public C0893a m20987b(String str, @Nullable String str2) {
            if (str != null) {
                if (this.f5083g == null) {
                    this.f5083g = new ArrayList();
                }
                this.f5083g.add(HttpUrl.m21024a(str, " \"'<>#&=", true, false, true, true));
                this.f5083g.add(str2 != null ? HttpUrl.m21024a(str2, " \"'<>#&=", true, false, true, true) : null);
                return this;
            }
            throw new NullPointerException("encodedName == null");
        }

        /* renamed from: b */
        C0893a m20990b() {
            int size = this.f5082f.size();
            for (int i = 0; i < size; i++) {
                this.f5082f.set(i, HttpUrl.m21024a(this.f5082f.get(i), "[]", true, true, false, true));
            }
            List<String> list = this.f5083g;
            if (list != null) {
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    String str = this.f5083g.get(i2);
                    if (str != null) {
                        this.f5083g.set(i2, HttpUrl.m21024a(str, "\\^`{|}", true, true, true, true));
                    }
                }
            }
            String str2 = this.f5084h;
            if (str2 != null) {
                this.f5084h = HttpUrl.m21024a(str2, " \"#<>\\^`{|}", true, true, false, false);
            }
            return this;
        }

        /* renamed from: c */
        public HttpUrl m20986c() {
            if (this.f5077a == null) {
                throw new IllegalStateException("scheme == null");
            } else if (this.f5080d != null) {
                return new HttpUrl(this);
            } else {
                throw new IllegalStateException("host == null");
            }
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.f5077a);
            sb.append("://");
            if (!this.f5078b.isEmpty() || !this.f5079c.isEmpty()) {
                sb.append(this.f5078b);
                if (!this.f5079c.isEmpty()) {
                    sb.append(':');
                    sb.append(this.f5079c);
                }
                sb.append('@');
            }
            if (this.f5080d.indexOf(58) != -1) {
                sb.append('[');
                sb.append(this.f5080d);
                sb.append(']');
            } else {
                sb.append(this.f5080d);
            }
            int a = m21000a();
            if (a != HttpUrl.m21028a(this.f5077a)) {
                sb.append(':');
                sb.append(a);
            }
            HttpUrl.m21022a(sb, this.f5082f);
            if (this.f5083g != null) {
                sb.append('?');
                HttpUrl.m21017b(sb, this.f5083g);
            }
            if (this.f5084h != null) {
                sb.append('#');
                sb.append(this.f5084h);
            }
            return sb.toString();
        }

        /* renamed from: a */
        EnumC0894a m20998a(@Nullable HttpUrl tVar, String str) {
            int i;
            int a;
            int i2;
            int a2 = Util.m21475a(str, 0, str.length());
            int b = Util.m21462b(str, a2, str.length());
            if (m20988b(str, a2, b) != -1) {
                if (str.regionMatches(true, a2, "https:", 0, 6)) {
                    this.f5077a = HttpConstants.Scheme.HTTPS;
                    a2 += 6;
                } else if (!str.regionMatches(true, a2, "http:", 0, 5)) {
                    return EnumC0894a.UNSUPPORTED_SCHEME;
                } else {
                    this.f5077a = "http";
                    a2 += 5;
                }
            } else if (tVar == null) {
                return EnumC0894a.MISSING_SCHEME;
            } else {
                this.f5077a = tVar.f5068a;
            }
            int c = m20984c(str, a2, b);
            char c2 = '#';
            if (c >= 2 || tVar == null || !tVar.f5068a.equals(this.f5077a)) {
                int i3 = a2 + c;
                boolean z = false;
                boolean z2 = false;
                while (true) {
                    a = Util.m21473a(str, i3, b, "@/\\?#");
                    char charAt = a != b ? str.charAt(a) : (char) 65535;
                    if (!(charAt == 65535 || charAt == c2 || charAt == '/' || charAt == '\\')) {
                        switch (charAt) {
                            case '@':
                                if (!z) {
                                    int a3 = Util.m21474a(str, i3, a, ':');
                                    i2 = a;
                                    String a4 = HttpUrl.m21026a(str, i3, a3, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true);
                                    if (z2) {
                                        a4 = this.f5078b + "%40" + a4;
                                    }
                                    this.f5078b = a4;
                                    if (a3 != i2) {
                                        this.f5079c = HttpUrl.m21026a(str, a3 + 1, i2, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true);
                                        z = true;
                                    }
                                    z2 = true;
                                } else {
                                    i2 = a;
                                    this.f5079c += "%40" + HttpUrl.m21026a(str, i3, i2, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true);
                                }
                                i3 = i2 + 1;
                                break;
                        }
                        c2 = '#';
                    }
                }
                i = a;
                int d = m20981d(str, i3, i);
                int i4 = d + 1;
                if (i4 < i) {
                    this.f5080d = m20979e(str, i3, d);
                    this.f5081e = m20975g(str, i4, i);
                    if (this.f5081e == -1) {
                        return EnumC0894a.INVALID_PORT;
                    }
                } else {
                    this.f5080d = m20979e(str, i3, d);
                    this.f5081e = HttpUrl.m21028a(this.f5077a);
                }
                if (this.f5080d == null) {
                    return EnumC0894a.INVALID_HOST;
                }
            } else {
                this.f5078b = tVar.m21012e();
                this.f5079c = tVar.m21010f();
                this.f5080d = tVar.f5069b;
                this.f5081e = tVar.f5070c;
                this.f5082f.clear();
                this.f5082f.addAll(tVar.m21006j());
                if (a2 == b || str.charAt(a2) == '#') {
                    m20978f(tVar.m21005k());
                }
                i = a2;
            }
            int a5 = Util.m21473a(str, i, b, "?#");
            m20996a(str, i, a5);
            if (a5 < b && str.charAt(a5) == '?') {
                int a6 = Util.m21474a(str, a5, b, '#');
                this.f5083g = HttpUrl.m21018b(HttpUrl.m21026a(str, a5 + 1, a6, " \"'<>#", true, false, true, true));
                a5 = a6;
            }
            if (a5 < b && str.charAt(a5) == '#') {
                this.f5084h = HttpUrl.m21026a(str, 1 + a5, b, "", true, false, false, false);
            }
            return EnumC0894a.SUCCESS;
        }

        /* renamed from: a */
        private void m20996a(String str, int i, int i2) {
            if (i != i2) {
                char charAt = str.charAt(i);
                if (charAt == '/' || charAt == '\\') {
                    this.f5082f.clear();
                    this.f5082f.add("");
                    i++;
                } else {
                    List<String> list = this.f5082f;
                    list.set(list.size() - 1, "");
                }
                while (i < i2) {
                    i = Util.m21473a(str, i, i2, "/\\");
                    boolean z = i < i2;
                    m20995a(str, i, i, z, true);
                    if (z) {
                        i++;
                    }
                }
            }
        }

        /* renamed from: a */
        private void m20995a(String str, int i, int i2, boolean z, boolean z2) {
            String a = HttpUrl.m21026a(str, i, i2, " \"<>^`{}|/\\?#", z2, false, false, true);
            if (!m20976g(a)) {
                if (m20974h(a)) {
                    m20983d();
                    return;
                }
                List<String> list = this.f5082f;
                if (list.get(list.size() - 1).isEmpty()) {
                    List<String> list2 = this.f5082f;
                    list2.set(list2.size() - 1, a);
                } else {
                    this.f5082f.add(a);
                }
                if (z) {
                    this.f5082f.add("");
                }
            }
        }

        /* renamed from: g */
        private boolean m20976g(String str) {
            return str.equals(".") || str.equalsIgnoreCase("%2e");
        }

        /* renamed from: h */
        private boolean m20974h(String str) {
            return str.equals("..") || str.equalsIgnoreCase("%2e.") || str.equalsIgnoreCase(".%2e") || str.equalsIgnoreCase("%2e%2e");
        }

        /* renamed from: d */
        private void m20983d() {
            List<String> list = this.f5082f;
            if (!list.remove(list.size() - 1).isEmpty() || this.f5082f.isEmpty()) {
                this.f5082f.add("");
                return;
            }
            List<String> list2 = this.f5082f;
            list2.set(list2.size() - 1, "");
        }

        /* renamed from: b */
        private static int m20988b(String str, int i, int i2) {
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
        private static int m20984c(String str, int i, int i2) {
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
        private static int m20981d(String str, int i, int i2) {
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
        private static String m20979e(String str, int i, int i2) {
            InetAddress inetAddress;
            String a = HttpUrl.m21025a(str, i, i2, false);
            if (!a.contains(":")) {
                return Util.m21476a(a);
            }
            if (!a.startsWith("[") || !a.endsWith("]")) {
                inetAddress = m20977f(a, 0, a.length());
            } else {
                inetAddress = m20977f(a, 1, a.length() - 1);
            }
            if (inetAddress == null) {
                return null;
            }
            byte[] address = inetAddress.getAddress();
            if (address.length == 16) {
                return m20991a(address);
            }
            throw new AssertionError();
        }

        /* JADX WARN: Code restructure failed: missing block: B:40:0x007c, code lost:
            return null;
         */
        /* JADX WARN: Removed duplicated region for block: B:32:0x0052  */
        @javax.annotation.Nullable
        /* renamed from: f */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static java.net.InetAddress m20977f(java.lang.String r10, int r11, int r12) {
            /*
                r0 = 16
                byte[] r0 = new byte[r0]
                r1 = -1
                r2 = 0
                r3 = 0
                r4 = -1
                r5 = -1
            L_0x0009:
                r6 = 0
                if (r11 >= r12) goto L_0x007d
                int r7 = r0.length
                if (r3 != r7) goto L_0x0010
                return r6
            L_0x0010:
                int r7 = r11 + 2
                if (r7 > r12) goto L_0x0029
                java.lang.String r8 = "::"
                r9 = 2
                boolean r8 = r10.regionMatches(r11, r8, r2, r9)
                if (r8 == 0) goto L_0x0029
                if (r4 == r1) goto L_0x0020
                return r6
            L_0x0020:
                int r3 = r3 + 2
                if (r7 != r12) goto L_0x0026
                r4 = r3
                goto L_0x007d
            L_0x0026:
                r4 = r3
                r5 = r7
                goto L_0x004e
            L_0x0029:
                if (r3 == 0) goto L_0x004d
                java.lang.String r7 = ":"
                r8 = 1
                boolean r7 = r10.regionMatches(r11, r7, r2, r8)
                if (r7 == 0) goto L_0x0038
                int r11 = r11 + 1
                r5 = r11
                goto L_0x004e
            L_0x0038:
                java.lang.String r7 = "."
                boolean r11 = r10.regionMatches(r11, r7, r2, r8)
                if (r11 == 0) goto L_0x004c
                int r11 = r3 + (-2)
                boolean r10 = m20994a(r10, r5, r12, r0, r11)
                if (r10 != 0) goto L_0x0049
                return r6
            L_0x0049:
                int r3 = r3 + 2
                goto L_0x007d
            L_0x004c:
                return r6
            L_0x004d:
                r5 = r11
            L_0x004e:
                r11 = r5
                r7 = 0
            L_0x0050:
                if (r11 >= r12) goto L_0x0063
                char r8 = r10.charAt(r11)
                int r8 = p054c.HttpUrl.m21031a(r8)
                if (r8 != r1) goto L_0x005d
                goto L_0x0063
            L_0x005d:
                int r7 = r7 << 4
                int r7 = r7 + r8
                int r11 = r11 + 1
                goto L_0x0050
            L_0x0063:
                int r8 = r11 - r5
                if (r8 == 0) goto L_0x007c
                r9 = 4
                if (r8 <= r9) goto L_0x006b
                goto L_0x007c
            L_0x006b:
                int r6 = r3 + 1
                int r8 = r7 >>> 8
                r8 = r8 & 255(0xff, float:3.57E-43)
                byte r8 = (byte) r8
                r0[r3] = r8
                int r3 = r6 + 1
                r7 = r7 & 255(0xff, float:3.57E-43)
                byte r7 = (byte) r7
                r0[r6] = r7
                goto L_0x0009
            L_0x007c:
                return r6
            L_0x007d:
                int r10 = r0.length
                if (r3 == r10) goto L_0x0090
                if (r4 != r1) goto L_0x0083
                return r6
            L_0x0083:
                int r10 = r0.length
                int r11 = r3 - r4
                int r10 = r10 - r11
                java.lang.System.arraycopy(r0, r4, r0, r10, r11)
                int r10 = r0.length
                int r10 = r10 - r3
                int r10 = r10 + r4
                java.util.Arrays.fill(r0, r4, r10, r2)
            L_0x0090:
                java.net.InetAddress r10 = java.net.InetAddress.getByAddress(r0)     // Catch: UnknownHostException -> 0x0095
                return r10
            L_0x0095:
                java.lang.AssertionError r10 = new java.lang.AssertionError
                r10.<init>()
                throw r10
            */
            throw new UnsupportedOperationException("Method not decompiled: p054c.HttpUrl.C0893a.m20977f(java.lang.String, int, int):java.net.InetAddress");
        }

        /* renamed from: a */
        private static boolean m20994a(String str, int i, int i2, byte[] bArr, int i3) {
            int i4 = i3;
            while (i < i2) {
                if (i4 == bArr.length) {
                    return false;
                }
                if (i4 != i3) {
                    if (str.charAt(i) != '.') {
                        return false;
                    }
                    i++;
                }
                int i5 = i;
                int i6 = 0;
                while (i5 < i2) {
                    char charAt = str.charAt(i5);
                    if (charAt < '0' || charAt > '9') {
                        break;
                    } else if ((i6 == 0 && i != i5) || (i6 = ((i6 * 10) + charAt) - 48) > 255) {
                        return false;
                    } else {
                        i5++;
                    }
                }
                if (i5 - i == 0) {
                    return false;
                }
                i4++;
                bArr[i4] = (byte) i6;
                i = i5;
            }
            return i4 == i3 + 4;
        }

        /* renamed from: a */
        private static String m20991a(byte[] bArr) {
            int i = 0;
            int i2 = 0;
            int i3 = -1;
            int i4 = 0;
            while (i2 < bArr.length) {
                int i5 = i2;
                while (i5 < 16 && bArr[i5] == 0 && bArr[i5 + 1] == 0) {
                    i5 += 2;
                }
                int i6 = i5 - i2;
                if (i6 > i4 && i6 >= 4) {
                    i3 = i2;
                    i4 = i6;
                }
                i2 = i5 + 2;
            }
            Buffer cVar = new Buffer();
            while (i < bArr.length) {
                if (i == i3) {
                    cVar.mo237k(58);
                    i += i4;
                    if (i == 16) {
                        cVar.mo237k(58);
                    }
                } else {
                    if (i > 0) {
                        cVar.mo237k(58);
                    }
                    cVar.mo236n(((bArr[i] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) << 8) | (bArr[i + 1] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD));
                    i += 2;
                }
            }
            return cVar.m282p();
        }

        /* renamed from: g */
        private static int m20975g(String str, int i, int i2) {
            try {
                int parseInt = Integer.parseInt(HttpUrl.m21026a(str, i, i2, "", false, false, false, true));
                if (parseInt <= 0 || parseInt > 65535) {
                    return -1;
                }
                return parseInt;
            } catch (NumberFormatException unused) {
                return -1;
            }
        }
    }

    /* renamed from: a */
    static String m21023a(String str, boolean z) {
        return m21025a(str, 0, str.length(), z);
    }

    /* renamed from: a */
    private List<String> m21020a(List<String> list, boolean z) {
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            String str = list.get(i);
            arrayList.add(str != null ? m21023a(str, z) : null);
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* renamed from: a */
    static String m21025a(String str, int i, int i2, boolean z) {
        for (int i3 = i; i3 < i2; i3++) {
            char charAt = str.charAt(i3);
            if (charAt == '%' || (charAt == '+' && z)) {
                Buffer cVar = new Buffer();
                cVar.m304a(str, i, i3);
                m21029a(cVar, str, i3, i2, z);
                return cVar.m282p();
            }
        }
        return str.substring(i, i2);
    }

    /* renamed from: a */
    static void m21029a(Buffer cVar, String str, int i, int i2, boolean z) {
        int i3;
        while (i < i2) {
            int codePointAt = str.codePointAt(i);
            if (codePointAt != 37 || (i3 = i + 2) >= i2) {
                if (codePointAt == 43 && z) {
                    cVar.mo237k(32);
                    i += Character.charCount(codePointAt);
                }
                cVar.m310a(codePointAt);
                i += Character.charCount(codePointAt);
            } else {
                int a = m21031a(str.charAt(i + 1));
                int a2 = m21031a(str.charAt(i3));
                if (!(a == -1 || a2 == -1)) {
                    cVar.mo237k((a << 4) + a2);
                    i = i3;
                    i += Character.charCount(codePointAt);
                }
                cVar.m310a(codePointAt);
                i += Character.charCount(codePointAt);
            }
        }
    }

    /* renamed from: a */
    static boolean m21027a(String str, int i, int i2) {
        int i3 = i + 2;
        return i3 < i2 && str.charAt(i) == '%' && m21031a(str.charAt(i + 1)) != -1 && m21031a(str.charAt(i3)) != -1;
    }

    /* renamed from: a */
    static String m21026a(String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4) {
        int i3 = i;
        while (i3 < i2) {
            int codePointAt = str.codePointAt(i3);
            if (codePointAt >= 32 && codePointAt != 127 && (codePointAt < 128 || !z4)) {
                if (str2.indexOf(codePointAt) == -1 && ((codePointAt != 37 || (z && (!z2 || m21027a(str, i3, i2)))) && (codePointAt != 43 || !z3))) {
                    i3 += Character.charCount(codePointAt);
                }
            }
            Buffer cVar = new Buffer();
            cVar.m304a(str, i, i3);
            m21030a(cVar, str, i3, i2, str2, z, z2, z3, z4);
            return cVar.m282p();
        }
        return str.substring(i, i2);
    }

    /* renamed from: a */
    static void m21030a(Buffer cVar, String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4) {
        Buffer cVar2 = null;
        while (i < i2) {
            int codePointAt = str.codePointAt(i);
            if (!z || !(codePointAt == 9 || codePointAt == 10 || codePointAt == 12 || codePointAt == 13)) {
                if (codePointAt == 43 && z3) {
                    cVar.mo243b(z ? Marker.ANY_NON_NULL_MARKER : "%2B");
                } else if (codePointAt < 32 || codePointAt == 127 || ((codePointAt >= 128 && z4) || str2.indexOf(codePointAt) != -1 || (codePointAt == 37 && (!z || (z2 && !m21027a(str, i, i2)))))) {
                    if (cVar2 == null) {
                        cVar2 = new Buffer();
                    }
                    cVar2.m310a(codePointAt);
                    while (!cVar2.mo221d()) {
                        int g = cVar2.mo217g() & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD;
                        cVar.mo237k(37);
                        cVar.mo237k((int) f5067d[(g >> 4) & 15]);
                        cVar.mo237k((int) f5067d[g & 15]);
                    }
                } else {
                    cVar.m310a(codePointAt);
                }
            }
            i += Character.charCount(codePointAt);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m21024a(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4) {
        return m21026a(str, 0, str.length(), str2, z, z2, z3, z4);
    }
}
