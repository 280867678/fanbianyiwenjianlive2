package tencent.p332jt;

import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;
import tencent.p363kt.C3002e;
import tencent.p704vt.C5969f;

/* renamed from: tencent.jt.w */
/* loaded from: classes.dex */
public final class HttpUrl {

    /* renamed from: j */
    public static final char[] f12289j = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: a */
    public final String f12290a;

    /* renamed from: b */
    public final String f12291b;

    /* renamed from: c */
    public final String f12292c;

    /* renamed from: d */
    public final String f12293d;

    /* renamed from: e */
    public final int f12294e;

    /* renamed from: f */
    public final List<String> f12295f;
    @Nullable

    /* renamed from: g */
    public final List<String> f12296g;
    @Nullable

    /* renamed from: h */
    public final String f12297h;

    /* renamed from: i */
    public final String f12298i;

    /* compiled from: HttpUrl.java */
    /* renamed from: tencent.jt.w$a */
    /* loaded from: classes.dex */
    public static final class C2807a {
        @Nullable

        /* renamed from: a */
        public String f12299a;
        @Nullable

        /* renamed from: d */
        public String f12302d;

        /* renamed from: f */
        public final List<String> f12304f;
        @Nullable

        /* renamed from: g */
        public List<String> f12305g;
        @Nullable

        /* renamed from: h */
        public String f12306h;

        /* renamed from: b */
        public String f12300b = "";

        /* renamed from: c */
        public String f12301c = "";

        /* renamed from: e */
        public int f12303e = -1;

        public C2807a() {
            ArrayList arrayList = new ArrayList();
            this.f12304f = arrayList;
            arrayList.add("");
        }

        /* renamed from: a */
        public HttpUrl m7573a() {
            if (this.f12299a == null) {
                throw new IllegalStateException("scheme == null");
            } else if (this.f12302d != null) {
                return new HttpUrl(this);
            } else {
                throw new IllegalStateException("host == null");
            }
        }

