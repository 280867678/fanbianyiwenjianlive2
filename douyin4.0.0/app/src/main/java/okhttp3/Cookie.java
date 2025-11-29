package okhttp3;

import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.lzy.okgo.cookie.SerializableCookie;
import com.lzy.okgo.model.HttpHeaders;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import okhttp3.internal.C7516c;
import okhttp3.internal.p349c.HttpDate;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;

/* renamed from: okhttp3.m */
/* loaded from: classes2.dex */
public final class Cookie {

    /* renamed from: a */
    private static final Pattern f37263a = Pattern.compile("(\\d{2,4})[^\\d]*");

    /* renamed from: b */
    private static final Pattern f37264b = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");

    /* renamed from: c */
    private static final Pattern f37265c = Pattern.compile("(\\d{1,2})[^\\d]*");

    /* renamed from: d */
    private static final Pattern f37266d = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    /* renamed from: e */
    private final String f37267e;

    /* renamed from: f */
    private final String f37268f;

    /* renamed from: g */
    private final long f37269g;

    /* renamed from: h */
    private final String f37270h;

    /* renamed from: i */
    private final String f37271i;

    /* renamed from: j */
    private final boolean f37272j;

    /* renamed from: k */
    private final boolean f37273k;

    /* renamed from: l */
    private final boolean f37274l;

    /* renamed from: m */
    private final boolean f37275m;

    private Cookie(String str, String str2, long j, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4) {
        this.f37267e = str;
        this.f37268f = str2;
        this.f37269g = j;
        this.f37270h = str3;
        this.f37271i = str4;
        this.f37272j = z;
        this.f37273k = z2;
        this.f37275m = z3;
        this.f37274l = z4;
    }

    Cookie(C7573a aVar) {
        if (aVar.f37276a == null) {
            throw new NullPointerException("builder.name == null");
        } else if (aVar.f37277b == null) {
            throw new NullPointerException("builder.value == null");
        } else if (aVar.f37279d != null) {
            this.f37267e = aVar.f37276a;
            this.f37268f = aVar.f37277b;
            this.f37269g = aVar.f37278c;
            this.f37270h = aVar.f37279d;
            this.f37271i = aVar.f37280e;
            this.f37272j = aVar.f37281f;
            this.f37273k = aVar.f37282g;
            this.f37274l = aVar.f37283h;
            this.f37275m = aVar.f37284i;
        } else {
            throw new NullPointerException("builder.domain == null");
        }
    }

    /* renamed from: a */
    public String m1157a() {
        return this.f37267e;
    }

    /* renamed from: b */
    public String m1147b() {
        return this.f37268f;
    }

    /* renamed from: c */
    public boolean m1144c() {
        return this.f37274l;
    }

    /* renamed from: d */
    public long m1143d() {
        return this.f37269g;
    }

    /* renamed from: e */
    public boolean m1142e() {
        return this.f37275m;
    }

    /* renamed from: f */
    public String m1141f() {
        return this.f37270h;
    }

    /* renamed from: g */
    public String m1140g() {
        return this.f37271i;
    }

    /* renamed from: h */
    public boolean m1139h() {
        return this.f37273k;
    }

    /* renamed from: i */
    public boolean m1138i() {
        return this.f37272j;
    }

    /* renamed from: a */
    public boolean m1151a(HttpUrl vVar) {
        boolean z;
        if (this.f37275m) {
            z = vVar.m1007i().equals(this.f37270h);
        } else {
            z = m1152a(vVar.m1007i(), this.f37270h);
        }
        if (z && m1145b(vVar, this.f37271i)) {
            return !this.f37272j || vVar.m1017d();
        }
        return false;
    }

    /* renamed from: a */
    private static boolean m1152a(String str, String str2) {
        if (str.equals(str2)) {
            return true;
        }
        return str.endsWith(str2) && str.charAt((str.length() - str2.length()) - 1) == '.' && !C7516c.m1611c(str);
    }

    /* renamed from: b */
    private static boolean m1145b(HttpUrl vVar, String str) {
        String l = vVar.m1004l();
        if (l.equals(str)) {
            return true;
        }
        if (l.startsWith(str)) {
            return str.endsWith("/") || l.charAt(str.length()) == '/';
        }
        return false;
    }

