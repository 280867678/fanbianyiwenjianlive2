package p448h;

import com.arialyy.aria.core.inf.IOptionConstant;
import com.limit.cache.bean.C5326a;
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
import p423f.p426c0.C7082f;
import p423f.p426c0.C7095p;
import p423f.p426c0.C7096q;
import p423f.p427s.C7143l;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p448h.p449i0.C7312a;
import p448h.p449i0.C7313b;
import p448h.p449i0.p454g.C7370c;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;
import p485tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: h.m */
/* loaded from: classes2.dex */
public final class C7500m {

    /* renamed from: f */
    private final String f27289f;

    /* renamed from: g */
    private final String f27290g;

    /* renamed from: h */
    private final long f27291h;

    /* renamed from: i */
    private final String f27292i;

    /* renamed from: j */
    private final String f27293j;

    /* renamed from: k */
    private final boolean f27294k;

    /* renamed from: l */
    private final boolean f27295l;

    /* renamed from: m */
    private final boolean f27296m;

    /* renamed from: n */
    private final boolean f27297n;

    /* renamed from: e */
    public static final C7501a f27288e = new C7501a(null);

    /* renamed from: a */
    private static final Pattern f27284a = Pattern.compile("(\\d{2,4})[^\\d]*");

    /* renamed from: b */
    private static final Pattern f27285b = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");

    /* renamed from: c */
    private static final Pattern f27286c = Pattern.compile("(\\d{1,2})[^\\d]*");

    /* renamed from: d */
    private static final Pattern f27287d = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    /* renamed from: h.m$a */
    /* loaded from: classes2.dex */
    public static final class C7501a {
        private C7501a() {
        }

