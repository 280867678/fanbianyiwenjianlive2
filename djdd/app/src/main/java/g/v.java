package g;

import com.duoduo.ui.widgets.KeyboardListenRelativeLayout;
import com.github.mjdev.libaums.e.e;
import e.a.a.d.c.b;
import g.k0.c;
import i.c.f;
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
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;

/* compiled from: HttpUrl.java */
/* loaded from: classes.dex */
public final class v {

    /* renamed from: j  reason: collision with root package name */
    private static final char[] f12389j = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: k  reason: collision with root package name */
    static final String f12390k = " \"':;<=>@[]^`{}|/\\?#";
    static final String l = " \"':;<=>@[]^`{}|/\\?#";
    static final String m = " \"<>^`{}|/\\?#";
    static final String n = "[]";
    static final String o = " \"'<>#";
    static final String p = " \"'<>#&=";
    static final String q = " !\"#$&'(),/:;<=>?@[]\\^`{|}~";
    static final String r = "\\^`{|}";
    static final String s = " \"':;<=>@[]^`{}|/\\?#&!$(),~";
    static final String t = "";
    static final String u = " \"#<>\\^`{|}";

    /* renamed from: a  reason: collision with root package name */
    final String f12391a;

    /* renamed from: b  reason: collision with root package name */
    private final String f12392b;

    /* renamed from: c  reason: collision with root package name */
    private final String f12393c;

    /* renamed from: d  reason: collision with root package name */
    final String f12394d;

    /* renamed from: e  reason: collision with root package name */
    final int f12395e;

    /* renamed from: f  reason: collision with root package name */
    private final List<String> f12396f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private final List<String> f12397g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private final String f12398h;

    /* renamed from: i  reason: collision with root package name */
    private final String f12399i;

    /* compiled from: HttpUrl.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: i  reason: collision with root package name */
        static final String f12400i = "Invalid URL host";
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        String f12401a;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        String f12404d;
        @Nullable

        /* renamed from: g  reason: collision with root package name */
        List<String> f12407g;
        @Nullable

        /* renamed from: h  reason: collision with root package name */
        String f12408h;

        /* renamed from: b  reason: collision with root package name */
        String f12402b = "";

        /* renamed from: c  reason: collision with root package name */
        String f12403c = "";

        /* renamed from: e  reason: collision with root package name */
        int f12405e = -1;

        /* renamed from: f  reason: collision with root package name */
        final List<String> f12406f = new ArrayList();

        public a() {
            this.f12406f.add("");
        }

        private boolean r(String str) {
            return str.equals(".") || str.equalsIgnoreCase("%2e");
        }

        private boolean s(String str) {
            return str.equals("..") || str.equalsIgnoreCase("%2e.") || str.equalsIgnoreCase(".%2e") || str.equalsIgnoreCase("%2e%2e");
        }

        private void t(String str) {
            for (int size = this.f12407g.size() - 2; size >= 0; size -= 2) {
                if (str.equals(this.f12407g.get(size))) {
                    this.f12407g.remove(size + 1);
                    this.f12407g.remove(size);
                    if (this.f12407g.isEmpty()) {
                        this.f12407g = null;
                        return;
                    }
                }
            }
        }

        public a a(int i2) {
            if (i2 <= 0 || i2 > 65535) {
                throw new IllegalArgumentException("unexpected port: " + i2);
            }
            this.f12405e = i2;
            return this;
        }

        int b() {
            int i2 = this.f12405e;
            return i2 != -1 ? i2 : v.e(this.f12401a);
        }

        public a c(String str) {
            if (str != null) {
                a(str, 0, str.length(), false, false);
                return this;
            }
            throw new NullPointerException("pathSegment == null");
        }

        public a d(String str) {
            if (str != null) {
                return a(str, false);
            }
            throw new NullPointerException("pathSegments == null");
        }

