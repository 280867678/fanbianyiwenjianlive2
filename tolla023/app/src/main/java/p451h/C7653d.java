package p451h;

import com.arialyy.aria.core.inf.IOptionConstant;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import p426f.p429c0.C7464p;
import p426f.p429c0.C7465q;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p451h.p452k0.C7687b;

/* renamed from: h.d */
/* loaded from: classes2.dex */
public final class C7653d {

    /* renamed from: d */
    private final boolean f30109d;

    /* renamed from: e */
    private final boolean f30110e;

    /* renamed from: f */
    private final int f30111f;

    /* renamed from: g */
    private final int f30112g;

    /* renamed from: h */
    private final boolean f30113h;

    /* renamed from: i */
    private final boolean f30114i;

    /* renamed from: j */
    private final boolean f30115j;

    /* renamed from: k */
    private final int f30116k;

    /* renamed from: l */
    private final int f30117l;

    /* renamed from: m */
    private final boolean f30118m;

    /* renamed from: n */
    private final boolean f30119n;

    /* renamed from: o */
    private final boolean f30120o;

    /* renamed from: p */
    private String f30121p;

    /* renamed from: c */
    public static final C7655b f30108c = new C7655b(null);

    /* renamed from: a */
    public static final C7653d f30106a = new C7654a().m1754d().m1757a();

    /* renamed from: b */
    public static final C7653d f30107b = new C7654a().m1753e().m1755c(SubsamplingScaleImageView.TILE_SIZE_AUTO, TimeUnit.SECONDS).m1757a();

    /* renamed from: h.d$a */
    /* loaded from: classes2.dex */
    public static final class C7654a {

        /* renamed from: a */
        private boolean f30122a;

        /* renamed from: b */
        private boolean f30123b;

        /* renamed from: c */
        private int f30124c = -1;

        /* renamed from: d */
        private int f30125d = -1;

        /* renamed from: e */
        private int f30126e = -1;

        /* renamed from: f */
        private boolean f30127f;

        /* renamed from: g */
        private boolean f30128g;

        /* renamed from: h */
        private boolean f30129h;

        /* renamed from: b */
        private final int m1756b(long j) {
            return j > ((long) SubsamplingScaleImageView.TILE_SIZE_AUTO) ? SubsamplingScaleImageView.TILE_SIZE_AUTO : (int) j;
        }

        /* renamed from: a */
        public final C7653d m1757a() {
            return new C7653d(this.f30122a, this.f30123b, this.f30124c, -1, false, false, false, this.f30125d, this.f30126e, this.f30127f, this.f30128g, this.f30129h, null, null);
        }

        /* renamed from: c */
        public final C7654a m1755c(int i, TimeUnit timeUnit) {
            C7603l.m1980e(timeUnit, "timeUnit");
            if (i >= 0) {
                this.f30125d = m1756b(timeUnit.toSeconds(i));
                return this;
            }
            throw new IllegalArgumentException(("maxStale < 0: " + i).toString());
        }

        /* renamed from: d */
        public final C7654a m1754d() {
            this.f30122a = true;
            return this;
        }

        /* renamed from: e */
        public final C7654a m1753e() {
            this.f30127f = true;
            return this;
        }
    }

    /* renamed from: h.d$b */
    /* loaded from: classes2.dex */
    public static final class C7655b {
        private C7655b() {
        }

