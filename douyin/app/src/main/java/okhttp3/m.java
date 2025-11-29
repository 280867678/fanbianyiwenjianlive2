package okhttp3;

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
import okhttp3.i0.c;
import okhttp3.i0.g.d;

/* compiled from: Cookie.java */
/* loaded from: classes2.dex */
public final class m {
    private static final Pattern j = Pattern.compile("(\\d{2,4})[^\\d]*");
    private static final Pattern k = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");
    private static final Pattern l = Pattern.compile("(\\d{1,2})[^\\d]*");
    private static final Pattern m = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    /* renamed from: a  reason: collision with root package name */
    private final String f10522a;

    /* renamed from: b  reason: collision with root package name */
    private final String f10523b;

    /* renamed from: c  reason: collision with root package name */
    private final long f10524c;

    /* renamed from: d  reason: collision with root package name */
    private final String f10525d;
    private final String e;
    private final boolean f;
    private final boolean g;
    private final boolean h;
    private final boolean i;

    /* compiled from: Cookie.java */
    /* loaded from: classes2.dex */
    public static final class a {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        String f10526a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        String f10527b;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        String f10529d;
        boolean f;
        boolean g;
        boolean h;
        boolean i;

        /* renamed from: c  reason: collision with root package name */
        long f10528c = d.f10375a;
        String e = "/";

        public a a(long j) {
            if (j <= 0) {
                j = Long.MIN_VALUE;
            }
            if (j > d.f10375a) {
                j = 253402300799999L;
            }
            this.f10528c = j;
            this.h = true;
            return this;
        }

        public a b(String str) {
            return a(str, true);
        }

        public a c(String str) {
            if (str == null) {
                throw new NullPointerException("name == null");
            } else if (str.trim().equals(str)) {
                this.f10526a = str;
                return this;
            } else {
                throw new IllegalArgumentException("name is not trimmed");
            }
        }

        public a d(String str) {
            if (str.startsWith("/")) {
                this.e = str;
                return this;
            }
            throw new IllegalArgumentException("path must start with '/'");
        }

        public a e(String str) {
            if (str == null) {
                throw new NullPointerException("value == null");
            } else if (str.trim().equals(str)) {
                this.f10527b = str;
                return this;
            } else {
                throw new IllegalArgumentException("value is not trimmed");
            }
        }

        public a b() {
            this.g = true;
            return this;
        }

        public a a(String str) {
            return a(str, false);
        }

        private a a(String str, boolean z) {
            if (str != null) {
                String a2 = c.a(str);
                if (a2 != null) {
                    this.f10529d = a2;
                    this.i = z;
                    return this;
                }
                throw new IllegalArgumentException("unexpected domain: " + str);
            }
            throw new NullPointerException("domain == null");
        }

        public a c() {
            this.f = true;
            return this;
        }

        public m a() {
            return new m(this);
        }
    }

    private m(String str, String str2, long j2, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4) {
        this.f10522a = str;
        this.f10523b = str2;
        this.f10524c = j2;
        this.f10525d = str3;
        this.e = str4;
        this.f = z;
        this.g = z2;
        this.i = z3;
        this.h = z4;
    }

    public String a() {
        return this.f10525d;
    }

    public long b() {
        return this.f10524c;
    }

    public boolean c() {
        return this.i;
    }

    public boolean d() {
        return this.g;
    }

    public String e() {
        return this.f10522a;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return mVar.f10522a.equals(this.f10522a) && mVar.f10523b.equals(this.f10523b) && mVar.f10525d.equals(this.f10525d) && mVar.e.equals(this.e) && mVar.f10524c == this.f10524c && mVar.f == this.f && mVar.g == this.g && mVar.h == this.h && mVar.i == this.i;
    }

    public String f() {
        return this.e;
    }

    public boolean g() {
        return this.h;
    }

    public boolean h() {
        return this.f;
    }