    @Nullable
    /* renamed from: a */
    public static Cookie m1150a(HttpUrl vVar, String str) {
        return m1156a(System.currentTimeMillis(), vVar, str);
    }

    @Nullable
    /* renamed from: a */
    static Cookie m1156a(long j, HttpUrl vVar, String str) {
        long j2;
        String str2;
        Cookie mVar;
        String str3;
        String str4;
        int length = str.length();
        char c = ';';
        int a = C7516c.m1636a(str, 0, length, ';');
        char c2 = '=';
        int a2 = C7516c.m1636a(str, 0, a, '=');
        if (a2 == a) {
            return null;
        }
        String c3 = C7516c.m1610c(str, 0, a2);
        if (c3.isEmpty() || C7516c.m1616b(c3) != -1) {
            return null;
        }
        String c4 = C7516c.m1610c(str, a2 + 1, a);
        if (C7516c.m1616b(c4) != -1) {
            return null;
        }
        int i = a + 1;
        String str5 = null;
        String str6 = null;
        long j3 = -1;
        long j4 = 253402300799999L;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = true;
        boolean z4 = false;
        while (i < length) {
            int a3 = C7516c.m1636a(str, i, length, c);
            int a4 = C7516c.m1636a(str, i, a3, c2);
            String c5 = C7516c.m1610c(str, i, a4);
            String c6 = a4 < a3 ? C7516c.m1610c(str, a4 + 1, a3) : "";
            if (c5.equalsIgnoreCase("expires")) {
                try {
                    j4 = m1154a(c6, 0, c6.length());
                    z4 = true;
                } catch (NumberFormatException | IllegalArgumentException unused) {
                }
            } else if (c5.equalsIgnoreCase("max-age")) {
                j3 = m1155a(c6);
                z4 = true;
            } else if (c5.equalsIgnoreCase(SerializableCookie.DOMAIN)) {
                str5 = m1146b(c6);
                z3 = false;
            } else if (c5.equalsIgnoreCase(FileDownloadModel.f27543e)) {
                str6 = c6;
            } else if (c5.equalsIgnoreCase("secure")) {
                z = true;
            } else if (c5.equalsIgnoreCase("httponly")) {
                z2 = true;
            }
            i = a3 + 1;
            c = ';';
            c2 = '=';
        }
        if (j3 == Long.MIN_VALUE) {
            j2 = Long.MIN_VALUE;
        } else if (j3 != -1) {
            long j5 = j + (j3 <= 9223372036854775L ? j3 * 1000 : Long.MAX_VALUE);
            j2 = (j5 < j || j5 > HttpDate.f36770a) ? 253402300799999L : j5;
        } else {
            j2 = j4;
        }
        String i2 = vVar.m1007i();
        if (str5 == null) {
            str2 = i2;
            mVar = null;
        } else if (!m1152a(i2, str5)) {
            return null;
        } else {
            mVar = null;
            str2 = str5;
        }
        if (i2.length() == str2.length()) {
            str3 = str6;
        } else if (PublicSuffixDatabase.m1192a().m1191a(str2) == null) {
            return mVar;
        } else {
            str3 = str6;
        }
        if (str3 == null || !str3.startsWith("/")) {
            String l = vVar.m1004l();
            int lastIndexOf = l.lastIndexOf(47);
            str4 = lastIndexOf != 0 ? l.substring(0, lastIndexOf) : "/";
        } else {
            str4 = str3;
        }
        return new Cookie(c3, c4, j2, str2, str4, z, z2, z3, z4);
    }

