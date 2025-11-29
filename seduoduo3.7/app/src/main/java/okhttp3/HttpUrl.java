package okhttp3;

import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import okhttp3.internal.Util;
import okio.Buffer;

/* loaded from: classes3.dex */
public final class HttpUrl {

    /* renamed from: a */
    public static final char[] f41511a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: b */
    public final String f41512b;

    /* renamed from: c */
    public final String f41513c;

    /* renamed from: d */
    public final String f41514d;

    /* renamed from: e */
    public final String f41515e;

    /* renamed from: f */
    public final int f41516f;

    /* renamed from: g */
    public final List<String> f41517g;

    /* renamed from: h */
    public final List<String> f41518h;

    /* renamed from: i */
    public final String f41519i;

    /* renamed from: j */
    public final String f41520j;

    /* loaded from: classes3.dex */
    public static final class Builder {

        /* renamed from: a */
        public String f41521a;

        /* renamed from: d */
        public String f41524d;

        /* renamed from: g */
        public List<String> f41527g;

        /* renamed from: h */
        public String f41528h;

        /* renamed from: b */
        public String f41522b = "";

        /* renamed from: c */
        public String f41523c = "";

        /* renamed from: e */
        public int f41525e = -1;

        /* renamed from: f */
        public final List<String> f41526f = new ArrayList();

        public Builder() {
            this.f41526f.add("");
        }

        /* renamed from: a */
        public Builder m3254a(int i) {
            if (i <= 0 || i > 65535) {
                throw new IllegalArgumentException("unexpected port: " + i);
            }
            this.f41525e = i;
            return this;
        }

        /* renamed from: b */
        public Builder m3247b(String str) {
            if (str != null) {
                String a = m3252a(str, 0, str.length());
                if (a != null) {
                    this.f41524d = a;
                    return this;
                }
                throw new IllegalArgumentException("unexpected host: " + str);
            }
            throw new NullPointerException("host == null");
        }

        /* renamed from: c */
        public final boolean m3243c(String str) {
            return str.equals(".") || str.equalsIgnoreCase("%2e");
        }

        /* renamed from: d */
        public Builder m3241d() {
            int size = this.f41526f.size();
            for (int i = 0; i < size; i++) {
                this.f41526f.set(i, HttpUrl.m3282a(this.f41526f.get(i), "[]", true, true, false, true));
            }
            List<String> list = this.f41527g;
            if (list != null) {
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    String str = this.f41527g.get(i2);
                    if (str != null) {
                        this.f41527g.set(i2, HttpUrl.m3282a(str, "\\^`{|}", true, true, true, true));
                    }
                }
            }
            String str2 = this.f41528h;
            if (str2 != null) {
                this.f41528h = HttpUrl.m3282a(str2, " \"#<>\\^`{|}", true, true, false, false);
            }
            return this;
        }

