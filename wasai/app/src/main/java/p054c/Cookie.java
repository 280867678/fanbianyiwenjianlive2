package p054c;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import p054c.p055a.Util;
import p054c.p055a.p058c.HttpDate;
import p054c.p055a.p063h.PublicSuffixDatabase;

/* renamed from: c.l */
/* loaded from: classes.dex */
public final class Cookie {

    /* renamed from: a */
    private static final Pattern f5032a = Pattern.compile("(\\d{2,4})[^\\d]*");

    /* renamed from: b */
    private static final Pattern f5033b = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");

    /* renamed from: c */
    private static final Pattern f5034c = Pattern.compile("(\\d{1,2})[^\\d]*");

    /* renamed from: d */
    private static final Pattern f5035d = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    /* renamed from: e */
    private final String f5036e;

    /* renamed from: f */
    private final String f5037f;

    /* renamed from: g */
    private final long f5038g;

    /* renamed from: h */
    private final String f5039h;

    /* renamed from: i */
    private final String f5040i;

    /* renamed from: j */
    private final boolean f5041j;

    /* renamed from: k */
    private final boolean f5042k;

    /* renamed from: l */
    private final boolean f5043l;

    /* renamed from: m */
    private final boolean f5044m;

    private Cookie(String str, String str2, long j, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4) {
        this.f5036e = str;
        this.f5037f = str2;
        this.f5038g = j;
        this.f5039h = str3;
        this.f5040i = str4;
        this.f5041j = z;
        this.f5042k = z2;
        this.f5044m = z3;
        this.f5043l = z4;
    }

    /* renamed from: a */
    public String m21082a() {
        return this.f5036e;
    }

    /* renamed from: b */
    public String m21073b() {
        return this.f5037f;
    }

    /* renamed from: a */
    private static boolean m21075a(String str, String str2) {
        if (str.equals(str2)) {
            return true;
        }
        return str.endsWith(str2) && str.charAt((str.length() - str2.length()) - 1) == '.' && !Util.m21460c(str);
    }

    @Nullable
    /* renamed from: a */
    public static Cookie m21079a(HttpUrl tVar, String str) {
        return m21081a(System.currentTimeMillis(), tVar, str);
    }

