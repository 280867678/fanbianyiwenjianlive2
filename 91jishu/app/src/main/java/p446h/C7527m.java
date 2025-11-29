package p446h;

import com.arialyy.aria.core.inf.IOptionConstant;
import com.limit.cache.bean.C5351a;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import p421f.p424c0.C7109f;
import p421f.p424c0.C7122p;
import p421f.p424c0.C7123q;
import p421f.p425s.C7170l;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import p446h.p447i0.C7339a;
import p446h.p447i0.C7340b;
import p446h.p447i0.p452g.C7397c;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: h.m */
/* loaded from: classes2.dex */
public final class C7527m {

    /* renamed from: f */
    private final String f30138f;

    /* renamed from: g */
    private final String f30139g;

    /* renamed from: h */
    private final long f30140h;

    /* renamed from: i */
    private final String f30141i;

    /* renamed from: j */
    private final String f30142j;

    /* renamed from: k */
    private final boolean f30143k;

    /* renamed from: l */
    private final boolean f30144l;

    /* renamed from: m */
    private final boolean f30145m;

    /* renamed from: n */
    private final boolean f30146n;

    /* renamed from: e */
    public static final C7528a f30137e = new C7528a(null);

    /* renamed from: a */
    private static final Pattern f30133a = Pattern.compile("(\\d{2,4})[^\\d]*");

    /* renamed from: b */
    private static final Pattern f30134b = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");

    /* renamed from: c */
    private static final Pattern f30135c = Pattern.compile("(\\d{1,2})[^\\d]*");

    /* renamed from: d */
    private static final Pattern f30136d = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    /* renamed from: h.m$a */
    /* loaded from: classes2.dex */
    public static final class C7528a {
        private C7528a() {
        }