    public int hashCode() {
        long j2 = this.f10524c;
        return ((((((((((((((((527 + this.f10522a.hashCode()) * 31) + this.f10523b.hashCode()) * 31) + this.f10525d.hashCode()) * 31) + this.e.hashCode()) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (!this.f ? 1 : 0)) * 31) + (!this.g ? 1 : 0)) * 31) + (!this.h ? 1 : 0)) * 31) + (!this.i ? 1 : 0);
    }

    public String i() {
        return this.f10523b;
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
            return str.endsWith("/") || c2.charAt(str.length()) == '/';
        }
        return false;
    }

    public boolean a(v vVar) {
        boolean z;
        if (this.i) {
            z = vVar.h().equals(this.f10525d);
        } else {
            z = a(vVar.h(), this.f10525d);
        }
        if (z && b(vVar, this.e)) {
            return !this.f || vVar.i();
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
        } catch (NumberFormatException e) {
            if (str.matches("-?\\d+")) {
                return str.startsWith("-") ? Long.MIN_VALUE : Long.MAX_VALUE;
            }
            throw e;
        }
    }

    m(a aVar) {
        String str = aVar.f10526a;
        if (str != null) {
            String str2 = aVar.f10527b;
            if (str2 != null) {
                String str3 = aVar.f10529d;
                if (str3 != null) {
                    this.f10522a = str;
                    this.f10523b = str2;
                    this.f10524c = aVar.f10528c;
                    this.f10525d = str3;
                    this.e = aVar.e;
                    this.f = aVar.f;
                    this.g = aVar.g;
                    this.h = aVar.h;
                    this.i = aVar.i;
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
    static okhttp3.m a(long r24, okhttp3.v r26, java.lang.String r27) {
        /*
            Method dump skipped, instructions count: 328
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.m.a(long, okhttp3.v, java.lang.String):okhttp3.m");
    }

    private static long a(String str, int i, int i2) {
        int a2 = a(str, i, i2, false);
        Matcher matcher = m.matcher(str);
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        int i6 = -1;
        int i7 = -1;
        int i8 = -1;
        while (a2 < i2) {
            int a3 = a(str, a2 + 1, i2, true);
            matcher.region(a2, a3);
            if (i4 == -1 && matcher.usePattern(m).matches()) {
                i4 = Integer.parseInt(matcher.group(1));
                i7 = Integer.parseInt(matcher.group(2));
                i8 = Integer.parseInt(matcher.group(3));
            } else if (i5 == -1 && matcher.usePattern(l).matches()) {
                i5 = Integer.parseInt(matcher.group(1));
            } else if (i6 == -1 && matcher.usePattern(k).matches()) {
                i6 = k.pattern().indexOf(matcher.group(1).toLowerCase(Locale.US)) / 4;
            } else if (i3 == -1 && matcher.usePattern(j).matches()) {
                i3 = Integer.parseInt(matcher.group(1));
            }
            a2 = a(str, a3 + 1, i2, false);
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
            GregorianCalendar gregorianCalendar = new GregorianCalendar(c.p);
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

    private static int a(String str, int i, int i2, boolean z) {
        while (i < i2) {
            char charAt = str.charAt(i);
            if (((charAt < ' ' && charAt != '\t') || charAt >= 127 || (charAt >= '0' && charAt <= '9') || ((charAt >= 'a' && charAt <= 'z') || ((charAt >= 'A' && charAt <= 'Z') || charAt == ':'))) == (!z)) {
                return i;
            }
            i++;
        }
        return i2;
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
        List<String> c2 = uVar.c(HttpHeaders.HEAD_KEY_SET_COOKIE);
        int size = c2.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            m a2 = a(vVar, c2.get(i));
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
        sb.append(this.f10522a);
        sb.append('=');
        sb.append(this.f10523b);
        if (this.h) {
            if (this.f10524c == Long.MIN_VALUE) {
                sb.append("; max-age=0");
            } else {
                sb.append("; expires=");
                sb.append(d.a(new Date(this.f10524c)));
            }
        }
        if (!this.i) {
            sb.append("; domain=");
            if (z) {
                sb.append(".");
            }
            sb.append(this.f10525d);
        }
        sb.append("; path=");
        sb.append(this.e);
        if (this.f) {
            sb.append("; secure");
        }
        if (this.g) {
            sb.append("; httponly");
        }
        return sb.toString();
    }
}