    /* renamed from: a */
    private static long m1154a(String str, int i, int i2) {
        int a = m1153a(str, i, i2, false);
        Matcher matcher = f37266d.matcher(str);
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        int i6 = -1;
        int i7 = -1;
        int i8 = -1;
        while (a < i2) {
            int a2 = m1153a(str, a + 1, i2, true);
            matcher.region(a, a2);
            if (i4 == -1 && matcher.usePattern(f37266d).matches()) {
                i4 = Integer.parseInt(matcher.group(1));
                i7 = Integer.parseInt(matcher.group(2));
                i8 = Integer.parseInt(matcher.group(3));
            } else if (i5 == -1 && matcher.usePattern(f37265c).matches()) {
                i5 = Integer.parseInt(matcher.group(1));
            } else if (i6 == -1 && matcher.usePattern(f37264b).matches()) {
                i6 = f37264b.pattern().indexOf(matcher.group(1).toLowerCase(Locale.US)) / 4;
            } else if (i3 == -1 && matcher.usePattern(f37263a).matches()) {
                i3 = Integer.parseInt(matcher.group(1));
            }
            a = m1153a(str, a2 + 1, i2, false);
        }
        if (i3 >= 70 && i3 <= 99) {
            i3 += 1900;
        }
        if (i3 >= 0 && i3 <= 69) {
            i3 += 2000;
        }
        if (i3 < 1601) {
            throw new IllegalArgumentException();
        } else if (i6 == -1) {
            throw new IllegalArgumentException();
        } else if (i5 < 1 || i5 > 31) {
            throw new IllegalArgumentException();
        } else if (i4 < 0 || i4 > 23) {
            throw new IllegalArgumentException();
        } else if (i7 < 0 || i7 > 59) {
            throw new IllegalArgumentException();
        } else if (i8 < 0 || i8 > 59) {
            throw new IllegalArgumentException();
        } else {
            GregorianCalendar gregorianCalendar = new GregorianCalendar(C7516c.f36751g);
            gregorianCalendar.setLenient(false);
            gregorianCalendar.set(1, i3);
            gregorianCalendar.set(2, i6 - 1);
            gregorianCalendar.set(5, i5);
            gregorianCalendar.set(11, i4);
            gregorianCalendar.set(12, i7);
            gregorianCalendar.set(13, i8);
            gregorianCalendar.set(14, 0);
            return gregorianCalendar.getTimeInMillis();
        }
    }

    /* renamed from: a */
    private static int m1153a(String str, int i, int i2, boolean z) {
        while (i < i2) {
            char charAt = str.charAt(i);
            if (((charAt < ' ' && charAt != '\t') || charAt >= 127 || (charAt >= '0' && charAt <= '9') || ((charAt >= 'a' && charAt <= 'z') || ((charAt >= 'A' && charAt <= 'Z') || charAt == ':'))) == (!z)) {
                return i;
            }
            i++;
        }
        return i2;
    }

    /* renamed from: a */
    private static long m1155a(String str) {
        try {
            long parseLong = Long.parseLong(str);
            if (parseLong <= 0) {
                return Long.MIN_VALUE;
            }
            return parseLong;
        } catch (NumberFormatException e) {
            if (str.matches("-?\\d+")) {
                return str.startsWith("-") ? Long.MIN_VALUE : Long.MAX_VALUE;
            }
            throw e;
        }
    }

    /* renamed from: b */
    private static String m1146b(String str) {
        if (!str.endsWith(".")) {
            if (str.startsWith(".")) {
                str = str.substring(1);
            }
            String a = C7516c.m1638a(str);
            if (a != null) {
                return a;
            }
            throw new IllegalArgumentException();
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: a */
    public static List<Cookie> m1149a(HttpUrl vVar, C7580u uVar) {
        List<String> c = uVar.m1054c(HttpHeaders.HEAD_KEY_SET_COOKIE);
        int size = c.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            Cookie a = m1150a(vVar, c.get(i));
            if (a != null) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(a);
            }
        }
        if (arrayList != null) {
            return Collections.unmodifiableList(arrayList);
        }
        return Collections.emptyList();
    }

    /* compiled from: Cookie.java */
    /* renamed from: okhttp3.m$a */
    /* loaded from: classes2.dex */
    public static final class C7573a {
        @Nullable

        /* renamed from: a */
        String f37276a;
        @Nullable

        /* renamed from: b */
        String f37277b;
        @Nullable

        /* renamed from: d */
        String f37279d;

        /* renamed from: f */
        boolean f37281f;

        /* renamed from: g */
        boolean f37282g;

