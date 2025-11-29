package g;

import com.github.mjdev.libaums.e.e;
import g.k0.c;
import g.k0.i.d;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nullable;

/* compiled from: Cookie.java */
/* loaded from: classes.dex */
public final class m {

    /* renamed from: j  reason: collision with root package name */
    private static final Pattern f12348j = Pattern.compile("(\\d{2,4})[^\\d]*");

    /* renamed from: k  reason: collision with root package name */
    private static final Pattern f12349k = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");
    private static final Pattern l = Pattern.compile("(\\d{1,2})[^\\d]*");
    private static final Pattern m = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    /* renamed from: a  reason: collision with root package name */
    private final String f12350a;

    /* renamed from: b  reason: collision with root package name */
    private final String f12351b;

    /* renamed from: c  reason: collision with root package name */
    private final long f12352c;

    /* renamed from: d  reason: collision with root package name */
    private final String f12353d;

    /* renamed from: e  reason: collision with root package name */
    private final String f12354e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f12355f;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f12356g;

    /* renamed from: h  reason: collision with root package name */
    private final boolean f12357h;

    /* renamed from: i  reason: collision with root package name */
    private final boolean f12358i;

    /* compiled from: Cookie.java */
    /* loaded from: classes.dex */
    public static final class a {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        String f12359a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        String f12360b;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        String f12362d;

        /* renamed from: f  reason: collision with root package name */
        boolean f12364f;

        /* renamed from: g  reason: collision with root package name */
        boolean f12365g;

        /* renamed from: h  reason: collision with root package name */
        boolean f12366h;

        /* renamed from: i  reason: collision with root package name */
        boolean f12367i;

        /* renamed from: c  reason: collision with root package name */
        long f12361c = d.MAX_DATE;

        /* renamed from: e  reason: collision with root package name */
        String f12363e = e.separator;

        public a a(long j2) {
            if (j2 <= 0) {
                j2 = Long.MIN_VALUE;
            }
            if (j2 > d.MAX_DATE) {
                j2 = 253402300799999L;
            }
            this.f12361c = j2;
            this.f12366h = true;
            return this;
        }

        public a b(String str) {
            return a(str, true);
        }

        public a c(String str) {
            if (str == null) {
                throw new NullPointerException("name == null");
            } else if (str.trim().equals(str)) {
                this.f12359a = str;
                return this;
            } else {
                throw new IllegalArgumentException("name is not trimmed");
            }
        }

        public a d(String str) {
            if (str.startsWith(e.separator)) {
                this.f12363e = str;
                return this;
            }
            throw new IllegalArgumentException("path must start with '/'");
        }

        public a e(String str) {
            if (str == null) {
                throw new NullPointerException("value == null");
            } else if (str.trim().equals(str)) {
                this.f12360b = str;
                return this;
            } else {
                throw new IllegalArgumentException("value is not trimmed");
            }
        }

        public a b() {
            this.f12365g = true;
            return this;
        }

        public a a(String str) {
            return a(str, false);
        }

        private a a(String str, boolean z) {
            if (str != null) {
                String a2 = c.a(str);
                if (a2 != null) {
                    this.f12362d = a2;
                    this.f12367i = z;
                    return this;
                }
                throw new IllegalArgumentException("unexpected domain: " + str);
            }
            throw new NullPointerException("domain == null");
        }

        public a c() {
            this.f12364f = true;
            return this;
        }

        public m a() {
            return new m(this);
        }
    }

    private m(String str, String str2, long j2, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4) {
        this.f12350a = str;
        this.f12351b = str2;
        this.f12352c = j2;
        this.f12353d = str3;
        this.f12354e = str4;
        this.f12355f = z;
        this.f12356g = z2;
        this.f12358i = z3;
        this.f12357h = z4;
    }

    public String a() {
        return this.f12353d;
    }

    public long b() {
        return this.f12352c;
    }

    public boolean c() {
        return this.f12358i;
    }

    public boolean d() {
        return this.f12356g;
    }