        /* renamed from: e */
        public Builder m3238e(String str) {
            if (str != null) {
                this.f41523c = HttpUrl.m3282a(str, " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
                return this;
            }
            throw new NullPointerException("password == null");
        }

        /* renamed from: f */
        public Builder m3236f(String str) {
            if (str != null) {
                if (str.equalsIgnoreCase("http")) {
                    this.f41521a = "http";
                } else if (str.equalsIgnoreCase("https")) {
                    this.f41521a = "https";
                } else {
                    throw new IllegalArgumentException("unexpected scheme: " + str);
                }
                return this;
            }
            throw new NullPointerException("scheme == null");
        }

        /* renamed from: g */
        public Builder m3234g(String str) {
            if (str != null) {
                this.f41522b = HttpUrl.m3282a(str, " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
                return this;
            }
            throw new NullPointerException("username == null");
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            String str = this.f41521a;
            if (str != null) {
                sb.append(str);
                sb.append("://");
            } else {
                sb.append("//");
            }
            if (!this.f41522b.isEmpty() || !this.f41523c.isEmpty()) {
                sb.append(this.f41522b);
                if (!this.f41523c.isEmpty()) {
                    sb.append(':');
                    sb.append(this.f41523c);
                }
                sb.append('@');
            }
            String str2 = this.f41524d;
            if (str2 != null) {
                if (str2.indexOf(58) != -1) {
                    sb.append('[');
                    sb.append(this.f41524d);
                    sb.append(']');
                } else {
                    sb.append(this.f41524d);
                }
            }
            if (!(this.f41525e == -1 && this.f41521a == null)) {
                int b = m3248b();
                String str3 = this.f41521a;
                if (str3 == null || b != HttpUrl.m3286a(str3)) {
                    sb.append(':');
                    sb.append(b);
                }
            }
            HttpUrl.m3273b(sb, this.f41526f);
            if (this.f41527g != null) {
                sb.append('?');
                HttpUrl.m3279a(sb, this.f41527g);
            }
            if (this.f41528h != null) {
                sb.append('#');
                sb.append(this.f41528h);
            }
            return sb.toString();
        }

        /* renamed from: c */
        public final void m3244c() {
            List<String> list = this.f41526f;
            if (!list.remove(list.size() - 1).isEmpty() || this.f41526f.isEmpty()) {
                this.f41526f.add("");
                return;
            }
            List<String> list2 = this.f41526f;
            list2.set(list2.size() - 1, "");
        }

        /* renamed from: e */
        public static int m3237e(String str, int i, int i2) {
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

        /* renamed from: a */
        public Builder m3253a(String str) {
            this.f41527g = str != null ? HttpUrl.m3267e(HttpUrl.m3282a(str, " \"'<>#", true, false, true, true)) : null;
            return this;
        }

        /* renamed from: b */
        public int m3248b() {
            int i = this.f41525e;
            return i != -1 ? i : HttpUrl.m3286a(this.f41521a);
        }

        /* renamed from: c */
        public static int m3242c(String str, int i, int i2) {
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

        /* renamed from: a */
        public Builder m3250a(String str, String str2) {
            if (str != null) {
                if (this.f41527g == null) {
                    this.f41527g = new ArrayList();
                }
                this.f41527g.add(HttpUrl.m3282a(str, " \"'<>#&=", true, false, true, true));
                this.f41527g.add(str2 != null ? HttpUrl.m3282a(str2, " \"'<>#&=", true, false, true, true) : null);
                return this;
            }
            throw new NullPointerException("encodedName == null");
        }

        /* renamed from: b */
        public Builder m3245b(String str, String str2) {
            if (str != null) {
                if (this.f41527g == null) {
                    this.f41527g = new ArrayList();
                }
                this.f41527g.add(HttpUrl.m3282a(str, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, true));
                this.f41527g.add(str2 != null ? HttpUrl.m3282a(str2, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, true) : null);
                return this;
            }
            throw new NullPointerException("name == null");
        }

        /* renamed from: f */
        public static int m3235f(String str, int i, int i2) {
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

        /* renamed from: b */
        public static int m3246b(String str, int i, int i2) {
            int parseInt;
            try {
                parseInt = Integer.parseInt(HttpUrl.m3284a(str, i, i2, "", false, false, false, true, null));
            } catch (NumberFormatException unused) {
            }
            if (parseInt <= 0 || parseInt > 65535) {
                return -1;
            }
            return parseInt;
        }

        /* renamed from: a */
        public HttpUrl m3255a() {
            if (this.f41521a == null) {
                throw new IllegalStateException("scheme == null");
            } else if (this.f41524d != null) {
                return new HttpUrl(this);
            } else {
                throw new IllegalStateException("host == null");
            }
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
        /* renamed from: d */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void m3239d(java.lang.String r11, int r12, int r13) {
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
                java.util.List<java.lang.String> r0 = r10.f41526f
                int r1 = r0.size()
                int r1 = r1 - r3
                r0.set(r1, r2)
                goto L29
            L1e:
                java.util.List<java.lang.String> r0 = r10.f41526f
                r0.clear()
                java.util.List<java.lang.String> r0 = r10.f41526f
                r0.add(r2)
                goto L41
            L29:
                r6 = r12
                if (r6 >= r13) goto L44
                java.lang.String r12 = "/\\"
                int r12 = okhttp3.internal.Util.m3066a(r11, r6, r13, r12)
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
                r4.m3251a(r5, r6, r7, r8, r9)
                if (r0 == 0) goto L29
            L41:
                int r12 = r12 + 1
                goto L29
            L44:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.Builder.m3239d(java.lang.String, int, int):void");
        }

        /* renamed from: a */
        public Builder m3249a(HttpUrl httpUrl, String str) {
            int e;
            int a;
            int i;
            int b = Util.m3044b(str, 0, str.length());
            int c = Util.m3039c(str, b, str.length());
            if (m3237e(str, b, c) != -1) {
                if (str.regionMatches(true, b, "https:", 0, 6)) {
                    this.f41521a = "https";
                    b += 6;
                } else if (str.regionMatches(true, b, "http:", 0, 5)) {
                    this.f41521a = "http";
                    b += 5;
                } else {
                    throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but was '" + str.substring(0, e) + "'");
                }
            } else if (httpUrl != null) {
                this.f41521a = httpUrl.f41512b;
            } else {
                throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but no colon was found");
            }
            int f = m3235f(str, b, c);
            char c2 = '?';
            char c3 = '#';
            if (f >= 2 || httpUrl == null || !httpUrl.f41512b.equals(this.f41521a)) {
                int i2 = b + f;
                boolean z = false;
                boolean z2 = false;
                while (true) {
                    a = Util.m3066a(str, i2, c, "@/\\?#");
                    char charAt = a != c ? str.charAt(a) : (char) 65535;
                    if (charAt == 65535 || charAt == c3 || charAt == '/' || charAt == '\\' || charAt == c2) {
                        break;
                    }
                    if (charAt == '@') {
                        if (!z) {
                            int a2 = Util.m3067a(str, i2, a, ':');
                            i = a;
                            String a3 = HttpUrl.m3284a(str, i2, a2, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                            if (z2) {
                                a3 = this.f41522b + "%40" + a3;
                            }
                            this.f41522b = a3;
                            if (a2 != i) {
                                this.f41523c = HttpUrl.m3284a(str, a2 + 1, i, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                                z = true;
                            }
                            z2 = true;
                        } else {
                            i = a;
                            this.f41523c += "%40" + HttpUrl.m3284a(str, i2, i, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                        }
                        i2 = i + 1;
                    }
                    c2 = '?';
                    c3 = '#';
                }
                int c4 = m3242c(str, i2, a);
                int i3 = c4 + 1;
                if (i3 < a) {
                    this.f41524d = m3252a(str, i2, c4);
                    this.f41525e = m3246b(str, i3, a);
                    if (this.f41525e == -1) {
                        throw new IllegalArgumentException("Invalid URL port: \"" + str.substring(i3, a) + '\"');
                    }
                } else {
                    this.f41524d = m3252a(str, i2, c4);
                    this.f41525e = HttpUrl.m3286a(this.f41521a);
                }
                if (this.f41524d != null) {
                    b = a;
                } else {
                    throw new IllegalArgumentException("Invalid URL host: \"" + str.substring(i2, c4) + '\"');
                }
            } else {
                this.f41522b = httpUrl.m3266f();
                this.f41523c = httpUrl.m3275b();
                this.f41524d = httpUrl.f41515e;
                this.f41525e = httpUrl.f41516f;
                this.f41526f.clear();
                this.f41526f.addAll(httpUrl.m3270d());
                if (b == c || str.charAt(b) == '#') {
                    m3253a(httpUrl.m3268e());
                }
            }
            int a4 = Util.m3066a(str, b, c, "?#");
            m3239d(str, b, a4);
            if (a4 < c && str.charAt(a4) == '?') {
                int a5 = Util.m3067a(str, a4, c, '#');
                this.f41527g = HttpUrl.m3267e(HttpUrl.m3284a(str, a4 + 1, a5, " \"'<>#", true, false, true, true, null));
                a4 = a5;
            }
            if (a4 < c && str.charAt(a4) == '#') {
                this.f41528h = HttpUrl.m3284a(str, 1 + a4, c, "", true, false, false, false, null);
            }
            return this;
        }

        /* renamed from: d */
        public final boolean m3240d(String str) {
            return str.equals("..") || str.equalsIgnoreCase("%2e.") || str.equalsIgnoreCase(".%2e") || str.equalsIgnoreCase("%2e%2e");
        }

        /* renamed from: a */
        public final void m3251a(String str, int i, int i2, boolean z, boolean z2) {
            String a = HttpUrl.m3284a(str, i, i2, " \"<>^`{}|/\\?#", z2, false, false, true, null);
            if (!m3243c(a)) {
                if (m3240d(a)) {
                    m3244c();
                    return;
                }
                List<String> list = this.f41526f;
                if (list.get(list.size() - 1).isEmpty()) {
                    List<String> list2 = this.f41526f;
                    list2.set(list2.size() - 1, a);
                } else {
                    this.f41526f.add(a);
                }
                if (z) {
                    this.f41526f.add("");
                }
            }
        }

        /* renamed from: a */
        public static String m3252a(String str, int i, int i2) {
            return Util.m3069a(HttpUrl.m3283a(str, i, i2, false));
        }
    }

    public HttpUrl(Builder builder) {
        this.f41512b = builder.f41521a;
        this.f41513c = m3280a(builder.f41522b, false);
        this.f41514d = m3280a(builder.f41523c, false);
        this.f41515e = builder.f41524d;
        this.f41516f = builder.m3248b();
        this.f41517g = m3278a(builder.f41526f, false);
        List<String> list = builder.f41527g;
        String str = null;
        this.f41518h = list != null ? m3278a(list, true) : null;
        String str2 = builder.f41528h;
        this.f41519i = str2 != null ? m3280a(str2, false) : str;
        this.f41520j = builder.toString();
    }

    /* renamed from: a */
    public static int m3286a(String str) {
        if (str.equals("http")) {
            return 80;
        }
        return str.equals("https") ? 443 : -1;
    }

    /* renamed from: b */
    public String m3275b() {
        if (this.f41514d.isEmpty()) {
            return "";
        }
        int indexOf = this.f41520j.indexOf(64);
        return this.f41520j.substring(this.f41520j.indexOf(58, this.f41512b.length() + 3) + 1, indexOf);
    }

    /* renamed from: c */
    public String m3272c() {
        int indexOf = this.f41520j.indexOf(47, this.f41512b.length() + 3);
        String str = this.f41520j;
        return this.f41520j.substring(indexOf, Util.m3066a(str, indexOf, str.length(), "?#"));
    }

    /* renamed from: d */
    public List<String> m3270d() {
        int indexOf = this.f41520j.indexOf(47, this.f41512b.length() + 3);
        String str = this.f41520j;
        int a = Util.m3066a(str, indexOf, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (indexOf < a) {
            int i = indexOf + 1;
            int a2 = Util.m3067a(this.f41520j, i, a, '/');
            arrayList.add(this.f41520j.substring(i, a2));
            indexOf = a2;
        }
        return arrayList;
    }

    /* renamed from: e */
    public String m3268e() {
        if (this.f41518h == null) {
            return null;
        }
        int indexOf = this.f41520j.indexOf(63) + 1;
        String str = this.f41520j;
        return this.f41520j.substring(indexOf, Util.m3067a(str, indexOf, str.length(), '#'));
    }

    public boolean equals(Object obj) {
        return (obj instanceof HttpUrl) && ((HttpUrl) obj).f41520j.equals(this.f41520j);
    }

    /* renamed from: f */
    public String m3266f() {
        if (this.f41513c.isEmpty()) {
            return "";
        }
        int length = this.f41512b.length() + 3;
        String str = this.f41520j;
        return this.f41520j.substring(length, Util.m3066a(str, length, str.length(), ":@"));
    }

    /* renamed from: g */
    public String m3264g() {
        return this.f41515e;
    }

    /* renamed from: h */
    public boolean m3263h() {
        return this.f41512b.equals("https");
    }

    public int hashCode() {
        return this.f41520j.hashCode();
    }

    /* renamed from: i */
    public Builder m3262i() {
        Builder builder = new Builder();
        builder.f41521a = this.f41512b;
        builder.f41522b = m3266f();
        builder.f41523c = m3275b();
        builder.f41524d = this.f41515e;
        builder.f41525e = this.f41516f != m3286a(this.f41512b) ? this.f41516f : -1;
        builder.f41526f.clear();
        builder.f41526f.addAll(m3270d());
        builder.m3253a(m3268e());
        builder.f41528h = m3287a();
        return builder;
    }

    /* renamed from: j */
    public List<String> m3261j() {
        return this.f41517g;
    }

    /* renamed from: k */
    public int m3260k() {
        return this.f41516f;
    }

    /* renamed from: l */
    public String m3259l() {
        if (this.f41518h == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        m3279a(sb, this.f41518h);
        return sb.toString();
    }

    /* renamed from: m */
    public String m3258m() {
        return m3271c("/...").m3234g("").m3238e("").m3255a().toString();
    }

    /* renamed from: n */
    public String m3257n() {
        return this.f41512b;
    }

    /* renamed from: o */
    public URI m3256o() {
        String builder = m3262i().m3241d().toString();
        try {
            return new URI(builder);
        } catch (URISyntaxException e) {
            try {
                return URI.create(builder.replaceAll("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]", ""));
            } catch (Exception unused) {
                throw new RuntimeException(e);
            }
        }
    }

    public String toString() {
        return this.f41520j;
    }

    /* renamed from: a */
    public static void m3279a(StringBuilder sb, List<String> list) {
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

    /* renamed from: c */
    public Builder m3271c(String str) {
        try {
            return new Builder().m3249a(this, str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static void m3273b(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            sb.append('/');
            sb.append(list.get(i));
        }
    }

    /* renamed from: e */
    public static List<String> m3267e(String str) {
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

    /* renamed from: f */
    public HttpUrl m3265f(String str) {
        Builder c = m3271c(str);
        if (c != null) {
            return c.m3255a();
        }
        return null;
    }

    /* renamed from: d */
    public static HttpUrl m3269d(String str) {
        try {
            return m3274b(str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static HttpUrl m3274b(String str) {
        return new Builder().m3249a((HttpUrl) null, str).m3255a();
    }

    /* renamed from: a */
    public String m3287a() {
        if (this.f41519i == null) {
            return null;
        }
        return this.f41520j.substring(this.f41520j.indexOf(35) + 1);
    }

    /* renamed from: a */
    public static String m3280a(String str, boolean z) {
        return m3283a(str, 0, str.length(), z);
    }

    /* renamed from: a */
    public final List<String> m3278a(List<String> list, boolean z) {
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            String str = list.get(i);
            arrayList.add(str != null ? m3280a(str, z) : null);
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* renamed from: a */
    public static String m3283a(String str, int i, int i2, boolean z) {
        for (int i3 = i; i3 < i2; i3++) {
            char charAt = str.charAt(i3);
            if (charAt == '%' || (charAt == '+' && z)) {
                Buffer buffer = new Buffer();
                buffer.m2548a(str, i, i3);
                m3276a(buffer, str, i3, i2, z);
                return buffer.mo2458v();
            }
        }
        return str.substring(i, i2);
    }

    /* renamed from: a */
    public static void m3276a(Buffer buffer, String str, int i, int i2, boolean z) {
        int i3;
        while (i < i2) {
            int codePointAt = str.codePointAt(i);
            if (codePointAt != 37 || (i3 = i + 2) >= i2) {
                if (codePointAt == 43 && z) {
                    buffer.writeByte(32);
                    i += Character.charCount(codePointAt);
                }
                buffer.m2537d(codePointAt);
                i += Character.charCount(codePointAt);
            } else {
                int a = Util.m3073a(str.charAt(i + 1));
                int a2 = Util.m3073a(str.charAt(i3));
                if (!(a == -1 || a2 == -1)) {
                    buffer.writeByte((a << 4) + a2);
                    i = i3;
                    i += Character.charCount(codePointAt);
                }
                buffer.m2537d(codePointAt);
                i += Character.charCount(codePointAt);
            }
        }
    }

    /* renamed from: a */
    public static boolean m3285a(String str, int i, int i2) {
        int i3 = i + 2;
        return i3 < i2 && str.charAt(i) == '%' && Util.m3073a(str.charAt(i + 1)) != -1 && Util.m3073a(str.charAt(i3)) != -1;
    }

    /* renamed from: a */
    public static String m3284a(String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
        int i3 = i;
        while (i3 < i2) {
            int codePointAt = str.codePointAt(i3);
            if (codePointAt >= 32 && codePointAt != 127 && (codePointAt < 128 || !z4)) {
                if (str2.indexOf(codePointAt) == -1 && ((codePointAt != 37 || (z && (!z2 || m3285a(str, i3, i2)))) && (codePointAt != 43 || !z3))) {
                    i3 += Character.charCount(codePointAt);
                }
            }
            Buffer buffer = new Buffer();
            buffer.m2548a(str, i, i3);
            m3277a(buffer, str, i3, i2, str2, z, z2, z3, z4, charset);
            return buffer.mo2458v();
        }
        return str.substring(i, i2);
    }

    /* renamed from: a */
    public static void m3277a(Buffer buffer, String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
        Buffer buffer2 = null;
        while (i < i2) {
            int codePointAt = str.codePointAt(i);
            if (!z || !(codePointAt == 9 || codePointAt == 10 || codePointAt == 12 || codePointAt == 13)) {
                if (codePointAt == 43 && z3) {
                    buffer.mo2482b(z ? "+" : "%2B");
                } else if (codePointAt < 32 || codePointAt == 127 || ((codePointAt >= 128 && z4) || str2.indexOf(codePointAt) != -1 || (codePointAt == 37 && (!z || (z2 && !m3285a(str, i, i2)))))) {
                    if (buffer2 == null) {
                        buffer2 = new Buffer();
                    }
                    if (charset == null || charset.equals(StandardCharsets.UTF_8)) {
                        buffer2.m2537d(codePointAt);
                    } else {
                        buffer2.m2547a(str, i, Character.charCount(codePointAt) + i, charset);
                    }
                    while (!buffer2.mo2461s()) {
                        int readByte = buffer2.readByte() & 255;
                        buffer.writeByte(37);
                        buffer.writeByte((int) f41511a[(readByte >> 4) & 15]);
                        buffer.writeByte((int) f41511a[readByte & 15]);
                    }
                } else {
                    buffer.m2537d(codePointAt);
                }
            }
            i += Character.charCount(codePointAt);
        }
    }

    /* renamed from: a */
    public static String m3281a(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
        return m3284a(str, 0, str.length(), str2, z, z2, z3, z4, charset);
    }

    /* renamed from: a */
    public static String m3282a(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4) {
        return m3284a(str, 0, str.length(), str2, z, z2, z3, z4, null);
    }
}
