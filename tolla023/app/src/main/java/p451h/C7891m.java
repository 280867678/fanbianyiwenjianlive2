package p451h;

import com.arialyy.aria.core.inf.IOptionConstant;
import com.limit.cache.bean.C5444a;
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
import p426f.p429c0.C7451f;
import p426f.p429c0.C7464p;
import p426f.p429c0.C7465q;
import p426f.p430s.C7512l;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p451h.p452k0.C7686a;
import p451h.p452k0.C7687b;
import p451h.p452k0.p457g.C7745c;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: h.m */
/* loaded from: classes2.dex */
public final class C7891m {

    /* renamed from: f */
    private final String f31000f;

    /* renamed from: g */
    private final String f31001g;

    /* renamed from: h */
    private final long f31002h;

    /* renamed from: i */
    private final String f31003i;

    /* renamed from: j */
    private final String f31004j;

    /* renamed from: k */
    private final boolean f31005k;

    /* renamed from: l */
    private final boolean f31006l;

    /* renamed from: m */
    private final boolean f31007m;

    /* renamed from: n */
    private final boolean f31008n;

    /* renamed from: e */
    public static final C7892a f30999e = new C7892a(null);

    /* renamed from: a */
    private static final Pattern f30995a = Pattern.compile("(\\d{2,4})[^\\d]*");

    /* renamed from: b */
    private static final Pattern f30996b = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");

    /* renamed from: c */
    private static final Pattern f30997c = Pattern.compile("(\\d{1,2})[^\\d]*");

    /* renamed from: d */
    private static final Pattern f30998d = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    /* renamed from: h.m$a */
    /* loaded from: classes2.dex */
    public static final class C7892a {
        private C7892a() {
        }

