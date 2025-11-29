package tencent.p332jt;

import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import tencent.p363kt.C3002e;
import tencent.p456nt.HttpDate;
import tencent.p583s1.outline;

/* renamed from: tencent.jt.o */
/* loaded from: classes.dex */
public final class Cookie {

    /* renamed from: j */
    public static final Pattern f12249j = Pattern.compile("(\\d{2,4})[^\\d]*");

    /* renamed from: k */
    public static final Pattern f12250k = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");

    /* renamed from: l */
    public static final Pattern f12251l = Pattern.compile("(\\d{1,2})[^\\d]*");

    /* renamed from: m */
    public static final Pattern f12252m = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    /* renamed from: a */
    public final String f12253a;

    /* renamed from: b */
    public final String f12254b;

    /* renamed from: c */
    public final long f12255c;

    /* renamed from: d */
    public final String f12256d;

    /* renamed from: e */
    public final String f12257e;

    /* renamed from: f */
    public final boolean f12258f;

    /* renamed from: g */
    public final boolean f12259g;

    /* renamed from: h */
    public final boolean f12260h;

    /* renamed from: i */
    public final boolean f12261i;

    /* compiled from: Cookie.java */
    /* renamed from: tencent.jt.o$a */
    /* loaded from: classes.dex */
    public static final class C2800a {
        @Nullable

        /* renamed from: a */
        public String f12262a;
        @Nullable

        /* renamed from: b */
        public String f12263b;
        @Nullable

        /* renamed from: d */
        public String f12265d;

        /* renamed from: f */
        public boolean f12267f;

        /* renamed from: g */
        public boolean f12268g;

        /* renamed from: h */
        public boolean f12269h;

        /* renamed from: i */
        public boolean f12270i;

        /* renamed from: c */
        public long f12264c = 253402300799999L;

        /* renamed from: e */
        public String f12266e = "/";

        /* renamed from: a */
        public final C2800a m7617a(String str, boolean z) {
            Objects.requireNonNull(str, "domain == null");
            String b = C3002e.m7306b(str);
            if (b != null) {
                this.f12265d = b;
                this.f12270i = z;
                return this;
            }
            throw new IllegalArgumentException(outline.m3662D("unexpected domain: ", str));
        }
    }

    public Cookie(String str, String str2, long j, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4) {
        this.f12253a = str;
        this.f12254b = str2;
        this.f12255c = j;
        this.f12256d = str3;
        this.f12257e = str4;
        this.f12258f = z;
        this.f12259g = z2;
        this.f12261i = z3;
        this.f12260h = z4;
    }

    /* renamed from: a */
    public static int m7621a(String str, int i, int i2, boolean z) {
        while (i < i2) {
            char charAt = str.charAt(i);
            boolean z2 = true;
            if ((charAt >= ' ' || charAt == '\t') && charAt < 127 && ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != ':')))) {
                z2 = false;
            }
            if (z2 == (!z)) {
                return i;
            }
            i++;
        }
        return i2;
    }

    /* renamed from: b */
    public static boolean m7620b(String str, String str2) {
        if (str.equals(str2)) {
            return true;
        }
        return str.endsWith(str2) && str.charAt((str.length() - str2.length()) - 1) == '.' && !C3002e.f12985k.matcher(str).matches();
    }

    /* renamed from: d */
    public static long m7618d(String str, int i, int i2) {
        int a = m7621a(str, i, i2, false);
        Matcher matcher = f12252m.matcher(str);
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        int i6 = -1;
        int i7 = -1;
        int i8 = -1;
        while (a < i2) {
            int a2 = m7621a(str, a + 1, i2, true);
            matcher.region(a, a2);
            if (i4 == -1 && matcher.usePattern(f12252m).matches()) {
                i4 = Integer.parseInt(matcher.group(1));
                i7 = Integer.parseInt(matcher.group(2));
                i8 = Integer.parseInt(matcher.group(3));
            } else if (i5 != -1 || !matcher.usePattern(f12251l).matches()) {
                if (i6 == -1) {
                    Pattern pattern = f12250k;
                    if (matcher.usePattern(pattern).matches()) {
                        i6 = pattern.pattern().indexOf(matcher.group(1).toLowerCase(Locale.US)) / 4;
                    }
                }
                if (i3 == -1 && matcher.usePattern(f12249j).matches()) {
                    i3 = Integer.parseInt(matcher.group(1));
                }
            } else {
                i5 = Integer.parseInt(matcher.group(1));
            }
            a = m7621a(str, a2 + 1, i2, false);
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
            GregorianCalendar gregorianCalendar = new GregorianCalendar(C3002e.f12982h);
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

    /* renamed from: c */
    public boolean m7619c(HttpUrl wVar) {
        boolean z;
        if (this.f12261i) {
            z = wVar.f12293d.equals(this.f12256d);
        } else {
            z = m7620b(wVar.f12293d, this.f12256d);
        }
        if (!z) {
            return false;
        }
        String str = this.f12257e;
        String f = wVar.m7588f();
        if (!(f.equals(str) || (f.startsWith(str) && (str.endsWith("/") || f.charAt(str.length()) == '/')))) {
            return false;
        }
        return !this.f12258f || wVar.m7583k();
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof Cookie)) {
            return false;
        }
        Cookie oVar = (Cookie) obj;
        return oVar.f12253a.equals(this.f12253a) && oVar.f12254b.equals(this.f12254b) && oVar.f12256d.equals(this.f12256d) && oVar.f12257e.equals(this.f12257e) && oVar.f12255c == this.f12255c && oVar.f12258f == this.f12258f && oVar.f12259g == this.f12259g && oVar.f12260h == this.f12260h && oVar.f12261i == this.f12261i;
    }

    public int hashCode() {
        int S = outline.m3647S(this.f12257e, outline.m3647S(this.f12256d, outline.m3647S(this.f12254b, outline.m3647S(this.f12253a, 527, 31), 31), 31), 31);
        long j = this.f12255c;
        return ((((((((S + ((int) (j ^ (j >>> 32)))) * 31) + (!this.f12258f ? 1 : 0)) * 31) + (!this.f12259g ? 1 : 0)) * 31) + (!this.f12260h ? 1 : 0)) * 31) + (!this.f12261i ? 1 : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f12253a);
        sb.append('=');
        sb.append(this.f12254b);
        if (this.f12260h) {
            if (this.f12255c == Long.MIN_VALUE) {
                sb.append("; max-age=0");
            } else {
                sb.append("; expires=");
                sb.append(HttpDate.f15031a.get().format(new Date(this.f12255c)));
            }
        }
        if (!this.f12261i) {
            sb.append("; domain=");
            sb.append(this.f12256d);
        }
        sb.append("; path=");
        sb.append(this.f12257e);
        if (this.f12258f) {
            sb.append("; secure");
        }
        if (this.f12259g) {
            sb.append("; httponly");
        }
        return sb.toString();
    }

    public Cookie(C2800a aVar) {
        String str = aVar.f12262a;
        Objects.requireNonNull(str, "builder.name == null");
        String str2 = aVar.f12263b;
        Objects.requireNonNull(str2, "builder.value == null");
        String str3 = aVar.f12265d;
        Objects.requireNonNull(str3, "builder.domain == null");
        this.f12253a = str;
        this.f12254b = str2;
        this.f12255c = aVar.f12264c;
        this.f12256d = str3;
        this.f12257e = aVar.f12266e;
        this.f12258f = aVar.f12267f;
        this.f12259g = aVar.f12268g;
        this.f12260h = aVar.f12269h;
        this.f12261i = aVar.f12270i;
    }
}