        public /* synthetic */ C7528a(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        private final int m840a(String str, int i, int i2, boolean z) {
            while (i < i2) {
                char charAt = str.charAt(i);
                if (((charAt < ' ' && charAt != '\t') || charAt >= 127 || ('0' <= charAt && '9' >= charAt) || (('a' <= charAt && 'z' >= charAt) || (('A' <= charAt && 'Z' >= charAt) || charAt == ':'))) == (!z)) {
                    return i;
                }
                i++;
            }
            return i2;
        }

        /* renamed from: b */
        private final boolean m839b(String str, String str2) {
            boolean m2146l;
            if (C7261l.m1867a(str, str2)) {
                return true;
            }
            m2146l = C7122p.m2146l(str, str2, false, 2, null);
            return m2146l && str.charAt((str.length() - str2.length()) - 1) == '.' && !C7340b.m1510f(str);
        }

        /* renamed from: f */
        private final String m835f(String str) {
            boolean m2146l;
            String m2102d0;
            m2146l = C7122p.m2146l(str, ".", false, 2, null);
            if (!m2146l) {
                m2102d0 = C7123q.m2102d0(str, ".");
                String m1538e = C7339a.m1538e(m2102d0);
                if (m1538e == null) {
                    throw new IllegalArgumentException();
                }
                return m1538e;
            }
            throw new IllegalArgumentException("Failed requirement.".toString());
        }

        /* renamed from: g */
        private final long m834g(String str, int i, int i2) {
            int m2116P;
            int m840a = m840a(str, i, i2, false);
            Matcher matcher = C7527m.f30136d.matcher(str);
            int i3 = -1;
            int i4 = -1;
            int i5 = -1;
            int i6 = -1;
            int i7 = -1;
            int i8 = -1;
            while (m840a < i2) {
                int m840a2 = m840a(str, m840a + 1, i2, true);
                matcher.region(m840a, m840a2);
                if (i4 == -1 && matcher.usePattern(C7527m.f30136d).matches()) {
                    String group = matcher.group(1);
                    C7261l.m1864d(group, "matcher.group(1)");
                    i4 = Integer.parseInt(group);
                    String group2 = matcher.group(2);
                    C7261l.m1864d(group2, "matcher.group(2)");
                    i7 = Integer.parseInt(group2);
                    String group3 = matcher.group(3);
                    C7261l.m1864d(group3, "matcher.group(3)");
                    i8 = Integer.parseInt(group3);
                } else if (i5 == -1 && matcher.usePattern(C7527m.f30135c).matches()) {
                    String group4 = matcher.group(1);
                    C7261l.m1864d(group4, "matcher.group(1)");
                    i5 = Integer.parseInt(group4);
                } else if (i6 == -1 && matcher.usePattern(C7527m.f30134b).matches()) {
                    String group5 = matcher.group(1);
                    C7261l.m1864d(group5, "matcher.group(1)");
                    Locale locale = Locale.US;
                    C7261l.m1864d(locale, "Locale.US");
                    Objects.requireNonNull(group5, "null cannot be cast to non-null type java.lang.String");
                    String lowerCase = group5.toLowerCase(locale);
                    C7261l.m1864d(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                    String pattern = C7527m.f30134b.pattern();
                    C7261l.m1864d(pattern, "MONTH_PATTERN.pattern()");
                    m2116P = C7123q.m2116P(pattern, lowerCase, 0, false, 6, null);
                    i6 = m2116P / 4;
                } else if (i3 == -1 && matcher.usePattern(C7527m.f30133a).matches()) {
                    String group6 = matcher.group(1);
                    C7261l.m1864d(group6, "matcher.group(1)");
                    i3 = Integer.parseInt(group6);
                }
                m840a = m840a(str, m840a2 + 1, i2, false);
            }
            if (70 <= i3 && 99 >= i3) {
                i3 += 1900;
            }
            if (i3 >= 0 && 69 >= i3) {
                i3 += GSYVideoView.CHANGE_DELAY_TIME;
            }
            if (i3 >= 1601) {
                if (!(i6 != -1)) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                if (!(1 <= i5 && 31 >= i5)) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                if (!(i4 >= 0 && 23 >= i4)) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                if (!(i7 >= 0 && 59 >= i7)) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                if (!(i8 >= 0 && 59 >= i8)) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                GregorianCalendar gregorianCalendar = new GregorianCalendar(C7340b.f29558f);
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

        /* renamed from: h */
        private final long m833h(String str) {
            boolean m2132z;
            try {
                long parseLong = Long.parseLong(str);
                if (parseLong > 0) {
                    return parseLong;
                }
                return Long.MIN_VALUE;
            } catch (NumberFormatException e) {
                if (!new C7109f("-?\\d+").m2190a(str)) {
                    throw e;
                }
                m2132z = C7122p.m2132z(str, "-", false, 2, null);
                return m2132z ? Long.MIN_VALUE : Long.MAX_VALUE;
            }
        }

        /* renamed from: c */
        public final C7527m m838c(C7553w c7553w, String str) {
            C7261l.m1863e(c7553w, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
            C7261l.m1863e(str, "setCookie");
            return m837d(System.currentTimeMillis(), c7553w, str);
        }

        /* JADX WARN: Code restructure failed: missing block: B:85:0x0103, code lost:
            if (r1 > 253402300799999L) goto L86;
         */
        /* JADX WARN: Removed duplicated region for block: B:56:0x0115  */
        /* JADX WARN: Removed duplicated region for block: B:64:0x013f  */
        /* JADX WARN: Removed duplicated region for block: B:71:0x015b  */
        /* JADX WARN: Removed duplicated region for block: B:73:0x0118  */
        /* renamed from: d */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final C7527m m837d(long j, C7553w c7553w, String str) {
            long j2;
            String m770i;
            C7527m c7527m;
            String str2;
            String str3;
            int m2112T;
            String str4;
            boolean m2132z;
            boolean m2145m;
            boolean m2145m2;
            boolean m2145m3;
            boolean m2145m4;
            boolean m2145m5;
            boolean m2145m6;
            C7261l.m1863e(c7553w, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
            C7261l.m1863e(str, "setCookie");
            int m1501o = C7340b.m1501o(str, ';', 0, 0, 6, null);
            int m1501o2 = C7340b.m1501o(str, '=', 0, m1501o, 2, null);
            if (m1501o2 == m1501o) {
                return null;
            }
            String m1518T = C7340b.m1518T(str, 0, m1501o2, 1, null);
            if ((m1518T.length() == 0) || C7340b.m1494v(m1518T) != -1) {
                return null;
            }
            String m1519S = C7340b.m1519S(str, m1501o2 + 1, m1501o);
            if (C7340b.m1494v(m1519S) != -1) {
                return null;
            }
            int i = m1501o + 1;
            int length = str.length();
            String str5 = null;
            String str6 = null;
            long j3 = -1;
            boolean z = false;
            boolean z2 = false;
            boolean z3 = false;
            boolean z4 = true;
            long j4 = 253402300799999L;
            while (i < length) {
                int m1503m = C7340b.m1503m(str, ';', i, length);
                int m1503m2 = C7340b.m1503m(str, '=', i, m1503m);
                String m1519S2 = C7340b.m1519S(str, i, m1503m2);
                String m1519S3 = m1503m2 < m1503m ? C7340b.m1519S(str, m1503m2 + 1, m1503m) : "";
                m2145m = C7122p.m2145m(m1519S2, "expires", true);
                if (m2145m) {
                    try {
                        j4 = m834g(m1519S3, 0, m1519S3.length());
                    } catch (NumberFormatException | IllegalArgumentException unused) {
                    }
                } else {
                    m2145m2 = C7122p.m2145m(m1519S2, "max-age", true);
                    if (m2145m2) {
                        j3 = m833h(m1519S3);
                    } else {
                        m2145m3 = C7122p.m2145m(m1519S2, "domain", true);
                        if (m2145m3) {
                            str5 = m835f(m1519S3);
                            z4 = false;
                        } else {
                            m2145m4 = C7122p.m2145m(m1519S2, "path", true);
                            if (m2145m4) {
                                str6 = m1519S3;
                            } else {
                                m2145m5 = C7122p.m2145m(m1519S2, "secure", true);
                                if (m2145m5) {
                                    z = true;
                                } else {
                                    m2145m6 = C7122p.m2145m(m1519S2, "httponly", true);
                                    if (m2145m6) {
                                        z2 = true;
                                    }
                                }
                            }
                        }
                        i = m1503m + 1;
                    }
                }
                z3 = true;
                i = m1503m + 1;
            }
            long j5 = Long.MIN_VALUE;
            if (j3 != Long.MIN_VALUE) {
                if (j3 != -1) {
                    j5 = j + (j3 <= 9223372036854775L ? j3 * ((long) IjkMediaCodecInfo.RANK_MAX) : Long.MAX_VALUE);
                    long j6 = j5 >= j ? 253402300799999L : 253402300799999L;
                    j2 = j6;
                } else {
                    j2 = j4;
                }
                m770i = c7553w.m770i();
                if (str5 != null) {
                    str2 = m770i;
                    c7527m = null;
                } else if (!m839b(m770i, str5)) {
                    return null;
                } else {
                    c7527m = null;
                    str2 = str5;
                }
                if (m770i.length() == str2.length() && PublicSuffixDatabase.f30721d.m180c().m186c(str2) == null) {
                    return c7527m;
                }
                String str7 = "/";
                str3 = str6;
                if (str3 != null) {
                    m2132z = C7122p.m2132z(str3, str7, false, 2, c7527m);
                    if (m2132z) {
                        str4 = str3;
                        return new C7527m(m1518T, m1519S, j2, str2, str4, z, z2, z3, z4, null);
                    }
                }
                String m775d = c7553w.m775d();
                m2112T = C7123q.m2112T(m775d, '/', 0, false, 6, null);
                if (m2112T != 0) {
                    Objects.requireNonNull(m775d, "null cannot be cast to non-null type java.lang.String");
                    str7 = m775d.substring(0, m2112T);
                    C7261l.m1864d(str7, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                }
                str4 = str7;
                return new C7527m(m1518T, m1519S, j2, str2, str4, z, z2, z3, z4, null);
            }
            j2 = j5;
            m770i = c7553w.m770i();
            if (str5 != null) {
            }
            if (m770i.length() == str2.length()) {
            }
            String str72 = "/";
            str3 = str6;
            if (str3 != null) {
            }
            String m775d2 = c7553w.m775d();
            m2112T = C7123q.m2112T(m775d2, '/', 0, false, 6, null);
            if (m2112T != 0) {
            }
            str4 = str72;
            return new C7527m(m1518T, m1519S, j2, str2, str4, z, z2, z3, z4, null);
        }

        /* renamed from: e */
        public final List<C7527m> m836e(C7553w c7553w, C7550v c7550v) {
            List<C7527m> m1981f;
            C7261l.m1863e(c7553w, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
            C7261l.m1863e(c7550v, IOptionConstant.headers);
            List<String> m796g = c7550v.m796g("Set-Cookie");
            int size = m796g.size();
            ArrayList arrayList = null;
            for (int i = 0; i < size; i++) {
                C7527m m838c = m838c(c7553w, m796g.get(i));
                if (m838c != null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(m838c);
                }
            }
            if (arrayList == null) {
                m1981f = C7170l.m1981f();
                return m1981f;
            }
            List<C7527m> unmodifiableList = Collections.unmodifiableList(arrayList);
            C7261l.m1864d(unmodifiableList, "Collections.unmodifiableList(cookies)");
            return unmodifiableList;
        }
    }

    private C7527m(String str, String str2, long j, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4) {
        this.f30138f = str;
        this.f30139g = str2;
        this.f30140h = j;
        this.f30141i = str3;
        this.f30142j = str4;
        this.f30143k = z;
        this.f30144l = z2;
        this.f30145m = z3;
        this.f30146n = z4;
    }

    public /* synthetic */ C7527m(String str, String str2, long j, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4, C7256g c7256g) {
        this(str, str2, j, str3, str4, z, z2, z3, z4);
    }

    /* renamed from: e */
    public final String m843e() {
        return this.f30138f;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C7527m) {
            C7527m c7527m = (C7527m) obj;
            if (C7261l.m1867a(c7527m.f30138f, this.f30138f) && C7261l.m1867a(c7527m.f30139g, this.f30139g) && c7527m.f30140h == this.f30140h && C7261l.m1867a(c7527m.f30141i, this.f30141i) && C7261l.m1867a(c7527m.f30142j, this.f30142j) && c7527m.f30143k == this.f30143k && c7527m.f30144l == this.f30144l && c7527m.f30145m == this.f30145m && c7527m.f30146n == this.f30146n) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public final String m842f(boolean z) {
        String m1246b;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f30138f);
        sb.append('=');
        sb.append(this.f30139g);
        if (this.f30145m) {
            if (this.f30140h == Long.MIN_VALUE) {
                m1246b = "; max-age=0";
            } else {
                sb.append("; expires=");
                m1246b = C7397c.m1246b(new Date(this.f30140h));
            }
            sb.append(m1246b);
        }
        if (!this.f30146n) {
            sb.append("; domain=");
            if (z) {
                sb.append(".");
            }
            sb.append(this.f30141i);
        }
        sb.append("; path=");
        sb.append(this.f30142j);
        if (this.f30143k) {
            sb.append("; secure");
        }
        if (this.f30144l) {
            sb.append("; httponly");
        }
        String sb2 = sb.toString();
        C7261l.m1864d(sb2, "toString()");
        return sb2;
    }

    /* renamed from: g */
    public final String m841g() {
        return this.f30139g;
    }

    @IgnoreJRERequirement
    public int hashCode() {
        return ((((((((((((((((527 + this.f30138f.hashCode()) * 31) + this.f30139g.hashCode()) * 31) + C5351a.m7652a(this.f30140h)) * 31) + this.f30141i.hashCode()) * 31) + this.f30142j.hashCode()) * 31) + C7529n.m832a(this.f30143k)) * 31) + C7529n.m832a(this.f30144l)) * 31) + C7529n.m832a(this.f30145m)) * 31) + C7529n.m832a(this.f30146n);
    }

    public String toString() {
        return m842f(false);
    }
}