        /* renamed from: b */
        public C2807a m7572b(@Nullable String str) {
            this.f12305g = str != null ? HttpUrl.m7576r(HttpUrl.m7592b(str, " \"'<>#", true, false, true, true)) : null;
            return this;
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:109:0x0211
            	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:92)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
            */
        /* renamed from: c */
        public tencent.p332jt.HttpUrl.C2807a m7571c(@javax.annotation.Nullable tencent.p332jt.HttpUrl r23, java.lang.String r24) {
            /*
                Method dump skipped, instructions count: 961
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: tencent.p332jt.HttpUrl.C2807a.m7571c(tencent.jt.w, java.lang.String):tencent.jt.w$a");
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            String str = this.f12299a;
            if (str != null) {
                sb.append(str);
                sb.append("://");
            } else {
                sb.append("//");
            }
            if (!this.f12300b.isEmpty() || !this.f12301c.isEmpty()) {
                sb.append(this.f12300b);
                if (!this.f12301c.isEmpty()) {
                    sb.append(':');
                    sb.append(this.f12301c);
                }
                sb.append('@');
            }
            String str2 = this.f12302d;
            if (str2 != null) {
                if (str2.indexOf(58) != -1) {
                    sb.append('[');
                    sb.append(this.f12302d);
                    sb.append(']');
                } else {
                    sb.append(this.f12302d);
                }
            }
            int i = this.f12303e;
            if (!(i == -1 && this.f12299a == null)) {
                if (i == -1) {
                    i = HttpUrl.m7590d(this.f12299a);
                }
                String str3 = this.f12299a;
                if (str3 == null || i != HttpUrl.m7590d(str3)) {
                    sb.append(':');
                    sb.append(i);
                }
            }
            List<String> list = this.f12304f;
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                sb.append('/');
                sb.append(list.get(i2));
            }
            if (this.f12305g != null) {
                sb.append('?');
                HttpUrl.m7582l(sb, this.f12305g);
            }
            if (this.f12306h != null) {
                sb.append('#');
                sb.append(this.f12306h);
            }
            return sb.toString();
        }
    }

    public HttpUrl(C2807a aVar) {
        this.f12290a = aVar.f12299a;
        this.f12291b = m7579o(aVar.f12300b, false);
        this.f12292c = m7579o(aVar.f12301c, false);
        this.f12293d = aVar.f12302d;
        int i = aVar.f12303e;
        this.f12294e = i == -1 ? m7590d(aVar.f12299a) : i;
        this.f12295f = m7578p(aVar.f12304f, false);
        List<String> list = aVar.f12305g;
        String str = null;
        this.f12296g = list != null ? m7578p(list, true) : null;
        String str2 = aVar.f12306h;
        this.f12297h = str2 != null ? m7580n(str2, 0, str2.length(), false) : str;
        this.f12298i = aVar.toString();
    }

    /* renamed from: a */
    public static String m7593a(String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, @Nullable Charset charset) {
        int i3 = i;
        while (i3 < i2) {
            int codePointAt = str.codePointAt(i3);
            int i4 = -1;
            if (codePointAt < 32 || codePointAt == 127 || ((codePointAt >= 128 && z4) || str2.indexOf(codePointAt) != -1 || ((codePointAt == 37 && (!z || (z2 && !m7577q(str, i3, i2)))) || (codePointAt == 43 && z3)))) {
                C5969f fVar = new C5969f();
                fVar.m2132F0(str, i, i3);
                C5969f fVar2 = null;
                while (i3 < i2) {
                    int codePointAt2 = str.codePointAt(i3);
                    if (!z || !(codePointAt2 == 9 || codePointAt2 == 10 || codePointAt2 == 12 || codePointAt2 == 13)) {
                        if (codePointAt2 == 43 && z3) {
                            fVar.m2133E0(z ? "+" : "%2B");
                        } else if (codePointAt2 < 32 || codePointAt2 == 127 || ((codePointAt2 >= 128 && z4) || str2.indexOf(codePointAt2) != i4 || (codePointAt2 == 37 && (!z || (z2 && !m7577q(str, i3, i2)))))) {
                            if (fVar2 == null) {
                                fVar2 = new C5969f();
                            }
                            if (charset == null || charset.equals(StandardCharsets.UTF_8)) {
                                fVar2.m2131G0(codePointAt2);
                            } else {
                                fVar2.m2134D0(str, i3, Character.charCount(codePointAt2) + i3, charset);
                            }
                            while (!fVar2.mo2084A()) {
                                int readByte = fVar2.readByte() & 255;
                                fVar.m2112y0(37);
                                char[] cArr = f12289j;
                                fVar.m2112y0(cArr[(readByte >> 4) & 15]);
                                fVar.m2112y0(cArr[readByte & 15]);
                            }
                        } else {
                            fVar.m2131G0(codePointAt2);
                        }
                    }
                    i3 += Character.charCount(codePointAt2);
                    i4 = -1;
                }
                return fVar.m2121q0();
            }
            i3 += Character.charCount(codePointAt);
        }
        return str.substring(i, i2);
    }

    /* renamed from: b */
    public static String m7592b(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4) {
        return m7593a(str, 0, str.length(), str2, z, z2, z3, z4, null);
    }

    /* renamed from: c */
    public static String m7591c(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, @Nullable Charset charset) {
        return m7593a(str, 0, str.length(), str2, z, z2, z3, z4, charset);
    }

    /* renamed from: d */
    public static int m7590d(String str) {
        if (str.equals("http")) {
            return 80;
        }
        return str.equals("https") ? 443 : -1;
    }

    /* renamed from: j */
    public static HttpUrl m7584j(String str) {
        C2807a aVar = new C2807a();
        aVar.m7571c(null, str);
        return aVar.m7573a();
    }

    /* renamed from: l */
    public static void m7582l(StringBuilder sb, List<String> list) {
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

    /* renamed from: n */
    public static String m7580n(String str, int i, int i2, boolean z) {
        int i3;
        int i4 = i;
        while (i4 < i2) {
            char charAt = str.charAt(i4);
            if (charAt == '%' || (charAt == '+' && z)) {
                C5969f fVar = new C5969f();
                fVar.m2132F0(str, i, i4);
                while (i4 < i2) {
                    int codePointAt = str.codePointAt(i4);
                    if (codePointAt != 37 || (i3 = i4 + 2) >= i2) {
                        if (codePointAt == 43 && z) {
                            fVar.m2112y0(32);
                            i4 += Character.charCount(codePointAt);
                        }
                        fVar.m2131G0(codePointAt);
                        i4 += Character.charCount(codePointAt);
                    } else {
                        int g = C3002e.m7301g(str.charAt(i4 + 1));
                        int g2 = C3002e.m7301g(str.charAt(i3));
                        if (!(g == -1 || g2 == -1)) {
                            fVar.m2112y0((g << 4) + g2);
                            i4 = i3;
                            i4 += Character.charCount(codePointAt);
                        }
                        fVar.m2131G0(codePointAt);
                        i4 += Character.charCount(codePointAt);
                    }
                }
                return fVar.m2121q0();
            }
            i4++;
        }
        return str.substring(i, i2);
    }

    /* renamed from: o */
    public static String m7579o(String str, boolean z) {
        return m7580n(str, 0, str.length(), z);
    }

    /* renamed from: q */
    public static boolean m7577q(String str, int i, int i2) {
        int i3 = i + 2;
        return i3 < i2 && str.charAt(i) == '%' && C3002e.m7301g(str.charAt(i + 1)) != -1 && C3002e.m7301g(str.charAt(i3)) != -1;
    }

    /* renamed from: r */
    public static List<String> m7576r(String str) {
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

    /* renamed from: e */
    public String m7589e() {
        if (this.f12292c.isEmpty()) {
            return "";
        }
        int indexOf = this.f12298i.indexOf(64);
        return this.f12298i.substring(this.f12298i.indexOf(58, this.f12290a.length() + 3) + 1, indexOf);
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof HttpUrl) && ((HttpUrl) obj).f12298i.equals(this.f12298i);
    }

    /* renamed from: f */
    public String m7588f() {
        int indexOf = this.f12298i.indexOf(47, this.f12290a.length() + 3);
        String str = this.f12298i;
        return this.f12298i.substring(indexOf, C3002e.m7298j(str, indexOf, str.length(), "?#"));
    }

    /* renamed from: g */
    public List<String> m7587g() {
        int indexOf = this.f12298i.indexOf(47, this.f12290a.length() + 3);
        String str = this.f12298i;
        int j = C3002e.m7298j(str, indexOf, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (indexOf < j) {
            int i = indexOf + 1;
            int i2 = C3002e.m7299i(this.f12298i, i, j, '/');
            arrayList.add(this.f12298i.substring(i, i2));
            indexOf = i2;
        }
        return arrayList;
    }

    @Nullable
    /* renamed from: h */
    public String m7586h() {
        if (this.f12296g == null) {
            return null;
        }
        int indexOf = this.f12298i.indexOf(63) + 1;
        String str = this.f12298i;
        return this.f12298i.substring(indexOf, C3002e.m7299i(str, indexOf, str.length(), '#'));
    }

    public int hashCode() {
        return this.f12298i.hashCode();
    }

    /* renamed from: i */
    public String m7585i() {
        if (this.f12291b.isEmpty()) {
            return "";
        }
        int length = this.f12290a.length() + 3;
        String str = this.f12298i;
        return this.f12298i.substring(length, C3002e.m7298j(str, length, str.length(), ":@"));
    }

    /* renamed from: k */
    public boolean m7583k() {
        return this.f12290a.equals("https");
    }

    @Nullable
    /* renamed from: m */
    public C2807a m7581m(String str) {
        try {
            C2807a aVar = new C2807a();
            aVar.m7571c(this, str);
            return aVar;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    /* renamed from: p */
    public final List<String> m7578p(List<String> list, boolean z) {
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            String str = list.get(i);
            arrayList.add(str != null ? m7580n(str, 0, str.length(), z) : null);
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* renamed from: s */
    public String m7575s() {
        C2807a m = m7581m("/...");
        Objects.requireNonNull(m);
        m.f12300b = m7592b("", " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
        m.f12301c = m7592b("", " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
        return m.m7573a().f12298i;
    }

    /* renamed from: t */
    public URI m7574t() {
        C2807a aVar = new C2807a();
        aVar.f12299a = this.f12290a;
        aVar.f12300b = m7585i();
        aVar.f12301c = m7589e();
        aVar.f12302d = this.f12293d;
        aVar.f12303e = this.f12294e != m7590d(this.f12290a) ? this.f12294e : -1;
        aVar.f12304f.clear();
        aVar.f12304f.addAll(m7587g());
        aVar.m7572b(m7586h());
        aVar.f12306h = this.f12297h == null ? null : this.f12298i.substring(this.f12298i.indexOf(35) + 1);
        int size = aVar.f12304f.size();
        for (int i = 0; i < size; i++) {
            aVar.f12304f.set(i, m7592b(aVar.f12304f.get(i), "[]", true, true, false, true));
        }
        List<String> list = aVar.f12305g;
        if (list != null) {
            int size2 = list.size();
            for (int i2 = 0; i2 < size2; i2++) {
                String str = aVar.f12305g.get(i2);
                if (str != null) {
                    aVar.f12305g.set(i2, m7592b(str, "\\^`{|}", true, true, true, true));
                }
            }
        }
        String str2 = aVar.f12306h;
        if (str2 != null) {
            aVar.f12306h = m7592b(str2, " \"#<>\\^`{|}", true, true, false, false);
        }
        String aVar2 = aVar.toString();
        try {
            return new URI(aVar2);
        } catch (URISyntaxException e) {
            try {
                return URI.create(aVar2.replaceAll("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]", ""));
            } catch (Exception unused) {
                throw new RuntimeException(e);
            }
        }
    }

    public String toString() {
        return this.f12298i;
    }
}