        public /* synthetic */ C7501a(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        private final int m31825a(String str, int i, int i2, boolean z) {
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
        private final boolean m31826b(String str, String str2) {
            boolean m30314l;
            if (C7234l.m30613a(str, str2)) {
                return true;
            }
            m30314l = C7095p.m30314l(str, str2, false, 2, null);
            return m30314l && str.charAt((str.length() - str2.length()) - 1) == '.' && !C7313b.m31004f(str);
        }

        /* renamed from: f */
        private final String m31827f(String str) {
            boolean m30314l;
            String m30358d0;
            m30314l = C7095p.m30314l(str, ".", false, 2, null);
            if (!m30314l) {
                m30358d0 = C7096q.m30358d0(str, ".");
                String m30976e = C7312a.m30976e(m30358d0);
                if (m30976e == null) {
                    throw new IllegalArgumentException();
                }
                return m30976e;
            }
            throw new IllegalArgumentException("Failed requirement.".toString());
        }

        /* renamed from: g */
        private final long m31828g(String str, int i, int i2) {
            int m30344P;
            int m31825a = m31825a(str, i, i2, false);
            Matcher matcher = C7500m.f27287d.matcher(str);
            int i3 = -1;
            int i4 = -1;
            int i5 = -1;
            int i6 = -1;
            int i7 = -1;
            int i8 = -1;
            while (m31825a < i2) {
                int m31825a2 = m31825a(str, m31825a + 1, i2, true);
                matcher.region(m31825a, m31825a2);
                if (i4 == -1 && matcher.usePattern(C7500m.f27287d).matches()) {
                    String group = matcher.group(1);
                    C7234l.m30616d(group, "matcher.group(1)");
                    i4 = Integer.parseInt(group);
                    String group2 = matcher.group(2);
                    C7234l.m30616d(group2, "matcher.group(2)");
                    i7 = Integer.parseInt(group2);
                    String group3 = matcher.group(3);
                    C7234l.m30616d(group3, "matcher.group(3)");
                    i8 = Integer.parseInt(group3);
                } else if (i5 == -1 && matcher.usePattern(C7500m.f27286c).matches()) {
                    String group4 = matcher.group(1);
                    C7234l.m30616d(group4, "matcher.group(1)");
                    i5 = Integer.parseInt(group4);
                } else if (i6 == -1 && matcher.usePattern(C7500m.f27285b).matches()) {
                    String group5 = matcher.group(1);
                    C7234l.m30616d(group5, "matcher.group(1)");
                    Locale locale = Locale.US;
                    C7234l.m30616d(locale, "Locale.US");
                    Objects.requireNonNull(group5, "null cannot be cast to non-null type java.lang.String");
                    String lowerCase = group5.toLowerCase(locale);
                    C7234l.m30616d(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                    String pattern = C7500m.f27285b.pattern();
                    C7234l.m30616d(pattern, "MONTH_PATTERN.pattern()");
                    m30344P = C7096q.m30344P(pattern, lowerCase, 0, false, 6, null);
                    i6 = m30344P / 4;
                } else if (i3 == -1 && matcher.usePattern(C7500m.f27284a).matches()) {
                    String group6 = matcher.group(1);
                    C7234l.m30616d(group6, "matcher.group(1)");
                    i3 = Integer.parseInt(group6);
                }
                m31825a = m31825a(str, m31825a2 + 1, i2, false);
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
                GregorianCalendar gregorianCalendar = new GregorianCalendar(C7313b.f26709f);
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
        private final long m31829h(String str) {
            boolean m30328z;
            try {
                long parseLong = Long.parseLong(str);
                if (parseLong > 0) {
                    return parseLong;
                }
                return Long.MIN_VALUE;
            } catch (NumberFormatException e) {
                if (!new C7082f("-?\\d+").mo24811a(str)) {
                    throw e;
                }
                m30328z = C7095p.m30328z(str, "-", false, 2, null);
                return m30328z ? Long.MIN_VALUE : Long.MAX_VALUE;
            }
        }

        /* renamed from: c */
        public final C7500m mo25825c(C7526w c7526w, String str) {
            C7234l.m30617e(c7526w, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
            C7234l.m30617e(str, "setCookie");
            return mo25826d(System.currentTimeMillis(), c7526w, str);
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
        public final C7500m mo25826d(long j, C7526w c7526w, String str) {
            long j2;
            String mo25893i;
            C7500m c7500m;
            String str2;
            String str3;
            int m30348T;
            String str4;
            boolean m30328z;
            boolean m30315m;
            boolean m30315m2;
            boolean m30315m3;
            boolean m30315m4;
            boolean m30315m5;
            boolean m30315m6;
            C7234l.m30617e(c7526w, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
            C7234l.m30617e(str, "setCookie");
            int m31013o = C7313b.m31013o(str, ';', 0, 0, 6, null);
            int m31013o2 = C7313b.m31013o(str, '=', 0, m31013o, 2, null);
            if (m31013o2 == m31013o) {
                return null;
            }
            String m30996T = C7313b.m30996T(str, 0, m31013o2, 1, null);
            if ((m30996T.length() == 0) || C7313b.m31020v(m30996T) != -1) {
                return null;
            }
            String m30995S = C7313b.m30995S(str, m31013o2 + 1, m31013o);
            if (C7313b.m31020v(m30995S) != -1) {
                return null;
            }
            int i = m31013o + 1;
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
                int m31011m = C7313b.m31011m(str, ';', i, length);
                int m31011m2 = C7313b.m31011m(str, '=', i, m31011m);
                String m30995S2 = C7313b.m30995S(str, i, m31011m2);
                String m30995S3 = m31011m2 < m31011m ? C7313b.m30995S(str, m31011m2 + 1, m31011m) : "";
                m30315m = C7095p.m30315m(m30995S2, "expires", true);
                if (m30315m) {
                    try {
                        j4 = m31828g(m30995S3, 0, m30995S3.length());
                    } catch (NumberFormatException | IllegalArgumentException unused) {
                    }
                } else {
                    m30315m2 = C7095p.m30315m(m30995S2, "max-age", true);
                    if (m30315m2) {
                        j3 = m31829h(m30995S3);
                    } else {
                        m30315m3 = C7095p.m30315m(m30995S2, "domain", true);
                        if (m30315m3) {
                            str5 = m31827f(m30995S3);
                            z4 = false;
                        } else {
                            m30315m4 = C7095p.m30315m(m30995S2, "path", true);
                            if (m30315m4) {
                                str6 = m30995S3;
                            } else {
                                m30315m5 = C7095p.m30315m(m30995S2, "secure", true);
                                if (m30315m5) {
                                    z = true;
                                } else {
                                    m30315m6 = C7095p.m30315m(m30995S2, "httponly", true);
                                    if (m30315m6) {
                                        z2 = true;
                                    }
                                }
                            }
                        }
                        i = m31011m + 1;
                    }
                }
                z3 = true;
                i = m31011m + 1;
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
                mo25893i = c7526w.mo25893i();
                if (str5 != null) {
                    str2 = mo25893i;
                    c7500m = null;
                } else if (!m31826b(mo25893i, str5)) {
                    return null;
                } else {
                    c7500m = null;
                    str2 = str5;
                }
                if (mo25893i.length() == str2.length() && PublicSuffixDatabase.f27872d.mo26416c().mo26415c(str2) == null) {
                    return c7500m;
                }
                String str7 = "/";
                str3 = str6;
                if (str3 != null) {
                    m30328z = C7095p.m30328z(str3, str7, false, 2, c7500m);
                    if (m30328z) {
                        str4 = str3;
                        return new C7500m(m30996T, m30995S, j2, str2, str4, z, z2, z3, z4, null);
                    }
                }
                String mo25887d = c7526w.mo25887d();
                m30348T = C7096q.m30348T(mo25887d, '/', 0, false, 6, null);
                if (m30348T != 0) {
                    Objects.requireNonNull(mo25887d, "null cannot be cast to non-null type java.lang.String");
                    str7 = mo25887d.substring(0, m30348T);
                    C7234l.m30616d(str7, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                }
                str4 = str7;
                return new C7500m(m30996T, m30995S, j2, str2, str4, z, z2, z3, z4, null);
            }
            j2 = j5;
            mo25893i = c7526w.mo25893i();
            if (str5 != null) {
            }
            if (mo25893i.length() == str2.length()) {
            }
            String str72 = "/";
            str3 = str6;
            if (str3 != null) {
            }
            String mo25887d2 = c7526w.mo25887d();
            m30348T = C7096q.m30348T(mo25887d2, '/', 0, false, 6, null);
            if (m30348T != 0) {
            }
            str4 = str72;
            return new C7500m(m30996T, m30995S, j2, str2, str4, z, z2, z3, z4, null);
        }

        /* renamed from: e */
        public final List<C7500m> mo25827e(C7526w c7526w, C7523v c7523v) {
            List<C7500m> m30485f;
            C7234l.m30617e(c7526w, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
            C7234l.m30617e(c7523v, IOptionConstant.headers);
            List<String> mo25869g = c7523v.mo25869g("Set-Cookie");
            int size = mo25869g.size();
            ArrayList arrayList = null;
            for (int i = 0; i < size; i++) {
                C7500m mo25825c = mo25825c(c7526w, mo25869g.get(i));
                if (mo25825c != null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(mo25825c);
                }
            }
            if (arrayList == null) {
                m30485f = C7143l.m30485f();
                return m30485f;
            }
            List<C7500m> unmodifiableList = Collections.unmodifiableList(arrayList);
            C7234l.m30616d(unmodifiableList, "Collections.unmodifiableList(cookies)");
            return unmodifiableList;
        }
    }

    private C7500m(String str, String str2, long j, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4) {
        this.f27289f = str;
        this.f27290g = str2;
        this.f27291h = j;
        this.f27292i = str3;
        this.f27293j = str4;
        this.f27294k = z;
        this.f27295l = z2;
        this.f27296m = z3;
        this.f27297n = z4;
    }

    public /* synthetic */ C7500m(String str, String str2, long j, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4, C7229g c7229g) {
        this(str, str2, j, str3, str4, z, z2, z3, z4);
    }

    /* renamed from: e */
    public final String mo25819e() {
        return this.f27289f;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C7500m) {
            C7500m c7500m = (C7500m) obj;
            if (C7234l.m30613a(c7500m.f27289f, this.f27289f) && C7234l.m30613a(c7500m.f27290g, this.f27290g) && c7500m.f27291h == this.f27291h && C7234l.m30613a(c7500m.f27292i, this.f27292i) && C7234l.m30613a(c7500m.f27293j, this.f27293j) && c7500m.f27294k == this.f27294k && c7500m.f27295l == this.f27295l && c7500m.f27296m == this.f27296m && c7500m.f27297n == this.f27297n) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public final String mo25821f(boolean z) {
        String m31288b;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f27289f);
        sb.append('=');
        sb.append(this.f27290g);
        if (this.f27296m) {
            if (this.f27291h == Long.MIN_VALUE) {
                m31288b = "; max-age=0";
            } else {
                sb.append("; expires=");
                m31288b = C7370c.m31288b(new Date(this.f27291h));
            }
            sb.append(m31288b);
        }
        if (!this.f27297n) {
            sb.append("; domain=");
            if (z) {
                sb.append(".");
            }
            sb.append(this.f27292i);
        }
        sb.append("; path=");
        sb.append(this.f27293j);
        if (this.f27294k) {
            sb.append("; secure");
        }
        if (this.f27295l) {
            sb.append("; httponly");
        }
        String sb2 = sb.toString();
        C7234l.m30616d(sb2, "toString()");
        return sb2;
    }

    /* renamed from: g */
    public final String mo25822g() {
        return this.f27290g;
    }

    @IgnoreJRERequirement
    public int hashCode() {
        return ((((((((((((((((527 + this.f27289f.hashCode()) * 31) + this.f27290g.hashCode()) * 31) + C5326a.m23657a(this.f27291h)) * 31) + this.f27292i.hashCode()) * 31) + this.f27293j.hashCode()) * 31) + C7502n.m31833a(this.f27294k)) * 31) + C7502n.m31833a(this.f27295l)) * 31) + C7502n.m31833a(this.f27296m)) * 31) + C7502n.m31833a(this.f27297n);
    }

    public String toString() {
        return mo25821f(false);
    }
}