        /* renamed from: h */
        boolean f37283h;

        /* renamed from: i */
        boolean f37284i;

        /* renamed from: c */
        long f37278c = HttpDate.f36770a;

        /* renamed from: e */
        String f37280e = "/";

        /* renamed from: a */
        public C7573a m1135a(String str) {
            if (str == null) {
                throw new NullPointerException("name == null");
            } else if (str.trim().equals(str)) {
                this.f37276a = str;
                return this;
            } else {
                throw new IllegalArgumentException("name is not trimmed");
            }
        }

        /* renamed from: b */
        public C7573a m1132b(String str) {
            if (str == null) {
                throw new NullPointerException("value == null");
            } else if (str.trim().equals(str)) {
                this.f37277b = str;
                return this;
            } else {
                throw new IllegalArgumentException("value is not trimmed");
            }
        }

        /* renamed from: a */
        public C7573a m1136a(long j) {
            if (j <= 0) {
                j = Long.MIN_VALUE;
            }
            if (j > HttpDate.f36770a) {
                j = 253402300799999L;
            }
            this.f37278c = j;
            this.f37283h = true;
            return this;
        }

        /* renamed from: c */
        public C7573a m1130c(String str) {
            return m1134a(str, false);
        }

        /* renamed from: d */
        public C7573a m1129d(String str) {
            return m1134a(str, true);
        }

        /* renamed from: a */
        private C7573a m1134a(String str, boolean z) {
            if (str != null) {
                String a = C7516c.m1638a(str);
                if (a != null) {
                    this.f37279d = a;
                    this.f37284i = z;
                    return this;
                }
                throw new IllegalArgumentException("unexpected domain: " + str);
            }
            throw new NullPointerException("domain == null");
        }

        /* renamed from: e */
        public C7573a m1128e(String str) {
            if (str.startsWith("/")) {
                this.f37280e = str;
                return this;
            }
            throw new IllegalArgumentException("path must start with '/'");
        }

        /* renamed from: a */
        public C7573a m1137a() {
            this.f37281f = true;
            return this;
        }

        /* renamed from: b */
        public C7573a m1133b() {
            this.f37282g = true;
            return this;
        }

        /* renamed from: c */
        public Cookie m1131c() {
            return new Cookie(this);
        }
    }

    public String toString() {
        return m1148a(false);
    }

    /* renamed from: a */
    String m1148a(boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f37267e);
        sb.append('=');
        sb.append(this.f37268f);
        if (this.f37274l) {
            if (this.f37269g == Long.MIN_VALUE) {
                sb.append("; max-age=0");
            } else {
                sb.append("; expires=");
                sb.append(HttpDate.m1604a(new Date(this.f37269g)));
            }
        }
        if (!this.f37275m) {
            sb.append("; domain=");
            if (z) {
                sb.append(".");
            }
            sb.append(this.f37270h);
        }
        sb.append("; path=");
        sb.append(this.f37271i);
        if (this.f37272j) {
            sb.append("; secure");
        }
        if (this.f37273k) {
            sb.append("; httponly");
        }
        return sb.toString();
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof Cookie)) {
            return false;
        }
        Cookie mVar = (Cookie) obj;
        return mVar.f37267e.equals(this.f37267e) && mVar.f37268f.equals(this.f37268f) && mVar.f37270h.equals(this.f37270h) && mVar.f37271i.equals(this.f37271i) && mVar.f37269g == this.f37269g && mVar.f37272j == this.f37272j && mVar.f37273k == this.f37273k && mVar.f37274l == this.f37274l && mVar.f37275m == this.f37275m;
    }

    public int hashCode() {
        long j = this.f37269g;
        return ((((((((((((((((527 + this.f37267e.hashCode()) * 31) + this.f37268f.hashCode()) * 31) + this.f37270h.hashCode()) * 31) + this.f37271i.hashCode()) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + (!this.f37272j ? 1 : 0)) * 31) + (!this.f37273k ? 1 : 0)) * 31) + (!this.f37274l ? 1 : 0)) * 31) + (!this.f37275m ? 1 : 0);
    }
}
