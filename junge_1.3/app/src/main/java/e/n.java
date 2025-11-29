package e;

import d.j.b.c;
import d.j.b.d;
import d.m.e;
import e.j0.h.c;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* loaded from: classes.dex */
public final class n {
    public static final Pattern j = Pattern.compile("(\\d{2,4})[^\\d]*");
    public static final Pattern k = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");
    public static final Pattern l = Pattern.compile("(\\d{1,2})[^\\d]*");
    public static final Pattern m = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");
    public static final n n = null;

    /* renamed from: a  reason: collision with root package name */
    public final String f3383a;

    /* renamed from: b  reason: collision with root package name */
    public final String f3384b;

    /* renamed from: c  reason: collision with root package name */
    public final long f3385c;

    /* renamed from: d  reason: collision with root package name */
    public final String f3386d;

    /* renamed from: e  reason: collision with root package name */
    public final String f3387e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f3388f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f3389g;
    public final boolean h;
    public final boolean i;

    public n(String str, String str2, long j2, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4, c cVar) {
        this.f3383a = str;
        this.f3384b = str2;
        this.f3385c = j2;
        this.f3386d = str3;
        this.f3387e = str4;
        this.f3388f = z;
        this.f3389g = z2;
        this.h = z3;
        this.i = z4;
    }

    public static final int a(String str, int i, int i2, boolean z) {
        while (i < i2) {
            char charAt = str.charAt(i);
            if (((charAt < ' ' && charAt != '\t') || charAt >= 127 || ('0' <= charAt && '9' >= charAt) || (('a' <= charAt && 'z' >= charAt) || (('A' <= charAt && 'Z' >= charAt) || charAt == ':'))) == (!z)) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static final long b(String str, int i, int i2) {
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
                String group = matcher.group(1);
                d.c(group, "matcher.group(1)");
                i4 = Integer.parseInt(group);
                String group2 = matcher.group(2);
                d.c(group2, "matcher.group(2)");
                i7 = Integer.parseInt(group2);
                String group3 = matcher.group(3);
                d.c(group3, "matcher.group(3)");
                i8 = Integer.parseInt(group3);
            } else if (i5 != -1 || !matcher.usePattern(l).matches()) {
                if (i6 == -1) {
                    Pattern pattern = k;
                    if (matcher.usePattern(pattern).matches()) {
                        String group4 = matcher.group(1);
                        d.c(group4, "matcher.group(1)");
                        Locale locale = Locale.US;
                        d.c(locale, "Locale.US");
                        String lowerCase = group4.toLowerCase(locale);
                        d.c(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                        String pattern2 = pattern.pattern();
                        d.c(pattern2, "MONTH_PATTERN.pattern()");
                        i6 = e.j(pattern2, lowerCase, 0, false, 6) / 4;
                    }
                }
                if (i3 == -1 && matcher.usePattern(j).matches()) {
                    String group5 = matcher.group(1);
                    d.c(group5, "matcher.group(1)");
                    i3 = Integer.parseInt(group5);
                }
            } else {
                String group6 = matcher.group(1);
                d.c(group6, "matcher.group(1)");
                i5 = Integer.parseInt(group6);
            }
            a2 = a(str, a3 + 1, i2, false);
        }
        if (70 <= i3 && 99 >= i3) {
            i3 += 1900;
        }
        if (i3 >= 0 && 69 >= i3) {
            i3 += 2000;
        }
        if (i3 >= 1601) {
            if (i6 != -1) {
                if (1 <= i5 && 31 >= i5) {
                    if (i4 >= 0 && 23 >= i4) {
                        if (i7 >= 0 && 59 >= i7) {
                            if (i8 >= 0 && 59 >= i8) {
                                GregorianCalendar gregorianCalendar = new GregorianCalendar(e.j0.c.f3042e);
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
                            throw new IllegalArgumentException("Failed requirement.".toString());
                        }
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    public static final long c(String str) {
        try {
            long parseLong = Long.parseLong(str);
            if (parseLong <= 0) {
                return Long.MIN_VALUE;
            }
            return parseLong;
        } catch (NumberFormatException e2) {
            d.d("-?\\d+", "pattern");
            Pattern compile = Pattern.compile("-?\\d+");
            d.c(compile, "Pattern.compile(pattern)");
            d.d(compile, "nativePattern");
            d.d(str, "input");
            if (compile.matcher(str).matches()) {
                return e.v(str, "-", false, 2) ? Long.MIN_VALUE : Long.MAX_VALUE;
            }
            throw e2;
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof n) {
            n nVar = (n) obj;
            if (d.a(nVar.f3383a, this.f3383a) && d.a(nVar.f3384b, this.f3384b) && nVar.f3385c == this.f3385c && d.a(nVar.f3386d, this.f3386d) && d.a(nVar.f3387e, this.f3387e) && nVar.f3388f == this.f3388f && nVar.f3389g == this.f3389g && nVar.h == this.h && nVar.i == this.i) {
                return true;
            }
        }
        return false;
    }

    @IgnoreJRERequirement
    public int hashCode() {
        int hashCode = this.f3384b.hashCode();
        int hashCode2 = Long.hashCode(this.f3385c);
        int hashCode3 = this.f3386d.hashCode();
        int hashCode4 = this.f3387e.hashCode();
        int hashCode5 = Boolean.hashCode(this.f3388f);
        int hashCode6 = Boolean.hashCode(this.f3389g);
        int hashCode7 = Boolean.hashCode(this.h);
        return Boolean.hashCode(this.i) + ((hashCode7 + ((hashCode6 + ((hashCode5 + ((hashCode4 + ((hashCode3 + ((hashCode2 + ((hashCode + ((this.f3383a.hashCode() + 527) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f3383a);
        sb.append('=');
        sb.append(this.f3384b);
        if (this.h) {
            if (this.f3385c == Long.MIN_VALUE) {
                str = "; max-age=0";
            } else {
                sb.append("; expires=");
                Date date = new Date(this.f3385c);
                c.a aVar = e.j0.h.c.f3137a;
                d.d(date, "$this$toHttpDateString");
                str = e.j0.h.c.f3137a.get().format(date);
                d.c(str, "STANDARD_DATE_FORMAT.get().format(this)");
            }
            sb.append(str);
        }
        if (!this.i) {
            sb.append("; domain=");
            sb.append(this.f3386d);
        }
        sb.append("; path=");
        sb.append(this.f3387e);
        if (this.f3388f) {
            sb.append("; secure");
        }
        if (this.f3389g) {
            sb.append("; httponly");
        }
        String sb2 = sb.toString();
        d.c(sb2, "toString()");
        return sb2;
    }
}