    @Nullable
    /* renamed from: a */
    static Cookie m21081a(long j, HttpUrl tVar, String str) {
        long j2;
        String str2;
        Cookie lVar;
        String str3;
        String str4;
        int length = str.length();
        char c = ';';
        int a = Util.m21474a(str, 0, length, ';');
        char c2 = '=';
        int a2 = Util.m21474a(str, 0, a, '=');
        if (a2 == a) {
            return null;
        }
        String c3 = Util.m21459c(str, 0, a2);
        if (c3.isEmpty() || Util.m21463b(c3) != -1) {
            return null;
        }
        String c4 = Util.m21459c(str, a2 + 1, a);
        if (Util.m21463b(c4) != -1) {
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
            int a3 = Util.m21474a(str, i, length, c);
            int a4 = Util.m21474a(str, i, a3, c2);
            String c5 = Util.m21459c(str, i, a4);
            String c6 = a4 < a3 ? Util.m21459c(str, a4 + 1, a3) : "";
            if (c5.equalsIgnoreCase("expires")) {
                try {
                    j4 = m21077a(c6, 0, c6.length());
                    z4 = true;
                } catch (NumberFormatException | IllegalArgumentException unused) {
                }
            } else if (c5.equalsIgnoreCase("max-age")) {
                j3 = m21078a(c6);
                z4 = true;
            } else if (c5.equalsIgnoreCase("domain")) {
                str5 = m21072b(c6);
                z3 = false;
            } else if (c5.equalsIgnoreCase("path")) {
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
            j2 = (j5 < j || j5 > 253402300799999L) ? 253402300799999L : j5;
        } else {
            j2 = j4;
        }
        String g = tVar.m21009g();
        if (str5 == null) {
            str2 = g;
            lVar = null;
        } else if (!m21075a(g, str5)) {
            return null;
        } else {
            lVar = null;
            str2 = str5;
        }
        if (g.length() == str2.length()) {
            str3 = str6;
        } else if (PublicSuffixDatabase.m21221a().m21220a(str2) == null) {
            return lVar;
        } else {
            str3 = str6;
        }
        if (str3 == null || !str3.startsWith("/")) {
            String i2 = tVar.m21007i();
            int lastIndexOf = i2.lastIndexOf(47);
            str4 = lastIndexOf != 0 ? i2.substring(0, lastIndexOf) : "/";
        } else {
            str4 = str3;
        }
        return new Cookie(c3, c4, j2, str2, str4, z, z2, z3, z4);
    }

    /* renamed from: a */
    private static long m21077a(String str, int i, int i2) {
        int a = m21076a(str, i, i2, false);
        Matcher matcher = f5035d.matcher(str);
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        int i6 = -1;
        int i7 = -1;
        int i8 = -1;
        while (a < i2) {
            int a2 = m21076a(str, a + 1, i2, true);
            matcher.region(a, a2);
            if (i4 == -1 && matcher.usePattern(f5035d).matches()) {
                i4 = Integer.parseInt(matcher.group(1));
                i7 = Integer.parseInt(matcher.group(2));
                i8 = Integer.parseInt(matcher.group(3));
            } else if (i5 == -1 && matcher.usePattern(f5034c).matches()) {
                i5 = Integer.parseInt(matcher.group(1));
            } else if (i6 == -1 && matcher.usePattern(f5033b).matches()) {
                i6 = f5033b.pattern().indexOf(matcher.group(1).toLowerCase(Locale.US)) / 4;
            } else if (i3 == -1 && matcher.usePattern(f5032a).matches()) {
                i3 = Integer.parseInt(matcher.group(1));
            }
            a = m21076a(str, a2 + 1, i2, false);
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
            GregorianCalendar gregorianCalendar = new GregorianCalendar(Util.f4521f);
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
    private static int m21076a(String str, int i, int i2, boolean z) {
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
    private static long m21078a(String str) {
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
    private static String m21072b(String str) {
        if (!str.endsWith(".")) {
            if (str.startsWith(".")) {
                str = str.substring(1);
            }
            String a = Util.m21476a(str);
            if (a != null) {
                return a;
            }
            throw new IllegalArgumentException();
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: a */
    public static List<Cookie> m21080a(HttpUrl tVar, Headers sVar) {
        List<String> b = sVar.m21041b("Set-Cookie");
        int size = b.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            Cookie a = m21079a(tVar, b.get(i));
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

    public String toString() {
        return m21074a(false);
    }

    /* renamed from: a */
    String m21074a(boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f5036e);
        sb.append('=');
        sb.append(this.f5037f);
        if (this.f5043l) {
            if (this.f5038g == Long.MIN_VALUE) {
                sb.append("; max-age=0");
            } else {
                sb.append("; expires=");
                sb.append(HttpDate.m21454a(new Date(this.f5038g)));
            }
        }
        if (!this.f5044m) {
            sb.append("; domain=");
            if (z) {
                sb.append(".");
            }
            sb.append(this.f5039h);
        }
        sb.append("; path=");
        sb.append(this.f5040i);
        if (this.f5041j) {
            sb.append("; secure");
        }
        if (this.f5042k) {
            sb.append("; httponly");
        }
        return sb.toString();
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof Cookie)) {
            return false;
        }
        Cookie lVar = (Cookie) obj;
        return lVar.f5036e.equals(this.f5036e) && lVar.f5037f.equals(this.f5037f) && lVar.f5039h.equals(this.f5039h) && lVar.f5040i.equals(this.f5040i) && lVar.f5038g == this.f5038g && lVar.f5041j == this.f5041j && lVar.f5042k == this.f5042k && lVar.f5043l == this.f5043l && lVar.f5044m == this.f5044m;
    }

    public int hashCode() {
        long j = this.f5038g;
        return ((((((((((((((((527 + this.f5036e.hashCode()) * 31) + this.f5037f.hashCode()) * 31) + this.f5039h.hashCode()) * 31) + this.f5040i.hashCode()) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + (!this.f5041j ? 1 : 0)) * 31) + (!this.f5042k ? 1 : 0)) * 31) + (!this.f5043l ? 1 : 0)) * 31) + (!this.f5044m ? 1 : 0);
    }
}