    public String e() {
        return this.f12350a;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return mVar.f12350a.equals(this.f12350a) && mVar.f12351b.equals(this.f12351b) && mVar.f12353d.equals(this.f12353d) && mVar.f12354e.equals(this.f12354e) && mVar.f12352c == this.f12352c && mVar.f12355f == this.f12355f && mVar.f12356g == this.f12356g && mVar.f12357h == this.f12357h && mVar.f12358i == this.f12358i;
    }

    public String f() {
        return this.f12354e;
    }

    public boolean g() {
        return this.f12357h;
    }

    public boolean h() {
        return this.f12355f;
    }

    public int hashCode() {
        long j2 = this.f12352c;
        return ((((((((((((((((527 + this.f12350a.hashCode()) * 31) + this.f12351b.hashCode()) * 31) + this.f12353d.hashCode()) * 31) + this.f12354e.hashCode()) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (!this.f12355f ? 1 : 0)) * 31) + (!this.f12356g ? 1 : 0)) * 31) + (!this.f12357h ? 1 : 0)) * 31) + (!this.f12358i ? 1 : 0);
    }

    public String i() {
        return this.f12351b;
    }

    public String toString() {
        return a(false);
    }

    private static boolean b(v vVar, String str) {
        String c2 = vVar.c();
        if (c2.equals(str)) {
            return true;
        }
        if (c2.startsWith(str)) {
            return str.endsWith(e.separator) || c2.charAt(str.length()) == '/';
        }
        return false;
    }

    public boolean a(v vVar) {
        boolean z;
        if (this.f12358i) {
            z = vVar.h().equals(this.f12353d);
        } else {
            z = a(vVar.h(), this.f12353d);
        }
        if (z && b(vVar, this.f12354e)) {
            return !this.f12355f || vVar.i();
        }
        return false;
    }

    private static boolean a(String str, String str2) {
        if (str.equals(str2)) {
            return true;
        }
        return str.endsWith(str2) && str.charAt((str.length() - str2.length()) - 1) == '.' && !c.d(str);
    }

    private static long b(String str) {
        try {
            long parseLong = Long.parseLong(str);
            if (parseLong <= 0) {
                return Long.MIN_VALUE;
            }
            return parseLong;
        } catch (NumberFormatException e2) {
            if (str.matches("-?\\d+")) {
                return str.startsWith("-") ? Long.MIN_VALUE : Long.MAX_VALUE;
            }
            throw e2;
        }
    }

    m(a aVar) {
        String str = aVar.f12359a;
        if (str != null) {
            String str2 = aVar.f12360b;
            if (str2 != null) {
                String str3 = aVar.f12362d;
                if (str3 != null) {
                    this.f12350a = str;
                    this.f12351b = str2;
                    this.f12352c = aVar.f12361c;
                    this.f12353d = str3;
                    this.f12354e = aVar.f12363e;
                    this.f12355f = aVar.f12364f;
                    this.f12356g = aVar.f12365g;
                    this.f12357h = aVar.f12366h;
                    this.f12358i = aVar.f12367i;
                    return;
                }
                throw new NullPointerException("builder.domain == null");
            }
            throw new NullPointerException("builder.value == null");
        }
        throw new NullPointerException("builder.name == null");
    }

    @Nullable
    public static m a(v vVar, String str) {
        return a(System.currentTimeMillis(), vVar, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0131  */
    @javax.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static g.m a(long r24, g.v r26, java.lang.String r27) {
        /*
            Method dump skipped, instructions count: 328
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g.m.a(long, g.v, java.lang.String):g.m");
    }

    private static long a(String str, int i2, int i3) {
        int a2 = a(str, i2, i3, false);
        Matcher matcher = m.matcher(str);
        int i4 = -1;
        int i5 = -1;
        int i6 = -1;
        int i7 = -1;
        int i8 = -1;
        int i9 = -1;
        while (a2 < i3) {
            int a3 = a(str, a2 + 1, i3, true);
            matcher.region(a2, a3);
            if (i5 == -1 && matcher.usePattern(m).matches()) {
                i5 = Integer.parseInt(matcher.group(1));
                i8 = Integer.parseInt(matcher.group(2));
                i9 = Integer.parseInt(matcher.group(3));
            } else if (i6 == -1 && matcher.usePattern(l).matches()) {
                i6 = Integer.parseInt(matcher.group(1));
            } else if (i7 == -1 && matcher.usePattern(f12349k).matches()) {
                i7 = f12349k.pattern().indexOf(matcher.group(1).toLowerCase(Locale.US)) / 4;
            } else if (i4 == -1 && matcher.usePattern(f12348j).matches()) {
                i4 = Integer.parseInt(matcher.group(1));
            }
            a2 = a(str, a3 + 1, i3, false);
        }
        if (i4 >= 70 && i4 <= 99) {
            i4 += 1900;
        }
        if (i4 >= 0 && i4 <= 69) {
            i4 += 2000;
        }
        if (i4 < 1601) {
            throw new IllegalArgumentException();
        } else if (i7 == -1) {
            throw new IllegalArgumentException();
        } else if (i6 < 1 || i6 > 31) {
            throw new IllegalArgumentException();
        } else if (i5 < 0 || i5 > 23) {
            throw new IllegalArgumentException();
        } else if (i8 < 0 || i8 > 59) {
            throw new IllegalArgumentException();
        } else if (i9 < 0 || i9 > 59) {
            throw new IllegalArgumentException();
        } else {
            GregorianCalendar gregorianCalendar = new GregorianCalendar(c.UTC);
            gregorianCalendar.setLenient(false);
            gregorianCalendar.set(1, i4);
            gregorianCalendar.set(2, i7 - 1);
            gregorianCalendar.set(5, i6);
            gregorianCalendar.set(11, i5);
            gregorianCalendar.set(12, i8);
            gregorianCalendar.set(13, i9);
            gregorianCalendar.set(14, 0);
            return gregorianCalendar.getTimeInMillis();
        }
    }

    private static int a(String str, int i2, int i3, boolean z) {
        while (i2 < i3) {
            char charAt = str.charAt(i2);
            if (((charAt < ' ' && charAt != '\t') || charAt >= 127 || (charAt >= '0' && charAt <= '9') || ((charAt >= 'a' && charAt <= 'z') || ((charAt >= 'A' && charAt <= 'Z') || charAt == ':'))) == (!z)) {
                return i2;
            }
            i2++;
        }
        return i3;
    }

    private static String a(String str) {
        if (!str.endsWith(".")) {
            if (str.startsWith(".")) {
                str = str.substring(1);
            }
            String a2 = c.a(str);
            if (a2 != null) {
                return a2;
            }
            throw new IllegalArgumentException();
        }
        throw new IllegalArgumentException();
    }

    public static List<m> a(v vVar, u uVar) {
        List<String> c2 = uVar.c("Set-Cookie");
        int size = c2.size();
        ArrayList arrayList = null;
        for (int i2 = 0; i2 < size; i2++) {
            m a2 = a(vVar, c2.get(i2));
            if (a2 != null) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(a2);
            }
        }
        if (arrayList != null) {
            return Collections.unmodifiableList(arrayList);
        }
        return Collections.emptyList();
    }

    String a(boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f12350a);
        sb.append('=');
        sb.append(this.f12351b);
        if (this.f12357h) {
            if (this.f12352c == Long.MIN_VALUE) {
                sb.append("; max-age=0");
            } else {
                sb.append("; expires=");
                sb.append(d.a(new Date(this.f12352c)));
            }
        }
        if (!this.f12358i) {
            sb.append("; domain=");
            if (z) {
                sb.append(".");
            }
            sb.append(this.f12353d);
        }
        sb.append("; path=");
        sb.append(this.f12354e);
        if (this.f12355f) {
            sb.append("; secure");
        }
        if (this.f12356g) {
            sb.append("; httponly");
        }
        return sb.toString();
    }
}
