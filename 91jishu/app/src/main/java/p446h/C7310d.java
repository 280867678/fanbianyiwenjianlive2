package p446h;

import com.arialyy.aria.core.inf.IOptionConstant;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import p421f.p424c0.C7122p;
import p421f.p424c0.C7123q;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import p446h.p447i0.C7340b;

/* renamed from: h.d */
/* loaded from: classes2.dex */
public final class C7310d {

    /* renamed from: d */
    private final boolean f29350d;

    /* renamed from: e */
    private final boolean f29351e;

    /* renamed from: f */
    private final int f29352f;

    /* renamed from: g */
    private final int f29353g;

    /* renamed from: h */
    private final boolean f29354h;

    /* renamed from: i */
    private final boolean f29355i;

    /* renamed from: j */
    private final boolean f29356j;

    /* renamed from: k */
    private final int f29357k;

    /* renamed from: l */
    private final int f29358l;

    /* renamed from: m */
    private final boolean f29359m;

    /* renamed from: n */
    private final boolean f29360n;

    /* renamed from: o */
    private final boolean f29361o;

    /* renamed from: p */
    private String f29362p;

    /* renamed from: c */
    public static final C7312b f29349c = new C7312b(null);

    /* renamed from: a */
    public static final C7310d f29347a = new C7311a().m1640d().m1643a();

    /* renamed from: b */
    public static final C7310d f29348b = new C7311a().m1639e().m1641c(SubsamplingScaleImageView.TILE_SIZE_AUTO, TimeUnit.SECONDS).m1643a();

    /* renamed from: h.d$a */
    /* loaded from: classes2.dex */
    public static final class C7311a {

        /* renamed from: a */
        private boolean f29363a;

        /* renamed from: b */
        private boolean f29364b;

        /* renamed from: c */
        private int f29365c = -1;

        /* renamed from: d */
        private int f29366d = -1;

        /* renamed from: e */
        private int f29367e = -1;

        /* renamed from: f */
        private boolean f29368f;

        /* renamed from: g */
        private boolean f29369g;

        /* renamed from: h */
        private boolean f29370h;

        /* renamed from: b */
        private final int m1642b(long j) {
            return j > ((long) SubsamplingScaleImageView.TILE_SIZE_AUTO) ? SubsamplingScaleImageView.TILE_SIZE_AUTO : (int) j;
        }

        /* renamed from: a */
        public final C7310d m1643a() {
            return new C7310d(this.f29363a, this.f29364b, this.f29365c, -1, false, false, false, this.f29366d, this.f29367e, this.f29368f, this.f29369g, this.f29370h, null, null);
        }

        /* renamed from: c */
        public final C7311a m1641c(int i, TimeUnit timeUnit) {
            C7261l.m1863e(timeUnit, "timeUnit");
            if (i >= 0) {
                this.f29366d = m1642b(timeUnit.toSeconds(i));
                return this;
            }
            throw new IllegalArgumentException(("maxStale < 0: " + i).toString());
        }

        /* renamed from: d */
        public final C7311a m1640d() {
            this.f29363a = true;
            return this;
        }

        /* renamed from: e */
        public final C7311a m1639e() {
            this.f29368f = true;
            return this;
        }
    }

    /* renamed from: h.d$b */
    /* loaded from: classes2.dex */
    public static final class C7312b {
        private C7312b() {
        }