        public /* synthetic */ C7655b(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        private final int m1752a(String str, String str2, int i) {
            boolean m2254E;
            int length = str.length();
            while (i < length) {
                m2254E = C7465q.m2254E(str2, str.charAt(i), false, 2, null);
                if (m2254E) {
                    return i;
                }
                i++;
            }
            return str.length();
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x004a  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x00d9  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x00dd  */
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final C7653d m1751b(C7914v c7914v) {
            boolean m2271m;
            boolean m2271m2;
            int i;
            int i2;
            CharSequence m2212u0;
            boolean z;
            int i3;
            String str;
            boolean m2271m3;
            boolean m2271m4;
            boolean m2271m5;
            boolean m2271m6;
            boolean m2271m7;
            boolean m2271m8;
            boolean m2271m9;
            boolean m2271m10;
            boolean m2271m11;
            boolean m2271m12;
            boolean m2271m13;
            boolean m2271m14;
            CharSequence m2212u02;
            int m2243P;
            C7914v c7914v2 = c7914v;
            C7603l.m1980e(c7914v2, IOptionConstant.headers);
            int size = c7914v.size();
            boolean z2 = true;
            int i4 = 0;
            boolean z3 = true;
            String str2 = null;
            boolean z4 = false;
            boolean z5 = false;
            int i5 = -1;
            int i6 = -1;
            boolean z6 = false;
            boolean z7 = false;
            boolean z8 = false;
            int i7 = -1;
            int i8 = -1;
            boolean z9 = false;
            boolean z10 = false;
            boolean z11 = false;
            while (i4 < size) {
                String m848c = c7914v2.m848c(i4);
                String m845f = c7914v2.m845f(i4);
                m2271m = C7464p.m2271m(m848c, "Cache-Control", z2);
                if (!m2271m) {
                    m2271m2 = C7464p.m2271m(m848c, "Pragma", z2);
                    if (!m2271m2) {
                        i = size;
                        i4++;
                        c7914v2 = c7914v;
                        size = i;
                    }
                } else if (str2 == null) {
                    str2 = m845f;
                    i2 = 0;
                    while (i2 < m845f.length()) {
                        int m1752a = m1752a(m845f, "=,;", i2);
                        String substring = m845f.substring(i2, m1752a);
                        C7603l.m1981d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                        Objects.requireNonNull(substring, "null cannot be cast to non-null type kotlin.CharSequence");
                        m2212u0 = C7465q.m2212u0(substring);
                        String obj = m2212u0.toString();
                        int i9 = size;
                        if (m1752a != m845f.length()) {
                            z = z3;
                            if (m845f.charAt(m1752a) != ',' && m845f.charAt(m1752a) != ';') {
                                int m1641A = C7687b.m1641A(m845f, m1752a + 1);
                                if (m1641A >= m845f.length() || m845f.charAt(m1641A) != '\"') {
                                    i3 = m1752a(m845f, ",;", m1641A);
                                    String substring2 = m845f.substring(m1641A, i3);
                                    C7603l.m1981d(substring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                                    Objects.requireNonNull(substring2, "null cannot be cast to non-null type kotlin.CharSequence");
                                    m2212u02 = C7465q.m2212u0(substring2);
                                    str = m2212u02.toString();
                                } else {
                                    int i10 = m1641A + 1;
                                    m2243P = C7465q.m2243P(m845f, '\"', i10, false, 4, null);
                                    str = m845f.substring(i10, m2243P);
                                    C7603l.m1981d(str, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                                    i3 = m2243P + 1;
                                }
                                z2 = true;
                                m2271m3 = C7464p.m2271m("no-cache", obj, true);
                                if (!m2271m3) {
                                    z4 = true;
                                } else {
                                    m2271m4 = C7464p.m2271m("no-store", obj, true);
                                    if (m2271m4) {
                                        z5 = true;
                                    } else {
                                        m2271m5 = C7464p.m2271m("max-age", obj, true);
                                        if (m2271m5) {
                                            i5 = C7687b.m1622T(str, -1);
                                        } else {
                                            m2271m6 = C7464p.m2271m("s-maxage", obj, true);
                                            if (m2271m6) {
                                                i6 = C7687b.m1622T(str, -1);
                                            } else {
                                                m2271m7 = C7464p.m2271m("private", obj, true);
                                                if (m2271m7) {
                                                    z6 = true;
                                                } else {
                                                    m2271m8 = C7464p.m2271m("public", obj, true);
                                                    if (m2271m8) {
                                                        z7 = true;
                                                    } else {
                                                        m2271m9 = C7464p.m2271m("must-revalidate", obj, true);
                                                        if (m2271m9) {
                                                            z8 = true;
                                                        } else {
                                                            m2271m10 = C7464p.m2271m("max-stale", obj, true);
                                                            if (m2271m10) {
                                                                i7 = C7687b.m1622T(str, SubsamplingScaleImageView.TILE_SIZE_AUTO);
                                                            } else {
                                                                m2271m11 = C7464p.m2271m("min-fresh", obj, true);
                                                                if (m2271m11) {
                                                                    i8 = C7687b.m1622T(str, -1);
                                                                } else {
                                                                    m2271m12 = C7464p.m2271m("only-if-cached", obj, true);
                                                                    if (m2271m12) {
                                                                        z9 = true;
                                                                    } else {
                                                                        m2271m13 = C7464p.m2271m("no-transform", obj, true);
                                                                        if (m2271m13) {
                                                                            z10 = true;
                                                                        } else {
                                                                            m2271m14 = C7464p.m2271m("immutable", obj, true);
                                                                            if (m2271m14) {
                                                                                z11 = true;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                i2 = i3;
                                size = i9;
                                z3 = z;
                            }
                        } else {
                            z = z3;
                        }
                        i3 = m1752a + 1;
                        str = null;
                        z2 = true;
                        m2271m3 = C7464p.m2271m("no-cache", obj, true);
                        if (!m2271m3) {
                        }
                        i2 = i3;
                        size = i9;
                        z3 = z;
                    }
                    i = size;
                    i4++;
                    c7914v2 = c7914v;
                    size = i;
                }
                z3 = false;
                i2 = 0;
                while (i2 < m845f.length()) {
                }
                i = size;
                i4++;
                c7914v2 = c7914v;
                size = i;
            }
            return new C7653d(z4, z5, i5, i6, z6, z7, z8, i7, i8, z9, z10, z11, !z3 ? null : str2, null);
        }
    }

    private C7653d(boolean z, boolean z2, int i, int i2, boolean z3, boolean z4, boolean z5, int i3, int i4, boolean z6, boolean z7, boolean z8, String str) {
        this.f30109d = z;
        this.f30110e = z2;
        this.f30111f = i;
        this.f30112g = i2;
        this.f30113h = z3;
        this.f30114i = z4;
        this.f30115j = z5;
        this.f30116k = i3;
        this.f30117l = i4;
        this.f30118m = z6;
        this.f30119n = z7;
        this.f30120o = z8;
        this.f30121p = str;
    }

    public /* synthetic */ C7653d(boolean z, boolean z2, int i, int i2, boolean z3, boolean z4, boolean z5, int i3, int i4, boolean z6, boolean z7, boolean z8, String str, C7598g c7598g) {
        this(z, z2, i, i2, z3, z4, z5, i3, i4, z6, z7, z8, str);
    }

    /* renamed from: a */
    public final boolean m1766a() {
        return this.f30113h;
    }

    /* renamed from: b */
    public final boolean m1765b() {
        return this.f30114i;
    }

    /* renamed from: c */
    public final int m1764c() {
        return this.f30111f;
    }

    /* renamed from: d */
    public final int m1763d() {
        return this.f30116k;
    }

    /* renamed from: e */
    public final int m1762e() {
        return this.f30117l;
    }

    /* renamed from: f */
    public final boolean m1761f() {
        return this.f30115j;
    }

    /* renamed from: g */
    public final boolean m1760g() {
        return this.f30109d;
    }

    /* renamed from: h */
    public final boolean m1759h() {
        return this.f30110e;
    }

    /* renamed from: i */
    public final boolean m1758i() {
        return this.f30118m;
    }

    public String toString() {
        String str = this.f30121p;
        if (str == null) {
            StringBuilder sb = new StringBuilder();
            if (this.f30109d) {
                sb.append("no-cache, ");
            }
            if (this.f30110e) {
                sb.append("no-store, ");
            }
            if (this.f30111f != -1) {
                sb.append("max-age=");
                sb.append(this.f30111f);
                sb.append(", ");
            }
            if (this.f30112g != -1) {
                sb.append("s-maxage=");
                sb.append(this.f30112g);
                sb.append(", ");
            }
            if (this.f30113h) {
                sb.append("private, ");
            }
            if (this.f30114i) {
                sb.append("public, ");
            }
            if (this.f30115j) {
                sb.append("must-revalidate, ");
            }
            if (this.f30116k != -1) {
                sb.append("max-stale=");
                sb.append(this.f30116k);
                sb.append(", ");
            }
            if (this.f30117l != -1) {
                sb.append("min-fresh=");
                sb.append(this.f30117l);
                sb.append(", ");
            }
            if (this.f30118m) {
                sb.append("only-if-cached, ");
            }
            if (this.f30119n) {
                sb.append("no-transform, ");
            }
            if (this.f30120o) {
                sb.append("immutable, ");
            }
            if (sb.length() == 0) {
                return "";
            }
            sb.delete(sb.length() - 2, sb.length());
            String sb2 = sb.toString();
            C7603l.m1981d(sb2, "StringBuilder().apply(builderAction).toString()");
            this.f30121p = sb2;
            return sb2;
        }
        return str;
    }
}