        public a e(@Nullable String str) {
            this.f12408h = str != null ? v.a(str, "", true, false, false, false) : null;
            return this;
        }

        public a f(String str) {
            if (str != null) {
                this.f12403c = v.a(str, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true);
                return this;
            }
            throw new NullPointerException("encodedPassword == null");
        }

        public a g(String str) {
            if (str == null) {
                throw new NullPointerException("encodedPath == null");
            } else if (str.startsWith(e.separator)) {
                d(str, 0, str.length());
                return this;
            } else {
                throw new IllegalArgumentException("unexpected encodedPath: " + str);
            }
        }

        public a h(@Nullable String str) {
            this.f12407g = str != null ? v.h(v.a(str, v.o, true, false, true, true)) : null;
            return this;
        }

        public a i(String str) {
            if (str != null) {
                this.f12402b = v.a(str, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true);
                return this;
            }
            throw new NullPointerException("encodedUsername == null");
        }

        public a j(@Nullable String str) {
            this.f12408h = str != null ? v.a(str, "", false, false, false, false) : null;
            return this;
        }

        public a k(String str) {
            if (str != null) {
                String a2 = a(str, 0, str.length());
                if (a2 != null) {
                    this.f12404d = a2;
                    return this;
                }
                throw new IllegalArgumentException("unexpected host: " + str);
            }
            throw new NullPointerException("host == null");
        }