        public /* synthetic */ C7312b(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        private final int m1638a(String str, String str2, int i) {
            boolean m2128D;
            int length = str.length();
            while (i < length) {
                m2128D = C7123q.m2128D(str2, str.charAt(i), false, 2, null);
                if (m2128D) {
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
        public final C7310d m1637b(C7550v c7550v) {
            boolean m2145m;
            boolean m2145m2;
            int i;
            int i2;
            CharSequence m2088r0;
            boolean z;
            int i3;
            String str;
            boolean m2145m3;
            boolean m2145m4;
            boolean m2145m5;
            boolean m2145m6;
            boolean m2145m7;
            boolean m2145m8;
            boolean m2145m9;
            boolean m2145m10;
            boolean m2145m11;
            boolean m2145m12;
            boolean m2145m13;
            boolean m2145m14;
            CharSequence m2088r02;
            int m2117O;
            C7550v c7550v2 = c7550v;
            C7261l.m1863e(c7550v2, IOptionConstant.headers);
            int size = c7550v.size();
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
                String m800c = c7550v2.m800c(i4);
                String m797f = c7550v2.m797f(i4);
                m2145m = C7122p.m2145m(m800c, "Cache-Control", z2);
                if (!m2145m) {
                    m2145m2 = C7122p.m2145m(m800c, "Pragma", z2);
                    if (!m2145m2) {
                        i = size;
                        i4++;
                        c7550v2 = c7550v;
                        size = i;
                    }
                } else if (str2 == null) {
                    str2 = m797f;
                    i2 = 0;
                    while (i2 < m797f.length()) {
                        int m1638a = m1638a(m797f, "=,;", i2);
                        String substring = m797f.substring(i2, m1638a);
                        C7261l.m1864d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                        Objects.requireNonNull(substring, "null cannot be cast to non-null type kotlin.CharSequence");
                        m2088r0 = C7123q.m2088r0(substring);
                        String obj = m2088r0.toString();
                        int i9 = size;
                        if (m1638a != m797f.length()) {
                            z = z3;
                            if (m797f.charAt(m1638a) != ',' && m797f.charAt(m1638a) != ';') {
                                int m1537A = C7340b.m1537A(m797f, m1638a + 1);
                                if (m1537A >= m797f.length() || m797f.charAt(m1537A) != '\"') {
                                    i3 = m1638a(m797f, ",;", m1537A);
                                    String substring2 = m797f.substring(m1537A, i3);
                                    C7261l.m1864d(substring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                                    Objects.requireNonNull(substring2, "null cannot be cast to non-null type kotlin.CharSequence");
                                    m2088r02 = C7123q.m2088r0(substring2);
                                    str = m2088r02.toString();
                                } else {
                                    int i10 = m1537A + 1;
                                    m2117O = C7123q.m2117O(m797f, '\"', i10, false, 4, null);
                                    str = m797f.substring(i10, m2117O);
                                    C7261l.m1864d(str, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                                    i3 = m2117O + 1;
                                }
                                z2 = true;
                                m2145m3 = C7122p.m2145m("no-cache", obj, true);
                                if (!m2145m3) {
                                    z4 = true;
                                } else {
                                    m2145m4 = C7122p.m2145m("no-store", obj, true);
                                    if (m2145m4) {
                                        z5 = true;
                                    } else {
                                        m2145m5 = C7122p.m2145m("max-age", obj, true);
                                        if (m2145m5) {
                                            i5 = C7340b.m1520R(str, -1);
                                        } else {
                                            m2145m6 = C7122p.m2145m("s-maxage", obj, true);
                                            if (m2145m6) {
                                                i6 = C7340b.m1520R(str, -1);
                                            } else {
                                                m2145m7 = C7122p.m2145m("private", obj, true);
                                                if (m2145m7) {
                                                    z6 = true;
                                                } else {
                                                    m2145m8 = C7122p.m2145m("public", obj, true);
                                                    if (m2145m8) {
                                                        z7 = true;
                                                    } else {
                                                        m2145m9 = C7122p.m2145m("must-revalidate", obj, true);
                                                        if (m2145m9) {
                                                            z8 = true;
                                                        } else {
                                                            m2145m10 = C7122p.m2145m("max-stale", obj, true);
                                                            if (m2145m10) {
                                                                i7 = C7340b.m1520R(str, SubsamplingScaleImageView.TILE_SIZE_AUTO);
                                                            } else {
                                                                m2145m11 = C7122p.m2145m("min-fresh", obj, true);
                                                                if (m2145m11) {
                                                                    i8 = C7340b.m1520R(str, -1);
                                                                } else {
                                                                    m2145m12 = C7122p.m2145m("only-if-cached", obj, true);
                                                                    if (m2145m12) {
                                                                        z9 = true;
                                                                    } else {
                                                                        m2145m13 = C7122p.m2145m("no-transform", obj, true);
                                                                        if (m2145m13) {
                                                                            z10 = true;
                                                                        } else {
                                                                            m2145m14 = C7122p.m2145m("immutable", obj, true);
                                                                            if (m2145m14) {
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
                        i3 = m1638a + 1;
                        str = null;
                        z2 = true;
                        m2145m3 = C7122p.m2145m("no-cache", obj, true);
                        if (!m2145m3) {
                        }
                        i2 = i3;
                        size = i9;
                        z3 = z;
                    }
                    i = size;
                    i4++;
                    c7550v2 = c7550v;
                    size = i;
                }
                z3 = false;
                i2 = 0;
                while (i2 < m797f.length()) {
                }
                i = size;
                i4++;
                c7550v2 = c7550v;
                size = i;
            }
            return new C7310d(z4, z5, i5, i6, z6, z7, z8, i7, i8, z9, z10, z11, !z3 ? null : str2, null);
        }
    }

    private C7310d(boolean z, boolean z2, int i, int i2, boolean z3, boolean z4, boolean z5, int i3, int i4, boolean z6, boolean z7, boolean z8, String str) {
        this.f29350d = z;
        this.f29351e = z2;
        this.f29352f = i;
        this.f29353g = i2;
        this.f29354h = z3;
        this.f29355i = z4;
        this.f29356j = z5;
        this.f29357k = i3;
        this.f29358l = i4;
        this.f29359m = z6;
        this.f29360n = z7;
        this.f29361o = z8;
        this.f29362p = str;
    }

    public /* synthetic */ C7310d(boolean z, boolean z2, int i, int i2, boolean z3, boolean z4, boolean z5, int i3, int i4, boolean z6, boolean z7, boolean z8, String str, C7256g c7256g) {
        this(z, z2, i, i2, z3, z4, z5, i3, i4, z6, z7, z8, str);
    }

    /* renamed from: a */
    public final boolean m1652a() {
        return this.f29354h;
    }

    /* renamed from: b */
    public final boolean m1651b() {
        return this.f29355i;
    }

    /* renamed from: c */
    public final int m1650c() {
        return this.f29352f;
    }

    /* renamed from: d */
    public final int m1649d() {
        return this.f29357k;
    }

    /* renamed from: e */
    public final int m1648e() {
        return this.f29358l;
    }

    /* renamed from: f */
    public final boolean m1647f() {
        return this.f29356j;
    }

    /* renamed from: g */
    public final boolean m1646g() {
        return this.f29350d;
    }

    /* renamed from: h */
    public final boolean m1645h() {
        return this.f29351e;
    }

    /* renamed from: i */
    public final boolean m1644i() {
        return this.f29359m;
    }

    public String toString() {
        String str = this.f29362p;
        if (str == null) {
            StringBuilder sb = new StringBuilder();
            if (this.f29350d) {
                sb.append("no-cache, ");
            }
            if (this.f29351e) {
                sb.append("no-store, ");
            }
            if (this.f29352f != -1) {
                sb.append("max-age=");
                sb.append(this.f29352f);
                sb.append(", ");
            }
            if (this.f29353g != -1) {
                sb.append("s-maxage=");
                sb.append(this.f29353g);
                sb.append(", ");
            }
            if (this.f29354h) {
                sb.append("private, ");
            }
            if (this.f29355i) {
                sb.append("public, ");
            }
            if (this.f29356j) {
                sb.append("must-revalidate, ");
            }
            if (this.f29357k != -1) {
                sb.append("max-stale=");
                sb.append(this.f29357k);
                sb.append(", ");
            }
            if (this.f29358l != -1) {
                sb.append("min-fresh=");
                sb.append(this.f29358l);
                sb.append(", ");
            }
            if (this.f29359m) {
                sb.append("only-if-cached, ");
            }
            if (this.f29360n) {
                sb.append("no-transform, ");
            }
            if (this.f29361o) {
                sb.append("immutable, ");
            }
            if (sb.length() == 0) {
                return "";
            }
            sb.delete(sb.length() - 2, sb.length());
            String sb2 = sb.toString();
            C7261l.m1864d(sb2, "StringBuilder().apply(builderAction).toString()");
            this.f29362p = sb2;
            return sb2;
        }
        return str;
    }
}
