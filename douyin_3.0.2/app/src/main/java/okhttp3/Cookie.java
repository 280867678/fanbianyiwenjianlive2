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
import okhttp3.internal.C6448c;
import okhttp3.internal.p322c.HttpDate;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;

/* renamed from: okhttp3.m */
/* loaded from: classes2.dex */
public final class Cookie {

    /* renamed from: a */
    private static final Pattern f33745a = Pattern.compile("(\\d{2,4})[^\\d]*");

    /* renamed from: b */
    private static final Pattern f33746b = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");

    /* renamed from: c */
    private static final Pattern f33747c = Pattern.compile("(\\d{1,2})[^\\d]*");

    /* renamed from: d */
    private static final Pattern f33748d = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    /* renamed from: e */
    private final String f33749e;

    /* renamed from: f */
    private final String f33750f;

    /* renamed from: g */
    private final long f33751g;

    /* renamed from: h */
    private final String f33752h;

    /* renamed from: i */
    private final String f33753i;

    /* renamed from: j */
    private final boolean f33754j;

    /* renamed from: k */
    private final boolean f33755k;

    /* renamed from: l */
    private final boolean f33756l;

    /* renamed from: m */
    private final boolean f33757m;

    private Cookie(String str, String str2, long j, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4) {
        this.f33749e = str;
        this.f33750f = str2;
        this.f33751g = j;
        this.f33752h = str3;
        this.f33753i = str4;
        this.f33754j = z;
        this.f33755k = z2;
        this.f33757m = z3;
        this.f33756l = z4;
    }

    Cookie(C6505a aVar) {
        if (aVar.f33758a == null) {
            throw new NullPointerException("builder.name == null");
        } else if (aVar.f33759b == null) {
            throw new NullPointerException("builder.value == null");
        } else if (aVar.f33761d != null) {
            this.f33749e = aVar.f33758a;
            this.f33750f = aVar.f33759b;
            this.f33751g = aVar.f33760c;
            this.f33752h = aVar.f33761d;
            this.f33753i = aVar.f33762e;
            this.f33754j = aVar.f33763f;
            this.f33755k = aVar.f33764g;
            this.f33756l = aVar.f33765h;
            this.f33757m = aVar.f33766i;
        } else {
            throw new NullPointerException("builder.domain == null");
        }
    }

    /* renamed from: a */
    public String m1157a() {
        return this.f33749e;
    }

    /* renamed from: b */
    public String m1147b() {
        return this.f33750f;
    }

    /* renamed from: c */
    public boolean m1144c() {
        return this.f33756l;
    }

    /* renamed from: d */
    public long m1143d() {
        return this.f33751g;
    }

    /* renamed from: e */
    public boolean m1142e() {
        return this.f33757m;
    }

    /* renamed from: f */
    public String m1141f() {
        return this.f33752h;
    }

    /* renamed from: g */
    public String m1140g() {
        return this.f33753i;
    }

    /* renamed from: h */
    public boolean m1139h() {
        return this.f33755k;
    }

    /* renamed from: i */
    public boolean m1138i() {
        return this.f33754j;
    }

    /* renamed from: a */
    public boolean m1151a(HttpUrl vVar) {
        boolean z;
        if (this.f33757m) {
            z = vVar.m1007i().equals(this.f33752h);
        } else {
            z = m1152a(vVar.m1007i(), this.f33752h);
        }
        if (z && m1145b(vVar, this.f33753i)) {
            return !this.f33754j || vVar.m1017d();
        }
        return false;
    }