        public a l(String str) {
            if (str != null) {
                this.f12403c = v.a(str, " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
                return this;
            }
            throw new NullPointerException("password == null");
        }

        public a m(@Nullable String str) {
            this.f12407g = str != null ? v.h(v.a(str, v.o, false, false, true, true)) : null;
            return this;
        }

        public a n(String str) {
            if (str == null) {
                throw new NullPointerException("encodedName == null");
            } else if (this.f12407g == null) {
                return this;
            } else {
                t(v.a(str, v.p, true, false, true, true));
                return this;
            }
        }

        public a o(String str) {
            if (str == null) {
                throw new NullPointerException("name == null");
            } else if (this.f12407g == null) {
                return this;
            } else {
                t(v.a(str, v.q, false, false, true, true));
                return this;
            }
        }

        public a p(String str) {
            if (str != null) {
                if (str.equalsIgnoreCase(b.SCHEME_HTTP_TAG)) {
                    this.f12401a = b.SCHEME_HTTP_TAG;
                } else if (str.equalsIgnoreCase(b.SCHEME_HTTPS_TAG)) {
                    this.f12401a = b.SCHEME_HTTPS_TAG;
                } else {
                    throw new IllegalArgumentException("unexpected scheme: " + str);
                }
                return this;
            }
            throw new NullPointerException("scheme == null");
        }

        public a q(String str) {
            if (str != null) {
                this.f12402b = v.a(str, " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
                return this;
            }
            throw new NullPointerException("username == null");
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            String str = this.f12401a;
            if (str != null) {
                sb.append(str);
                sb.append("://");
            } else {
                sb.append("//");
            }
            if (!this.f12402b.isEmpty() || !this.f12403c.isEmpty()) {
                sb.append(this.f12402b);
                if (!this.f12403c.isEmpty()) {
                    sb.append(':');
                    sb.append(this.f12403c);
                }
                sb.append('@');
            }
            String str2 = this.f12404d;
            if (str2 != null) {
                if (str2.indexOf(58) != -1) {
                    sb.append('[');
                    sb.append(this.f12404d);
                    sb.append(']');
                } else {
                    sb.append(this.f12404d);
                }
            }
            if (!(this.f12405e == -1 && this.f12401a == null)) {
                int b2 = b();
                String str3 = this.f12401a;
                if (str3 == null || b2 != v.e(str3)) {
                    sb.append(':');
                    sb.append(b2);
                }
            }
            v.b(sb, this.f12406f);
            if (this.f12407g != null) {
                sb.append('?');
                v.a(sb, this.f12407g);
            }
            if (this.f12408h != null) {
                sb.append('#');
                sb.append(this.f12408h);
            }
            return sb.toString();
        }

        public a b(String str) {
            if (str != null) {
                return a(str, true);
            }
            throw new NullPointerException("encodedPathSegments == null");
        }

        private static int e(String str, int i2, int i3) {
            if (i3 - i2 < 2) {
                return -1;
            }
            char charAt = str.charAt(i2);
            if ((charAt >= 'a' && charAt <= 'z') || (charAt >= 'A' && charAt <= 'Z')) {
                while (true) {
                    i2++;
                    if (i2 >= i3) {
                        break;
                    }
                    char charAt2 = str.charAt(i2);
                    if (charAt2 < 'a' || charAt2 > 'z') {
                        if (charAt2 < 'A' || charAt2 > 'Z') {
                            if (charAt2 < '0' || charAt2 > '9') {
                                if (!(charAt2 == '+' || charAt2 == '-' || charAt2 == '.')) {
                                    if (charAt2 == ':') {
                                        return i2;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return -1;
        }

        private static int f(String str, int i2, int i3) {
            int i4 = 0;
            while (i2 < i3) {
                char charAt = str.charAt(i2);
                if (charAt != '\\' && charAt != '/') {
                    break;
                }
                i4++;
                i2++;
            }
            return i4;
        }

        public a a(String str) {
            if (str != null) {
                a(str, 0, str.length(), false, true);
                return this;
            }
            throw new NullPointerException("encodedPathSegment == null");
        }

        public a c(String str, @Nullable String str2) {
            n(str);
            a(str, str2);
            return this;
        }

        public a d(String str, @Nullable String str2) {
            o(str);
            b(str, str2);
            return this;
        }

        public a b(int i2, String str) {
            if (str != null) {
                String a2 = v.a(str, 0, str.length(), v.m, false, false, false, true, null);
                if (r(a2) || s(a2)) {
                    throw new IllegalArgumentException("unexpected path segment: " + str);
                }
                this.f12406f.set(i2, a2);
                return this;
            }
            throw new NullPointerException("pathSegment == null");
        }

        private a a(String str, boolean z) {
            int i2 = 0;
            do {
                int a2 = c.a(str, i2, str.length(), "/\\");
                a(str, i2, a2, a2 < str.length(), z);
                i2 = a2 + 1;
            } while (i2 <= str.length());
            return this;
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0041 -> B:10:0x0029). Please submit an issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private void d(java.lang.String r11, int r12, int r13) {
            /*
                r10 = this;
                if (r12 != r13) goto L_0x0003
                return
            L_0x0003:
                char r0 = r11.charAt(r12)
                r1 = 47
                java.lang.String r2 = ""
                r3 = 1
                if (r0 == r1) goto L_0x001e
                r1 = 92
                if (r0 != r1) goto L_0x0013
                goto L_0x001e
            L_0x0013:
                java.util.List<java.lang.String> r0 = r10.f12406f
                int r1 = r0.size()
                int r1 = r1 - r3
                r0.set(r1, r2)
                goto L_0x0029
            L_0x001e:
                java.util.List<java.lang.String> r0 = r10.f12406f
                r0.clear()
                java.util.List<java.lang.String> r0 = r10.f12406f
                r0.add(r2)
                goto L_0x0041
            L_0x0029:
                r6 = r12
                if (r6 >= r13) goto L_0x0044
                java.lang.String r12 = "/\\"
                int r12 = g.k0.c.a(r11, r6, r13, r12)
                if (r12 >= r13) goto L_0x0036
                r0 = 1
                goto L_0x0037
            L_0x0036:
                r0 = 0
            L_0x0037:
                r9 = 1
                r4 = r10
                r5 = r11
                r7 = r12
                r8 = r0
                r4.a(r5, r6, r7, r8, r9)
                if (r0 == 0) goto L_0x0029
            L_0x0041:
                int r12 = r12 + 1
                goto L_0x0029
            L_0x0044:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: g.v.a.d(java.lang.String, int, int):void");
        }

        a c() {
            int size = this.f12406f.size();
            for (int i2 = 0; i2 < size; i2++) {
                this.f12406f.set(i2, v.a(this.f12406f.get(i2), v.n, true, true, false, true));
            }
            List<String> list = this.f12407g;
            if (list != null) {
                int size2 = list.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    String str = this.f12407g.get(i3);
                    if (str != null) {
                        this.f12407g.set(i3, v.a(str, v.r, true, true, true, true));
                    }
                }
            }
            String str2 = this.f12408h;
            if (str2 != null) {
                this.f12408h = v.a(str2, v.u, true, true, false, false);
            }
            return this;
        }

        public a a(int i2, String str) {
            if (str != null) {
                String a2 = v.a(str, 0, str.length(), v.m, true, false, false, true, null);
                this.f12406f.set(i2, a2);
                if (!r(a2) && !s(a2)) {
                    return this;
                }
                throw new IllegalArgumentException("unexpected path segment: " + str);
            }
            throw new NullPointerException("encodedPathSegment == null");
        }

        public a b(int i2) {
            this.f12406f.remove(i2);
            if (this.f12406f.isEmpty()) {
                this.f12406f.add("");
            }
            return this;
        }

        private void d() {
            List<String> list = this.f12406f;
            if (!list.remove(list.size() - 1).isEmpty() || this.f12406f.isEmpty()) {
                this.f12406f.add("");
                return;
            }
            List<String> list2 = this.f12406f;
            list2.set(list2.size() - 1, "");
        }

        public a b(String str, @Nullable String str2) {
            if (str != null) {
                if (this.f12407g == null) {
                    this.f12407g = new ArrayList();
                }
                this.f12407g.add(v.a(str, v.q, false, false, true, true));
                this.f12407g.add(str2 != null ? v.a(str2, v.q, false, false, true, true) : null);
                return this;
            }
            throw new NullPointerException("name == null");
        }

        public a a(String str, @Nullable String str2) {
            if (str != null) {
                if (this.f12407g == null) {
                    this.f12407g = new ArrayList();
                }
                this.f12407g.add(v.a(str, v.p, true, false, true, true));
                this.f12407g.add(str2 != null ? v.a(str2, v.p, true, false, true, true) : null);
                return this;
            }
            throw new NullPointerException("encodedName == null");
        }

        private static int c(String str, int i2, int i3) {
            while (i2 < i3) {
                char charAt = str.charAt(i2);
                if (charAt == ':') {
                    return i2;
                }
                if (charAt == '[') {
                    do {
                        i2++;
                        if (i2 < i3) {
                        }
                    } while (str.charAt(i2) != ']');
                }
                i2++;
            }
            return i3;
        }

        private static int b(String str, int i2, int i3) {
            int parseInt;
            try {
                parseInt = Integer.parseInt(v.a(str, i2, i3, "", false, false, false, true, null));
            } catch (NumberFormatException unused) {
            }
            if (parseInt <= 0 || parseInt > 65535) {
                return -1;
            }
            return parseInt;
        }

        public v a() {
            if (this.f12401a == null) {
                throw new IllegalStateException("scheme == null");
            } else if (this.f12404d != null) {
                return new v(this);
            } else {
                throw new IllegalStateException("host == null");
            }
        }

        a a(@Nullable v vVar, String str) {
            int e2;
            int a2;
            int i2;
            int b2 = c.b(str, 0, str.length());
            int c2 = c.c(str, b2, str.length());
            if (e(str, b2, c2) != -1) {
                if (str.regionMatches(true, b2, "https:", 0, 6)) {
                    this.f12401a = b.SCHEME_HTTPS_TAG;
                    b2 += 6;
                } else if (str.regionMatches(true, b2, "http:", 0, 5)) {
                    this.f12401a = b.SCHEME_HTTP_TAG;
                    b2 += 5;
                } else {
                    throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but was '" + str.substring(0, e2) + "'");
                }
            } else if (vVar != null) {
                this.f12401a = vVar.f12391a;
            } else {
                throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but no colon was found");
            }
            int f2 = f(str, b2, c2);
            char c3 = '?';
            char c4 = '#';
            if (f2 >= 2 || vVar == null || !vVar.f12391a.equals(this.f12401a)) {
                int i3 = b2 + f2;
                boolean z = false;
                boolean z2 = false;
                while (true) {
                    a2 = c.a(str, i3, c2, "@/\\?#");
                    char charAt = a2 != c2 ? str.charAt(a2) : (char) 65535;
                    if (charAt == 65535 || charAt == c4 || charAt == '/' || charAt == '\\' || charAt == c3) {
                        break;
                    }
                    if (charAt == '@') {
                        if (!z) {
                            int a3 = c.a(str, i3, a2, ':');
                            i2 = a2;
                            String a4 = v.a(str, i3, a3, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                            if (z2) {
                                a4 = this.f12402b + "%40" + a4;
                            }
                            this.f12402b = a4;
                            if (a3 != i2) {
                                this.f12403c = v.a(str, a3 + 1, i2, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                                z = true;
                            }
                            z2 = true;
                        } else {
                            i2 = a2;
                            this.f12403c += "%40" + v.a(str, i3, i2, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                        }
                        i3 = i2 + 1;
                    }
                    c3 = '?';
                    c4 = '#';
                }
                int c5 = c(str, i3, a2);
                int i4 = c5 + 1;
                if (i4 < a2) {
                    this.f12404d = a(str, i3, c5);
                    this.f12405e = b(str, i4, a2);
                    if (this.f12405e == -1) {
                        throw new IllegalArgumentException("Invalid URL port: \"" + str.substring(i4, a2) + '\"');
                    }
                } else {
                    this.f12404d = a(str, i3, c5);
                    this.f12405e = v.e(this.f12401a);
                }
                if (this.f12404d != null) {
                    b2 = a2;
                } else {
                    throw new IllegalArgumentException("Invalid URL host: \"" + str.substring(i3, c5) + '\"');
                }
            } else {
                this.f12402b = vVar.f();
                this.f12403c = vVar.b();
                this.f12404d = vVar.f12394d;
                this.f12405e = vVar.f12395e;
                this.f12406f.clear();
                this.f12406f.addAll(vVar.d());
                if (b2 == c2 || str.charAt(b2) == '#') {
                    h(vVar.e());
                }
            }
            int a5 = c.a(str, b2, c2, "?#");
            d(str, b2, a5);
            if (a5 < c2 && str.charAt(a5) == '?') {
                int a6 = c.a(str, a5, c2, '#');
                this.f12407g = v.h(v.a(str, a5 + 1, a6, v.o, true, false, true, true, null));
                a5 = a6;
            }
            if (a5 < c2 && str.charAt(a5) == '#') {
                this.f12408h = v.a(str, 1 + a5, c2, "", true, false, false, false, null);
            }
            return this;
        }

        private void a(String str, int i2, int i3, boolean z, boolean z2) {
            String a2 = v.a(str, i2, i3, v.m, z2, false, false, true, null);
            if (!r(a2)) {
                if (s(a2)) {
                    d();
                    return;
                }
                List<String> list = this.f12406f;
                if (list.get(list.size() - 1).isEmpty()) {
                    List<String> list2 = this.f12406f;
                    list2.set(list2.size() - 1, a2);
                } else {
                    this.f12406f.add(a2);
                }
                if (z) {
                    this.f12406f.add("");
                }
            }
        }

        private static String a(String str, int i2, int i3) {
            return c.a(v.a(str, i2, i3, false));
        }
    }

    v(a aVar) {
        this.f12391a = aVar.f12401a;
        this.f12392b = a(aVar.f12402b, false);
        this.f12393c = a(aVar.f12403c, false);
        this.f12394d = aVar.f12404d;
        this.f12395e = aVar.b();
        this.f12396f = a(aVar.f12406f, false);
        List<String> list = aVar.f12407g;
        String str = null;
        this.f12397g = list != null ? a(list, true) : null;
        String str2 = aVar.f12408h;
        this.f12398h = str2 != null ? a(str2, false) : str;
        this.f12399i = aVar.toString();
    }

    static void a(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i2 = 0; i2 < size; i2 += 2) {
            String str = list.get(i2);
            String str2 = list.get(i2 + 1);
            if (i2 > 0) {
                sb.append('&');
            }
            sb.append(str);
            if (str2 != null) {
                sb.append('=');
                sb.append(str2);
            }
        }
    }

    public static int e(String str) {
        if (str.equals(b.SCHEME_HTTP_TAG)) {
            return 80;
        }
        return str.equals(b.SCHEME_HTTPS_TAG) ? 443 : -1;
    }

    public String b() {
        if (this.f12393c.isEmpty()) {
            return "";
        }
        int indexOf = this.f12399i.indexOf(64);
        return this.f12399i.substring(this.f12399i.indexOf(58, this.f12391a.length() + 3) + 1, indexOf);
    }

    public String c() {
        int indexOf = this.f12399i.indexOf(47, this.f12391a.length() + 3);
        String str = this.f12399i;
        return this.f12399i.substring(indexOf, c.a(str, indexOf, str.length(), "?#"));
    }

    public List<String> d() {
        int indexOf = this.f12399i.indexOf(47, this.f12391a.length() + 3);
        String str = this.f12399i;
        int a2 = c.a(str, indexOf, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (indexOf < a2) {
            int i2 = indexOf + 1;
            int a3 = c.a(this.f12399i, i2, a2, '/');
            arrayList.add(this.f12399i.substring(i2, a3));
            indexOf = a3;
        }
        return arrayList;
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof v) && ((v) obj).f12399i.equals(this.f12399i);
    }

    public String f() {
        if (this.f12392b.isEmpty()) {
            return "";
        }
        int length = this.f12391a.length() + 3;
        String str = this.f12399i;
        return this.f12399i.substring(length, c.a(str, length, str.length(), ":@"));
    }

    @Nullable
    public String g() {
        return this.f12398h;
    }

    public String h() {
        return this.f12394d;
    }

    public int hashCode() {
        return this.f12399i.hashCode();
    }

    public boolean i() {
        return this.f12391a.equals(b.SCHEME_HTTPS_TAG);
    }

    public a j() {
        a aVar = new a();
        aVar.f12401a = this.f12391a;
        aVar.f12402b = f();
        aVar.f12403c = b();
        aVar.f12404d = this.f12394d;
        aVar.f12405e = this.f12395e != e(this.f12391a) ? this.f12395e : -1;
        aVar.f12406f.clear();
        aVar.f12406f.addAll(d());
        aVar.h(e());
        aVar.f12408h = a();
        return aVar;
    }

    public String k() {
        return this.f12393c;
    }

    public List<String> l() {
        return this.f12396f;
    }

    public int m() {
        return this.f12396f.size();
    }

    public int n() {
        return this.f12395e;
    }

    @Nullable
    public String o() {
        if (this.f12397g == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        a(sb, this.f12397g);
        return sb.toString();
    }

    public Set<String> p() {
        if (this.f12397g == null) {
            return Collections.emptySet();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = this.f12397g.size();
        for (int i2 = 0; i2 < size; i2 += 2) {
            linkedHashSet.add(this.f12397g.get(i2));
        }
        return Collections.unmodifiableSet(linkedHashSet);
    }

    public int q() {
        List<String> list = this.f12397g;
        if (list != null) {
            return list.size() / 2;
        }
        return 0;
    }

    public String r() {
        return a("/...").q("").l("").a().toString();
    }

    public String s() {
        return this.f12391a;
    }

    @Nullable
    public String t() {
        if (c.d(this.f12394d)) {
            return null;
        }
        return PublicSuffixDatabase.a().a(this.f12394d);
    }

    public String toString() {
        return this.f12399i;
    }

    public URI u() {
        String aVar = j().c().toString();
        try {
            return new URI(aVar);
        } catch (URISyntaxException e2) {
            try {
                return URI.create(aVar.replaceAll("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]", ""));
            } catch (Exception unused) {
                throw new RuntimeException(e2);
            }
        }
    }

    public URL v() {
        try {
            return new URL(this.f12399i);
        } catch (MalformedURLException e2) {
            throw new RuntimeException(e2);
        }
    }

    public String w() {
        return this.f12392b;
    }

    @Nullable
    public static v g(String str) {
        try {
            return f(str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    static List<String> h(String str) {
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (i2 <= str.length()) {
            int indexOf = str.indexOf(38, i2);
            if (indexOf == -1) {
                indexOf = str.length();
            }
            int indexOf2 = str.indexOf(61, i2);
            if (indexOf2 == -1 || indexOf2 > indexOf) {
                arrayList.add(str.substring(i2, indexOf));
                arrayList.add(null);
            } else {
                arrayList.add(str.substring(i2, indexOf2));
                arrayList.add(str.substring(indexOf2 + 1, indexOf));
            }
            i2 = indexOf + 1;
        }
        return arrayList;
    }

    @Nullable
    public String e() {
        if (this.f12397g == null) {
            return null;
        }
        int indexOf = this.f12399i.indexOf(63) + 1;
        String str = this.f12399i;
        return this.f12399i.substring(indexOf, c.a(str, indexOf, str.length(), '#'));
    }

    public List<String> c(String str) {
        if (this.f12397g == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        int size = this.f12397g.size();
        for (int i2 = 0; i2 < size; i2 += 2) {
            if (str.equals(this.f12397g.get(i2))) {
                arrayList.add(this.f12397g.get(i2 + 1));
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    static void b(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            sb.append('/');
            sb.append(list.get(i2));
        }
    }

    public static v f(String str) {
        return new a().a((v) null, str).a();
    }

    @Nullable
    public v d(String str) {
        a a2 = a(str);
        if (a2 != null) {
            return a2.a();
        }
        return null;
    }

    public String a(int i2) {
        List<String> list = this.f12397g;
        if (list != null) {
            return list.get(i2 * 2);
        }
        throw new IndexOutOfBoundsException();
    }

    @Nullable
    public String b(String str) {
        List<String> list = this.f12397g;
        if (list == null) {
            return null;
        }
        int size = list.size();
        for (int i2 = 0; i2 < size; i2 += 2) {
            if (str.equals(this.f12397g.get(i2))) {
                return this.f12397g.get(i2 + 1);
            }
        }
        return null;
    }

    @Nullable
    public String a() {
        if (this.f12398h == null) {
            return null;
        }
        return this.f12399i.substring(this.f12399i.indexOf(35) + 1);
    }

    public String b(int i2) {
        List<String> list = this.f12397g;
        if (list != null) {
            return list.get((i2 * 2) + 1);
        }
        throw new IndexOutOfBoundsException();
    }

    @Nullable
    public a a(String str) {
        try {
            return new a().a(this, str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    @Nullable
    public static v a(URL url) {
        return g(url.toString());
    }

    @Nullable
    public static v a(URI uri) {
        return g(uri.toString());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String a(String str, boolean z) {
        return a(str, 0, str.length(), z);
    }

    private List<String> a(List<String> list, boolean z) {
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            String str = list.get(i2);
            arrayList.add(str != null ? a(str, z) : null);
        }
        return Collections.unmodifiableList(arrayList);
    }

    static String a(String str, int i2, int i3, boolean z) {
        for (int i4 = i2; i4 < i3; i4++) {
            char charAt = str.charAt(i4);
            if (charAt == '%' || (charAt == '+' && z)) {
                h.c cVar = new h.c();
                cVar.a(str, i2, i4);
                a(cVar, str, i4, i3, z);
                return cVar.m();
            }
        }
        return str.substring(i2, i3);
    }

    static void a(h.c cVar, String str, int i2, int i3, boolean z) {
        int i4;
        while (i2 < i3) {
            int codePointAt = str.codePointAt(i2);
            if (codePointAt != 37 || (i4 = i2 + 2) >= i3) {
                if (codePointAt == 43 && z) {
                    cVar.writeByte(32);
                    i2 += Character.charCount(codePointAt);
                }
                cVar.a(codePointAt);
                i2 += Character.charCount(codePointAt);
            } else {
                int a2 = c.a(str.charAt(i2 + 1));
                int a3 = c.a(str.charAt(i4));
                if (!(a2 == -1 || a3 == -1)) {
                    cVar.writeByte((a2 << 4) + a3);
                    i2 = i4;
                    i2 += Character.charCount(codePointAt);
                }
                cVar.a(codePointAt);
                i2 += Character.charCount(codePointAt);
            }
        }
    }

    static boolean a(String str, int i2, int i3) {
        int i4 = i2 + 2;
        return i4 < i3 && str.charAt(i2) == '%' && c.a(str.charAt(i2 + 1)) != -1 && c.a(str.charAt(i4)) != -1;
    }

    static String a(String str, int i2, int i3, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
        int i4 = i2;
        while (i4 < i3) {
            int codePointAt = str.codePointAt(i4);
            if (codePointAt >= 32 && codePointAt != 127 && (codePointAt < 128 || !z4)) {
                if (str2.indexOf(codePointAt) == -1 && ((codePointAt != 37 || (z && (!z2 || a(str, i4, i3)))) && (codePointAt != 43 || !z3))) {
                    i4 += Character.charCount(codePointAt);
                }
            }
            h.c cVar = new h.c();
            cVar.a(str, i2, i4);
            a(cVar, str, i4, i3, str2, z, z2, z3, z4, charset);
            return cVar.m();
        }
        return str.substring(i2, i3);
    }

    static void a(h.c cVar, String str, int i2, int i3, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
        h.c cVar2 = null;
        while (i2 < i3) {
            int codePointAt = str.codePointAt(i2);
            if (!z || !(codePointAt == 9 || codePointAt == 10 || codePointAt == 12 || codePointAt == 13)) {
                if (codePointAt == 43 && z3) {
                    cVar.a(z ? f.ANY_NON_NULL_MARKER : "%2B");
                } else if (codePointAt < 32 || codePointAt == 127 || ((codePointAt >= 128 && z4) || str2.indexOf(codePointAt) != -1 || (codePointAt == 37 && (!z || (z2 && !a(str, i2, i3)))))) {
                    if (cVar2 == null) {
                        cVar2 = new h.c();
                    }
                    if (charset == null || charset.equals(c.UTF_8)) {
                        cVar2.a(codePointAt);
                    } else {
                        cVar2.a(str, i2, Character.charCount(codePointAt) + i2, charset);
                    }
                    while (!cVar2.f()) {
                        int readByte = cVar2.readByte() & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT;
                        cVar.writeByte(37);
                        cVar.writeByte((int) f12389j[(readByte >> 4) & 15]);
                        cVar.writeByte((int) f12389j[readByte & 15]);
                    }
                } else {
                    cVar.a(codePointAt);
                }
            }
            i2 += Character.charCount(codePointAt);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String a(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
        return a(str, 0, str.length(), str2, z, z2, z3, z4, charset);
    }

    static String a(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4) {
        return a(str, 0, str.length(), str2, z, z2, z3, z4, null);
    }
}