        public /* synthetic */ C7892a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        private final int m888a(String str, int i, int i2, boolean z) {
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
        private final boolean m887b(String str, String str2) {
            boolean m2272l;
            if (C7603l.m1984a(str, str2)) {
                return true;
            }
            m2272l = C7464p.m2272l(str, str2, false, 2, null);
            return m2272l && str.charAt((str.length() - str2.length()) - 1) == '.' && !C7687b.m1612f(str);
        }

        /* renamed from: f */
        private final String m883f(String str) {
            boolean m2272l;
            String m2228e0;
            m2272l = C7464p.m2272l(str, ".", false, 2, null);
            if (!m2272l) {
                m2228e0 = C7465q.m2228e0(str, ".");
                String m1642e = C7686a.m1642e(m2228e0);
                if (m1642e == null) {
                    throw new IllegalArgumentException();
                }
                return m1642e;
            }
            throw new IllegalArgumentException("Failed requirement.".toString());
        }

        /* renamed from: g */
        private final long m882g(String str, int i, int i2) {
            int m2242Q;
            int m888a = m888a(str, i, i2, false);
            Matcher matcher = C7891m.f30998d.matcher(str);
            int i3 = -1;
            int i4 = -1;
            int i5 = -1;
            int i6 = -1;
            int i7 = -1;
            int i8 = -1;
            while (m888a < i2) {
                int m888a2 = m888a(str, m888a + 1, i2, true);
                matcher.region(m888a, m888a2);
                if (i4 == -1 && matcher.usePattern(C7891m.f30998d).matches()) {
                    String group = matcher.group(1);
                    C7603l.m1981d(group, "matcher.group(1)");
                    i4 = Integer.parseInt(group);
                    String group2 = matcher.group(2);
                    C7603l.m1981d(group2, "matcher.group(2)");
                    i7 = Integer.parseInt(group2);
                    String group3 = matcher.group(3);
                    C7603l.m1981d(group3, "matcher.group(3)");
                    i8 = Integer.parseInt(group3);
                } else if (i5 == -1 && matcher.usePattern(C7891m.f30997c).matches()) {
                    String group4 = matcher.group(1);
                    C7603l.m1981d(group4, "matcher.group(1)");
                    i5 = Integer.parseInt(group4);
                } else if (i6 == -1 && matcher.usePattern(C7891m.f30996b).matches()) {
                    String group5 = matcher.group(1);
                    C7603l.m1981d(group5, "matcher.group(1)");
                    Locale locale = Locale.US;
                    C7603l.m1981d(locale, "Locale.US");
                    Objects.requireNonNull(group5, "null cannot be cast to non-null type java.lang.String");
                    String lowerCase = group5.toLowerCase(locale);
                    C7603l.m1981d(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                    String pattern = C7891m.f30996b.pattern();
                    C7603l.m1981d(pattern, "MONTH_PATTERN.pattern()");
                    m2242Q = C7465q.m2242Q(pattern, lowerCase, 0, false, 6, null);
                    i6 = m2242Q / 4;
                } else if (i3 == -1 && matcher.usePattern(C7891m.f30995a).matches()) {
                    String group6 = matcher.group(1);
                    C7603l.m1981d(group6, "matcher.group(1)");
                    i3 = Integer.parseInt(group6);
                }
                m888a = m888a(str, m888a2 + 1, i2, false);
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
                GregorianCalendar gregorianCalendar = new GregorianCalendar(C7687b.f30318f);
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
        private final long m881h(String str) {
            boolean m2274A;
            try {
                long parseLong = Long.parseLong(str);
                if (parseLong > 0) {
                    return parseLong;
                }
                return Long.MIN_VALUE;
            } catch (NumberFormatException e) {
                if (!new C7451f("-?\\d+").m2319a(str)) {
                    throw e;
                }
                m2274A = C7464p.m2274A(str, "-", false, 2, null);
                return m2274A ? Long.MIN_VALUE : Long.MAX_VALUE;
            }
        }

        /* renamed from: c */
        public final C7891m m886c(C7917w c7917w, String str) {
            C7603l.m1980e(c7917w, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
            C7603l.m1980e(str, "setCookie");
            return m885d(System.currentTimeMillis(), c7917w, str);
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
        public final C7891m m885d(long j, C7917w c7917w, String str) {
            long j2;
            String m818i;
            C7891m c7891m;
            String str2;
            String str3;
            int m2238U;
            String str4;
            boolean m2274A;
            boolean m2271m;
            boolean m2271m2;
            boolean m2271m3;
            boolean m2271m4;
            boolean m2271m5;
            boolean m2271m6;
            C7603l.m1980e(c7917w, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
            C7603l.m1980e(str, "setCookie");
            int m1603o = C7687b.m1603o(str, ';', 0, 0, 6, null);
            int m1603o2 = C7687b.m1603o(str, '=', 0, m1603o, 2, null);
            if (m1603o2 == m1603o) {
                return null;
            }
            String m1620V = C7687b.m1620V(str, 0, m1603o2, 1, null);
            if ((m1620V.length() == 0) || C7687b.m1596v(m1620V) != -1) {
                return null;
            }
            String m1621U = C7687b.m1621U(str, m1603o2 + 1, m1603o);
            if (C7687b.m1596v(m1621U) != -1) {
                return null;
            }
            int i = m1603o + 1;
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
                int m1605m = C7687b.m1605m(str, ';', i, length);
                int m1605m2 = C7687b.m1605m(str, '=', i, m1605m);
                String m1621U2 = C7687b.m1621U(str, i, m1605m2);
                String m1621U3 = m1605m2 < m1605m ? C7687b.m1621U(str, m1605m2 + 1, m1605m) : "";
                m2271m = C7464p.m2271m(m1621U2, "expires", true);
                if (m2271m) {
                    try {
                        j4 = m882g(m1621U3, 0, m1621U3.length());
                    } catch (NumberFormatException | IllegalArgumentException unused) {
                    }
                } else {
                    m2271m2 = C7464p.m2271m(m1621U2, "max-age", true);
                    if (m2271m2) {
                        j3 = m881h(m1621U3);
                    } else {
                        m2271m3 = C7464p.m2271m(m1621U2, "domain", true);
                        if (m2271m3) {
                            str5 = m883f(m1621U3);
                            z4 = false;
                        } else {
                            m2271m4 = C7464p.m2271m(m1621U2, "path", true);
                            if (m2271m4) {
                                str6 = m1621U3;
                            } else {
                                m2271m5 = C7464p.m2271m(m1621U2, "secure", true);
                                if (m2271m5) {
                                    z = true;
                                } else {
                                    m2271m6 = C7464p.m2271m(m1621U2, "httponly", true);
                                    if (m2271m6) {
                                        z2 = true;
                                    }
                                }
                            }
                        }
                        i = m1605m + 1;
                    }
                }
                z3 = true;
                i = m1605m + 1;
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
                m818i = c7917w.m818i();
                if (str5 != null) {
                    str2 = m818i;
                    c7891m = null;
                } else if (!m887b(m818i, str5)) {
                    return null;
                } else {
                    c7891m = null;
                    str2 = str5;
                }
                if (m818i.length() == str2.length() && PublicSuffixDatabase.f31619d.m180c().m186c(str2) == null) {
                    return c7891m;
                }
                String str7 = "/";
                str3 = str6;
                if (str3 != null) {
                    m2274A = C7464p.m2274A(str3, str7, false, 2, c7891m);
                    if (m2274A) {
                        str4 = str3;
                        return new C7891m(m1620V, m1621U, j2, str2, str4, z, z2, z3, z4, null);
                    }
                }
                String m823d = c7917w.m823d();
                m2238U = C7465q.m2238U(m823d, '/', 0, false, 6, null);
                if (m2238U != 0) {
                    Objects.requireNonNull(m823d, "null cannot be cast to non-null type java.lang.String");
                    str7 = m823d.substring(0, m2238U);
                    C7603l.m1981d(str7, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                }
                str4 = str7;
                return new C7891m(m1620V, m1621U, j2, str2, str4, z, z2, z3, z4, null);
            }
            j2 = j5;
            m818i = c7917w.m818i();
            if (str5 != null) {
            }
            if (m818i.length() == str2.length()) {
            }
            String str72 = "/";
            str3 = str6;
            if (str3 != null) {
            }
            String m823d2 = c7917w.m823d();
            m2238U = C7465q.m2238U(m823d2, '/', 0, false, 6, null);
            if (m2238U != 0) {
            }
            str4 = str72;
            return new C7891m(m1620V, m1621U, j2, str2, str4, z, z2, z3, z4, null);
        }

        /* renamed from: e */
        public final List<C7891m> m884e(C7917w c7917w, C7914v c7914v) {
            List<C7891m> m2100g;
            C7603l.m1980e(c7917w, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
            C7603l.m1980e(c7914v, IOptionConstant.headers);
            List<String> m844g = c7914v.m844g("Set-Cookie");
            int size = m844g.size();
            ArrayList arrayList = null;
            for (int i = 0; i < size; i++) {
                C7891m m886c = m886c(c7917w, m844g.get(i));
                if (m886c != null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(m886c);
                }
            }
            if (arrayList == null) {
                m2100g = C7512l.m2100g();
                return m2100g;
            }
            List<C7891m> unmodifiableList = Collections.unmodifiableList(arrayList);
            C7603l.m1981d(unmodifiableList, "Collections.unmodifiableList(cookies)");
            return unmodifiableList;
        }
    }

    private C7891m(String str, String str2, long j, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4) {
        this.f31000f = str;
        this.f31001g = str2;
        this.f31002h = j;
        this.f31003i = str3;
        this.f31004j = str4;
        this.f31005k = z;
        this.f31006l = z2;
        this.f31007m = z3;
        this.f31008n = z4;
    }

    public /* synthetic */ C7891m(String str, String str2, long j, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4, C7598g c7598g) {
        this(str, str2, j, str3, str4, z, z2, z3, z4);
    }

    /* renamed from: e */
    public final String m891e() {
        return this.f31000f;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C7891m) {
            C7891m c7891m = (C7891m) obj;
            if (C7603l.m1984a(c7891m.f31000f, this.f31000f) && C7603l.m1984a(c7891m.f31001g, this.f31001g) && c7891m.f31002h == this.f31002h && C7603l.m1984a(c7891m.f31003i, this.f31003i) && C7603l.m1984a(c7891m.f31004j, this.f31004j) && c7891m.f31005k == this.f31005k && c7891m.f31006l == this.f31006l && c7891m.f31007m == this.f31007m && c7891m.f31008n == this.f31008n) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public final String m890f(boolean z) {
        String m1345b;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f31000f);
        sb.append('=');
        sb.append(this.f31001g);
        if (this.f31007m) {
            if (this.f31002h == Long.MIN_VALUE) {
                m1345b = "; max-age=0";
            } else {
                sb.append("; expires=");
                m1345b = C7745c.m1345b(new Date(this.f31002h));
            }
            sb.append(m1345b);
        }
        if (!this.f31008n) {
            sb.append("; domain=");
            if (z) {
                sb.append(".");
            }
            sb.append(this.f31003i);
        }
        sb.append("; path=");
        sb.append(this.f31004j);
        if (this.f31005k) {
            sb.append("; secure");
        }
        if (this.f31006l) {
            sb.append("; httponly");
        }
        String sb2 = sb.toString();
        C7603l.m1981d(sb2, "toString()");
        return sb2;
    }

    /* renamed from: g */
    public final String m889g() {
        return this.f31001g;
    }

    @IgnoreJRERequirement
    public int hashCode() {
        return ((((((((((((((((527 + this.f31000f.hashCode()) * 31) + this.f31001g.hashCode()) * 31) + C5444a.m8468a(this.f31002h)) * 31) + this.f31003i.hashCode()) * 31) + this.f31004j.hashCode()) * 31) + C7893n.m880a(this.f31005k)) * 31) + C7893n.m880a(this.f31006l)) * 31) + C7893n.m880a(this.f31007m)) * 31) + C7893n.m880a(this.f31008n);
    }

    public String toString() {
        return m890f(false);
    }
}