    /* renamed from: a */
    private static boolean m1152a(String str, String str2) {
        if (str.equals(str2)) {
            return true;
        }
        return str.endsWith(str2) && str.charAt((str.length() - str2.length()) - 1) == '.' && !C6448c.m1611c(str);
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
        int a = C6448c.m1636a(str, 0, length, ';');
        char c2 = '=';
        int a2 = C6448c.m1636a(str, 0, a, '=');
        if (a2 == a) {
            return null;
        }
        String c3 = C6448c.m1610c(str, 0, a2);
        if (c3.isEmpty() || C6448c.m1616b(c3) != -1) {
            return null;
        }
        String c4 = C6448c.m1610c(str, a2 + 1, a);
        if (C6448c.m1616b(c4) != -1) {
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
            int a3 = C6448c.m1636a(str, i, length, c);
            int a4 = C6448c.m1636a(str, i, a3, c2);
            String c5 = C6448c.m1610c(str, i, a4);
            String c6 = a4 < a3 ? C6448c.m1610c(str, a4 + 1, a3) : "";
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
            } else if (c5.equalsIgnoreCase(FileDownloadModel.f25359e)) {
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
            j2 = (j5 < j || j5 > HttpDate.f33252a) ? 253402300799999L : j5;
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
        Matcher matcher = f33748d.matcher(str);
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        int i6 = -1;
        int i7 = -1;
        int i8 = -1;
        while (a < i2) {
            int a2 = m1153a(str, a + 1, i2, true);
            matcher.region(a, a2);
            if (i4 == -1 && matcher.usePattern(f33748d).matches()) {
                i4 = Integer.parseInt(matcher.group(1));
                i7 = Integer.parseInt(matcher.group(2));
                i8 = Integer.parseInt(matcher.group(3));
            } else if (i5 == -1 && matcher.usePattern(f33747c).matches()) {
                i5 = Integer.parseInt(matcher.group(1));
            } else if (i6 == -1 && matcher.usePattern(f33746b).matches()) {
                i6 = f33746b.pattern().indexOf(matcher.group(1).toLowerCase(Locale.US)) / 4;
            } else if (i3 == -1 && matcher.usePattern(f33745a).matches()) {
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
            GregorianCalendar gregorianCalendar = new GregorianCalendar(C6448c.f33233g);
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
            String a = C6448c.m1638a(str);
            if (a != null) {
                return a;
            }
            throw new IllegalArgumentException();
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: a */
    public static List<Cookie> m1149a(HttpUrl vVar, C6512u uVar) {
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
    public static final class C6505a {
        @Nullable

        /* renamed from: a */
        String f33758a;
        @Nullable

        /* renamed from: b */
        String f33759b;
        @Nullable

        /* renamed from: d */
        String f33761d;

        /* renamed from: f */
        boolean f33763f;

        /* renamed from: g */
        boolean f33764g;

        /* renamed from: h */
        boolean f33765h;

        /* renamed from: i */
        boolean f33766i;

        /* renamed from: c */
        long f33760c = HttpDate.f33252a;

        /* renamed from: e */
        String f33762e = "/";

        /* renamed from: a */
        public C6505a m1135a(String str) {
            if (str == null) {
                throw new NullPointerException("name == null");
            } else if (str.trim().equals(str)) {
                this.f33758a = str;
                return this;
            } else {
                throw new IllegalArgumentException("name is not trimmed");
            }
        }

        /* renamed from: b */
        public C6505a m1132b(String str) {
            if (str == null) {
                throw new NullPointerException("value == null");
            } else if (str.trim().equals(str)) {
                this.f33759b = str;
                return this;
            } else {
                throw new IllegalArgumentException("value is not trimmed");
            }
        }

        /* renamed from: a */
        public C6505a m1136a(long j) {
            if (j <= 0) {
                j = Long.MIN_VALUE;
            }
            if (j > HttpDate.f33252a) {
                j = 253402300799999L;
            }
            this.f33760c = j;
            this.f33765h = true;
            return this;
        }

        /* renamed from: c */
        public C6505a m1130c(String str) {
            return m1134a(str, false);
        }

        /* renamed from: d */
        public C6505a m1129d(String str) {
            return m1134a(str, true);
        }

        /* renamed from: a */
        private C6505a m1134a(String str, boolean z) {
            if (str != null) {
                String a = C6448c.m1638a(str);
                if (a != null) {
                    this.f33761d = a;
                    this.f33766i = z;
                    return this;
                }
                throw new IllegalArgumentException("unexpected domain: " + str);
            }
            throw new NullPointerException("domain == null");
        }

        /* renamed from: e */
        public C6505a m1128e(String str) {
            if (str.startsWith("/")) {
                this.f33762e = str;
                return this;
            }
            throw new IllegalArgumentException("path must start with '/'");
        }

        /* renamed from: a */
        public C6505a m1137a() {
            this.f33763f = true;
            return this;
        }

        /* renamed from: b */
        public C6505a m1133b() {
            this.f33764g = true;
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
        sb.append(this.f33749e);
        sb.append('=');
        sb.append(this.f33750f);
        if (this.f33756l) {
            if (this.f33751g == Long.MIN_VALUE) {
                sb.append("; max-age=0");
            } else {
                sb.append("; expires=");
                sb.append(HttpDate.m1604a(new Date(this.f33751g)));
            }
        }
        if (!this.f33757m) {
            sb.append("; domain=");
            if (z) {
                sb.append(".");
            }
            sb.append(this.f33752h);
        }
        sb.append("; path=");
        sb.append(this.f33753i);
        if (this.f33754j) {
            sb.append("; secure");
        }
        if (this.f33755k) {
            sb.append("; httponly");
        }
        return sb.toString();
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof Cookie)) {
            return false;
        }
        Cookie mVar = (Cookie) obj;
        return mVar.f33749e.equals(this.f33749e) && mVar.f33750f.equals(this.f33750f) && mVar.f33752h.equals(this.f33752h) && mVar.f33753i.equals(this.f33753i) && mVar.f33751g == this.f33751g && mVar.f33754j == this.f33754j && mVar.f33755k == this.f33755k && mVar.f33756l == this.f33756l && mVar.f33757m == this.f33757m;
    }

    public int hashCode() {
        long j = this.f33751g;
        return ((((((((((((((((527 + this.f33749e.hashCode()) * 31) + this.f33750f.hashCode()) * 31) + this.f33752h.hashCode()) * 31) + this.f33753i.hashCode()) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + (!this.f33754j ? 1 : 0)) * 31) + (!this.f33755k ? 1 : 0)) * 31) + (!this.f33756l ? 1 : 0)) * 31) + (!this.f33757m ? 1 : 0);
    }
}
